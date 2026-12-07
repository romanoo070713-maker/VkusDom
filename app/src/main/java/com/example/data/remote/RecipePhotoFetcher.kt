package com.example.data.remote

import android.content.Context
import android.net.Uri
import android.util.Log
import coil.ImageLoader
import coil.disk.DiskCache
import coil.memory.MemoryCache
import com.example.data.model.RecipeItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import java.util.concurrent.TimeUnit

object RecipePhotoFetcher {
    private const val TAG = "RecipePhotoFetcher"
    private const val USER_AGENT = "VkusDomaRecipes/3.0 (Android; https://vkusdoma.example)"

    private val client: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(12, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
            .addInterceptor { chain ->
                val req = chain.request().newBuilder()
                    .header("User-Agent", USER_AGENT)
                    .header("Accept", "application/json,image/*")
                    .build()
                chain.proceed(req)
            }
            .build()
    }

    fun createImageLoader(context: Context): ImageLoader {
        val appContext = context.applicationContext
        return ImageLoader.Builder(appContext)
            .okHttpClient(client)
            .memoryCache {
                MemoryCache.Builder(appContext)
                    .maxSizePercent(0.22)
                    .build()
            }
            .diskCache {
                DiskCache.Builder()
                    .directory(appContext.cacheDir.resolve("recipe_photos_cache"))
                    .maxSizeBytes(90L * 1024L * 1024L)
                    .build()
            }
            .crossfade(true)
            .build()
    }

    suspend fun resolveMissingPhotosInBatches(
        recipes: List<RecipeItem>,
        onBatchResolved: suspend (Map<String, String>) -> Unit
    ) = withContext(Dispatchers.IO) {
        val pending = recipes.filter { it.imageUrl.isBlank() }
        if (pending.isEmpty()) return@withContext

        pending.chunked(38).forEach { chunk ->
            val resolved = mutableMapOf<String, String>()

            // 1. Batched Russian Wikipedia pageimages
            val ruRequests = chunk.associate { item ->
                val hint = RecipePhotoCatalog.hintsById[item.id]
                val title = hint?.ruWiki?.takeIf { it.isNotBlank() } ?: item.title
                item.id to title
            }
            val ruImages = fetchWikiThumbnailsBatch("ru.wikipedia.org", ruRequests.values.distinct())
            ruRequests.forEach { (id, title) ->
                ruImages[title]?.let { url -> resolved[id] = url }
            }

            // 2. Fallback to English Wikipedia pageimages for unresolved recipes
            val stillMissing = chunk.filter { it.id !in resolved }
            if (stillMissing.isNotEmpty()) {
                val enRequests = stillMissing.associate { item ->
                    val hint = RecipePhotoCatalog.hintsById[item.id]
                    val title = hint?.enWiki?.takeIf { it.isNotBlank() } ?: item.title
                    item.id to title
                }
                val enImages = fetchWikiThumbnailsBatch("en.wikipedia.org", enRequests.values.distinct())
                enRequests.forEach { (id, title) ->
                    enImages[title]?.let { url -> resolved[id] = url }
                }
            }

            // 3. Fallback to TheMealDB or Wikipedia search for any remaining item
            val finalMissing = chunk.filter { it.id !in resolved }
            for (item in finalMissing) {
                val hint = RecipePhotoCatalog.hintsById[item.id]
                val mealDbUrl = hint?.mealDbQuery?.takeIf { it.isNotBlank() }?.let { fetchMealDbPhoto(it) }
                if (mealDbUrl != null) {
                    resolved[item.id] = mealDbUrl
                    continue
                }
                val ruSearchUrl = fetchWikiSearchPhoto("ru.wikipedia.org", item.title)
                if (ruSearchUrl != null) {
                    resolved[item.id] = ruSearchUrl
                    continue
                }
                val enSearch = hint?.enWiki ?: item.title
                val enSearchUrl = fetchWikiSearchPhoto("en.wikipedia.org", "$enSearch food")
                if (enSearchUrl != null) {
                    resolved[item.id] = enSearchUrl
                }
            }

            if (resolved.isNotEmpty()) {
                onBatchResolved(resolved)
            }
        }
    }

    suspend fun fetchPhotoForCustomTitle(title: String): String? = withContext(Dispatchers.IO) {
        val clean = title.trim()
        if (clean.isEmpty()) return@withContext null
        fetchWikiSearchPhoto("ru.wikipedia.org", clean)
            ?: fetchMealDbPhoto(clean)
            ?: fetchWikiSearchPhoto("en.wikipedia.org", "$clean dish")
    }

    private fun fetchWikiThumbnailsBatch(
        host: String,
        titles: List<String>
    ): Map<String, String> {
        if (titles.isEmpty()) return emptyMap()
        val results = mutableMapOf<String, String>()
        titles.chunked(40).forEach { batch ->
            try {
                val joined = batch.joinToString("|")
                val url = Uri.Builder()
                    .scheme("https")
                    .authority(host)
                    .path("/w/api.php")
                    .appendQueryParameter("action", "query")
                    .appendQueryParameter("prop", "pageimages")
                    .appendQueryParameter("piprop", "thumbnail")
                    .appendQueryParameter("pithumbsize", "640")
                    .appendQueryParameter("redirects", "1")
                    .appendQueryParameter("format", "json")
                    .appendQueryParameter("titles", joined)
                    .build()
                    .toString()

                val body = executeGet(url) ?: return@forEach
                val root = JSONObject(body)
                val query = root.optJSONObject("query") ?: return@forEach

                val normalizedMap = mutableMapOf<String, String>()
                query.optJSONArray("normalized")?.let { arr ->
                    for (i in 0 until arr.length()) {
                        val obj = arr.optJSONObject(i) ?: continue
                        normalizedMap[obj.optString("from")] = obj.optString("to")
                    }
                }

                val redirectMap = mutableMapOf<String, String>()
                query.optJSONArray("redirects")?.let { arr ->
                    for (i in 0 until arr.length()) {
                        val obj = arr.optJSONObject(i) ?: continue
                        redirectMap[obj.optString("from")] = obj.optString("to")
                    }
                }

                val titleToThumb = mutableMapOf<String, String>()
                query.optJSONObject("pages")?.let { pages ->
                    val keys = pages.keys()
                    while (keys.hasNext()) {
                        val pageObj = pages.optJSONObject(keys.next()) ?: continue
                        val pageTitle = pageObj.optString("title")
                        val thumb = pageObj.optJSONObject("thumbnail")?.optString("source")
                        if (!thumb.isNullOrBlank() && isValidPhotoUrl(thumb)) {
                            titleToThumb[pageTitle] = thumb
                        }
                    }
                }

                batch.forEach { originalTitle ->
                    val afterNorm = normalizedMap[originalTitle] ?: originalTitle
                    val afterRedirect = redirectMap[afterNorm] ?: afterNorm
                    val resolvedThumb = titleToThumb[afterRedirect] ?: titleToThumb[afterNorm]
                    if (!resolvedThumb.isNullOrBlank()) {
                        results[originalTitle] = resolvedThumb
                    }
                }
            } catch (e: Exception) {
                Log.w(TAG, "Wiki batch fetch error on $host: ${e.message}")
            }
        }
        return results
    }

    private fun fetchWikiSearchPhoto(host: String, queryText: String): String? {
        return try {
            val url = Uri.Builder()
                .scheme("https")
                .authority(host)
                .path("/w/api.php")
                .appendQueryParameter("action", "query")
                .appendQueryParameter("generator", "search")
                .appendQueryParameter("gsrsearch", queryText)
                .appendQueryParameter("gsrlimit", "3")
                .appendQueryParameter("prop", "pageimages")
                .appendQueryParameter("piprop", "thumbnail")
                .appendQueryParameter("pithumbsize", "640")
                .appendQueryParameter("format", "json")
                .build()
                .toString()

            val body = executeGet(url) ?: return null
            val pages = JSONObject(body).optJSONObject("query")?.optJSONObject("pages") ?: return null
            val keys = pages.keys()
            while (keys.hasNext()) {
                val page = pages.optJSONObject(keys.next()) ?: continue
                val thumb = page.optJSONObject("thumbnail")?.optString("source")
                if (!thumb.isNullOrBlank() && isValidPhotoUrl(thumb)) {
                    return thumb
                }
            }
            null
        } catch (e: Exception) {
            Log.w(TAG, "Wiki search error ($host): ${e.message}")
            null
        }
    }

    private fun fetchMealDbPhoto(searchTerm: String): String? {
        return try {
            val url = Uri.Builder()
                .scheme("https")
                .authority("www.themealdb.com")
                .path("/api/json/v1/1/search.php")
                .appendQueryParameter("s", searchTerm)
                .build()
                .toString()
            val body = executeGet(url) ?: return null
            val meals = JSONObject(body).optJSONArray("meals") ?: return null
            for (i in 0 until meals.length()) {
                val thumb = meals.optJSONObject(i)?.optString("strMealThumb")
                if (!thumb.isNullOrBlank() && isValidPhotoUrl(thumb)) {
                    return thumb
                }
            }
            null
        } catch (e: Exception) {
            Log.w(TAG, "MealDB fetch error: ${e.message}")
            null
        }
    }

    private fun executeGet(url: String): String? {
        val request = Request.Builder().url(url).get().build()
        client.newCall(request).execute().use { response ->
            if (!response.isSuccessful) return null
            return response.body?.string()
        }
    }

    private fun isValidPhotoUrl(url: String): Boolean {
        val low = url.lowercase()
        return low.startsWith("https://") &&
            !low.endsWith(".svg") &&
            !low.contains(".svg/") &&
            !low.contains("flag_") &&
            !low.contains("commons-logo")
    }
}
