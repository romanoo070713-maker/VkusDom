package com.example.data.qr

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Color
import android.util.Base64
import androidx.core.content.FileProvider
import com.example.data.model.RecipeCategory
import com.example.data.model.RecipeItem
import com.example.data.model.RecipeStep
import com.google.zxing.BarcodeFormat
import com.google.zxing.BinaryBitmap
import com.google.zxing.DecodeHintType
import com.google.zxing.EncodeHintType
import com.google.zxing.PlanarYUVLuminanceSource
import com.google.zxing.RGBLuminanceSource
import com.google.zxing.common.GlobalHistogramBinarizer
import com.google.zxing.common.HybridBinarizer
import com.google.zxing.qrcode.QRCodeReader
import com.google.zxing.qrcode.QRCodeWriter
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel
import org.json.JSONArray
import org.json.JSONObject
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.util.zip.GZIPInputStream
import java.util.zip.GZIPOutputStream

data class ImportedRecipePayload(
    val title: String,
    val category: RecipeCategory,
    val description: String,
    val cookMinutes: Int,
    val servings: Int,
    val ingredients: List<String>,
    val steps: List<String>
) {
    fun toPreviewItem(): RecipeItem = RecipeItem(
        id = "qr_preview",
        title = title,
        category = category,
        description = description,
        cookMinutes = cookMinutes,
        servings = servings,
        difficulty = "Импорт QR",
        calories = 320,
        imageKey = when (category) {
            RecipeCategory.SOUPS -> "soup"
            RecipeCategory.SALADS, RecipeCategory.MAINS -> "bowl"
            RecipeCategory.DRINKS -> "landscape"
            else -> "table"
        },
        ingredients = ingredients,
        steps = steps.mapIndexed { idx, txt -> RecipeStep(idx + 1, txt) },
        isCustom = true
    )
}

object RecipeQrCodec {
    const val PAYLOAD_PREFIX = "VKUSDOMA_R1:"

    fun encodeRecipe(recipe: RecipeItem): String {
        val json = JSONObject().apply {
            put("t", recipe.title.take(120))
            put("c", recipe.category.key)
            put("d", recipe.description.take(400))
            put("m", recipe.cookMinutes.coerceIn(1, 600))
            put("s", recipe.servings.coerceIn(1, 50))
            put("i", JSONArray(recipe.ingredients.take(40)))
            put(
                "p",
                JSONArray(
                    recipe.steps.take(30).map { step ->
                        if (step.timerMinutes != null) {
                            "[${step.timerMinutes} мин] ${step.instruction}"
                        } else {
                            step.instruction
                        }
                    }
                )
            )
        }.toString()

        val compressed = ByteArrayOutputStream().use { baos ->
            GZIPOutputStream(baos).use { gzip ->
                gzip.write(json.toByteArray(Charsets.UTF_8))
            }
            baos.toByteArray()
        }
        val b64 = Base64.encodeToString(compressed, Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING)
        return PAYLOAD_PREFIX + b64
    }

    fun decodeRecipe(rawPayload: String): ImportedRecipePayload? {
        val trimmed = rawPayload.trim()
        if (trimmed.isEmpty()) return null

        val jsonText = try {
            when {
                trimmed.startsWith(PAYLOAD_PREFIX) -> {
                    val b64 = trimmed.removePrefix(PAYLOAD_PREFIX)
                    val compressed = Base64.decode(b64, Base64.URL_SAFE or Base64.NO_WRAP)
                    GZIPInputStream(ByteArrayInputStream(compressed)).use { gzip ->
                        gzip.readBytes().toString(Charsets.UTF_8)
                    }
                }
                trimmed.startsWith("{") -> trimmed
                else -> return null
            }
        } catch (_: Exception) {
            return null
        }

        return try {
            val obj = JSONObject(jsonText)
            val title = obj.optString("t", "").trim().take(120)
            if (title.length < 2) return null

            val category = RecipeCategory.fromKey(obj.optString("c", "mains"))
            val description = obj.optString("d", "").trim().take(600)
            val cookMinutes = obj.optInt("m", 25).coerceIn(1, 600)
            val servings = obj.optInt("s", 2).coerceIn(1, 50)

            val ingArray = obj.optJSONArray("i") ?: return null
            val ingredients = buildList {
                for (idx in 0 until ingArray.length().coerceAtMost(40)) {
                    val item = ingArray.optString(idx, "").trim()
                    if (item.isNotEmpty()) add(item)
                }
            }
            if (ingredients.isEmpty()) return null

            val stepsArray = obj.optJSONArray("p") ?: return null
            val steps = buildList {
                for (idx in 0 until stepsArray.length().coerceAtMost(30)) {
                    val item = stepsArray.optString(idx, "").trim()
                    if (item.isNotEmpty()) add(item)
                }
            }
            if (steps.isEmpty()) return null

            ImportedRecipePayload(
                title = title,
                category = category,
                description = description,
                cookMinutes = cookMinutes,
                servings = servings,
                ingredients = ingredients,
                steps = steps
            )
        } catch (_: Exception) {
            null
        }
    }

    fun generateQrBitmap(payload: String, sizePx: Int = 720): Bitmap {
        val hints = mapOf(
            EncodeHintType.CHARACTER_SET to "UTF-8",
            EncodeHintType.ERROR_CORRECTION to ErrorCorrectionLevel.M,
            EncodeHintType.MARGIN to 2
        )
        val matrix = QRCodeWriter().encode(payload, BarcodeFormat.QR_CODE, sizePx, sizePx, hints)
        val width = matrix.width
        val height = matrix.height
        val pixels = IntArray(width * height)
        val darkModule = Color.rgb(6, 36, 41) // Deep ocean ink for high contrast
        val lightModule = Color.WHITE

        for (y in 0 until height) {
            val offset = y * width
            for (x in 0 until width) {
                pixels[offset + x] = if (matrix.get(x, y)) darkModule else lightModule
            }
        }

        return Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888).apply {
            setPixels(pixels, 0, width, 0, 0, width, height)
        }
    }

    fun decodeQrFromBitmap(sourceBitmap: Bitmap): String? {
        val maxDim = 1080
        val bitmap = if (sourceBitmap.width > maxDim || sourceBitmap.height > maxDim) {
            val scale = minOf(maxDim.toFloat() / sourceBitmap.width, maxDim.toFloat() / sourceBitmap.height)
            Bitmap.createScaledBitmap(
                sourceBitmap,
                (sourceBitmap.width * scale).toInt().coerceAtLeast(1),
                (sourceBitmap.height * scale).toInt().coerceAtLeast(1),
                true
            )
        } else {
            sourceBitmap
        }

        val width = bitmap.width
        val height = bitmap.height
        val pixels = IntArray(width * height)
        bitmap.getPixels(pixels, 0, width, 0, 0, width, height)

        val luminance = RGBLuminanceSource(width, height, pixels)
        val hints = mapOf(
            DecodeHintType.TRY_HARDER to true,
            DecodeHintType.CHARACTER_SET to "UTF-8"
        )
        val reader = QRCodeReader()

        return try {
            reader.decode(BinaryBitmap(HybridBinarizer(luminance)), hints).text
        } catch (_: Exception) {
            try {
                reader.decode(BinaryBitmap(GlobalHistogramBinarizer(luminance)), hints).text
            } catch (_: Exception) {
                null
            }
        }
    }

    fun decodeQrFromYuvPlane(yBytes: ByteArray, width: Int, height: Int): String? {
        if (width <= 0 || height <= 0 || yBytes.size < width * height) return null
        val source = PlanarYUVLuminanceSource(
            yBytes,
            width,
            height,
            0,
            0,
            width,
            height,
            false
        )
        val hints = mapOf(
            DecodeHintType.TRY_HARDER to true,
            DecodeHintType.CHARACTER_SET to "UTF-8"
        )
        val reader = QRCodeReader()
        return try {
            reader.decode(BinaryBitmap(HybridBinarizer(source)), hints).text
        } catch (_: Exception) {
            try {
                reader.decode(BinaryBitmap(GlobalHistogramBinarizer(source)), hints).text
            } catch (_: Exception) {
                null
            }
        }
    }

    fun shareQrImage(context: Context, bitmap: Bitmap, recipeTitle: String) {
        val dir = File(context.cacheDir, "qr_codes").apply { mkdirs() }
        val file = File(dir, "recipe_qr_${System.currentTimeMillis()}.png")
        FileOutputStream(file).use { out ->
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
        }
        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "image/png"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_SUBJECT, "Рецепт «$recipeTitle» — ВкусДома")
            putExtra(Intent.EXTRA_TEXT, "Отсканируйте QR-код в приложении «ВкусДома», чтобы сохранить рецепт «$recipeTitle».")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, "Поделиться QR-кодом"))
    }
}
