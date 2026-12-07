package com.example.data.repository

import android.content.Context
import com.example.R
import com.example.data.local.OfflineRecipeHomestyleCatalog
import com.example.data.local.OfflineRecipeSeed
import com.example.data.local.RecipeDao
import com.example.data.local.RecipeEntity
import com.example.data.model.CustomRecipeDoc
import com.example.data.model.FavoriteFolder
import com.example.data.model.RecipeCategory
import com.example.data.model.RecipeCountry
import com.example.data.model.RecipeItem
import com.example.data.model.RecipeStep
import com.example.data.model.RecipeUserState
import com.example.data.remote.OperationType
import com.example.data.remote.RecipePhotoFetcher
import com.example.data.remote.handleFirestoreError
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

class RecipeSyncRepository(
    private val db: FirebaseFirestore,
    private val recipeDao: RecipeDao,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context, recipeDao: RecipeDao) : this(
        db = FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        ),
        recipeDao = recipeDao
    )

    private fun requireUserId(): String {
        return auth.currentUser?.uid
            ?: throw IllegalStateException("Требуется вход через Google для синхронизации.")
    }

    private fun foldersCollection(uid: String) =
        db.collection("users").document(uid).collection("folders")

    private fun notesCollection(uid: String) =
        db.collection("users").document(uid).collection("recipeNotes")

    private fun customRecipesCollection(uid: String) =
        db.collection("users").document(uid).collection("customRecipes")

    suspend fun ensureOfflineCatalogSeeded() = withContext(Dispatchers.IO) {
        val existingById = recipeDao.getAllSync().associateBy { it.id }
        if (existingById.size < OfflineRecipeSeed.bundledRecipes.size) {
            val entities = OfflineRecipeSeed.bundledRecipes.map { item ->
                val cachedUrl = existingById[item.id]?.imageUrl?.takeIf { it.isNotBlank() } ?: item.imageUrl
                RecipeEntity.fromDomain(item.copy(imageUrl = cachedUrl))
            }
            recipeDao.insertAll(entities)
        }
    }

    suspend fun resolveAndCacheMissingPhotos() = withContext(Dispatchers.IO) {
        val allCached = recipeDao.getAllSync().map { it.toDomain() }
        val homestyleIds = OfflineRecipeHomestyleCatalog.allRecipes.map { it.id }.toSet()
        val prioritized = allCached.sortedByDescending { it.id in homestyleIds }
        RecipePhotoFetcher.resolveMissingPhotosInBatches(prioritized) { batchUrls ->
            batchUrls.forEach { (id, url) ->
                if (url.isNotBlank()) {
                    recipeDao.updateImageUrl(id, url)
                }
            }
        }
    }

    fun observeOfflineCatalog(): Flow<List<RecipeItem>> =
        recipeDao.observeAllRecipes().map { entities ->
            entities.map { it.toDomain() }
        }

    fun observeFolders(userId: String): Flow<List<FavoriteFolder>> = flow {
        val path = "users/$userId/folders"
        emitAll(
            foldersCollection(userId)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        FavoriteFolder::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedWith(compareByDescending<FavoriteFolder> { it.defaultFolder }.thenBy { it.name })
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == userId) {
                        handleFirestoreError(exceptionToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    fun observeRecipeStates(userId: String): Flow<List<RecipeUserState>> = flow {
        val path = "users/$userId/recipeNotes"
        emitAll(
            notesCollection(userId)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        RecipeUserState::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == userId) {
                        handleFirestoreError(exceptionToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    fun observeCustomRecipes(userId: String): Flow<List<RecipeItem>> = flow {
        val path = "users/$userId/customRecipes"
        emitAll(
            customRecipesCollection(userId)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        CustomRecipeDoc::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).map { doc ->
                        RecipeItem(
                            id = doc.id,
                            title = doc.title,
                            category = RecipeCategory.fromKey(doc.category),
                            country = RecipeCountry.fromKey(doc.country),
                            description = doc.description,
                            cookMinutes = doc.cookMinutes.toInt().coerceAtLeast(1),
                            servings = doc.servings.toInt().coerceAtLeast(1),
                            difficulty = "Свой",
                            calories = 320,
                            imageKey = when (RecipeCategory.fromKey(doc.category)) {
                                RecipeCategory.SOUPS -> "soup"
                                RecipeCategory.SALADS, RecipeCategory.MAINS -> "bowl"
                                RecipeCategory.DRINKS -> "landscape"
                                else -> "table"
                            },
                            ingredients = doc.ingredients,
                            steps = doc.steps.mapIndexed { idx, text ->
                                RecipeStep(stepNumber = idx + 1, instruction = text)
                            },
                            isCustom = true
                        )
                    }
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == userId) {
                        handleFirestoreError(exceptionToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    suspend fun ensureDefaultFolder(userId: String): Result<Unit> {
        val docPath = "users/$userId/folders/$DEFAULT_FOLDER_ID"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "User mismatch" }
            val docRef = foldersCollection(uid).document(DEFAULT_FOLDER_ID)
            val snap = docRef.get().await()
            if (!snap.exists()) {
                val payload = mapOf(
                    "userId" to uid,
                    "name" to "Избранное",
                    "colorHex" to "#0B8A70",
                    "iconName" to "favorite",
                    "defaultFolder" to true,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun ensureHomestyleFolderAndRecipes(
        userId: String,
        recipeIds: List<String>
    ): Result<Unit> {
        val docPath = "users/$userId/folders/$HOMESTYLE_FOLDER_ID"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "User mismatch" }
            val folderRef = foldersCollection(uid).document(HOMESTYLE_FOLDER_ID)
            val snap = folderRef.get().await()
            val folderExists = snap.exists()
            val existingNotesSnap = notesCollection(uid).get().await()
            val existingById = existingNotesSnap.documents.associateBy { it.id }
            val distinctIds = recipeIds.distinct()
            val batch = db.batch()
            var hasWrites = false

            if (!folderExists) {
                batch.set(
                    folderRef,
                    mapOf(
                        "userId" to uid,
                        "name" to "Домашнее",
                        "colorHex" to "#F59E0B",
                        "iconName" to "dinner",
                        "defaultFolder" to false,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
                hasWrites = true
            }

            distinctIds.forEach { recipeId ->
                val noteRef = notesCollection(uid).document(recipeId)
                val existingDoc = existingById[recipeId]
                if (existingDoc == null) {
                    batch.set(
                        noteRef,
                        mapOf(
                            "userId" to uid,
                            "recipeId" to recipeId,
                            "favorite" to false,
                            "folderIds" to listOf(HOMESTYLE_FOLDER_ID),
                            "personalNote" to "",
                            "createdAt" to FieldValue.serverTimestamp(),
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    )
                    hasWrites = true
                } else if (!folderExists) {
                    val existingFolders = (existingDoc.get("folderIds") as? List<*>)
                        ?.filterIsInstance<String>()
                        ?: emptyList()
                    if (HOMESTYLE_FOLDER_ID !in existingFolders) {
                        batch.update(
                            noteRef,
                            mapOf(
                                "folderIds" to (existingFolders + HOMESTYLE_FOLDER_ID).distinct().take(20),
                                "updatedAt" to FieldValue.serverTimestamp()
                            )
                        )
                        hasWrites = true
                    }
                }
            }

            if (hasWrites) {
                batch.commit().await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun createFolder(
        userId: String,
        name: String,
        colorHex: String,
        iconName: String
    ): Result<Unit> {
        var docPath = "users/$userId/folders"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "User mismatch" }
            val cleanName = name.trim().take(60)
            require(cleanName.isNotEmpty()) { "Название папки не может быть пустым" }
            val docRef = foldersCollection(uid).document()
            docPath = docRef.path
            val payload = mapOf(
                "userId" to uid,
                "name" to cleanName,
                "colorHex" to colorHex.take(12),
                "iconName" to iconName.take(40),
                "defaultFolder" to false,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun renameFolder(userId: String, folderId: String, newName: String): Result<Unit> {
        val docPath = "users/$userId/folders/$folderId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "User mismatch" }
            val cleanName = newName.trim().take(60)
            require(folderId.isNotBlank() && cleanName.isNotEmpty()) { "Некорректное имя папки" }
            foldersCollection(uid).document(folderId).update(
                mapOf(
                    "name" to cleanName,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteFolder(userId: String, folderId: String): Result<Unit> {
        val docPath = "users/$userId/folders/$folderId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "User mismatch" }
            require(folderId.isNotBlank() && folderId != DEFAULT_FOLDER_ID) {
                "Системную папку «Избранное» нельзя удалить"
            }
            foldersCollection(uid).document(folderId).delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    suspend fun updateRecipeFavoriteAndFolders(
        userId: String,
        recipeId: String,
        favorite: Boolean,
        folderIds: List<String>,
        existingState: RecipeUserState?
    ): Result<Unit> {
        val docPath = "users/$userId/recipeNotes/$recipeId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "User mismatch" }
            require(recipeId.isNotBlank()) { "Некорректный ID рецепта" }
            val cleanFolders = folderIds.distinct().take(20)
            val docRef = notesCollection(uid).document(recipeId)
            if (existingState != null && existingState.createdAt != null) {
                docRef.update(
                    mapOf(
                        "favorite" to favorite,
                        "folderIds" to cleanFolders,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                val payload = mapOf(
                    "userId" to uid,
                    "recipeId" to recipeId,
                    "favorite" to favorite,
                    "folderIds" to cleanFolders,
                    "personalNote" to (existingState?.personalNote ?: "").take(2000),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    suspend fun savePersonalNote(
        userId: String,
        recipeId: String,
        note: String,
        existingState: RecipeUserState?
    ): Result<Unit> {
        val docPath = "users/$userId/recipeNotes/$recipeId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "User mismatch" }
            require(recipeId.isNotBlank()) { "Некорректный ID рецепта" }
            val cleanNote = note.trim().take(2000)
            val docRef = notesCollection(uid).document(recipeId)
            if (existingState != null && existingState.createdAt != null) {
                docRef.update(
                    mapOf(
                        "personalNote" to cleanNote,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                val payload = mapOf(
                    "userId" to uid,
                    "recipeId" to recipeId,
                    "favorite" to (existingState?.favorite ?: false),
                    "folderIds" to (existingState?.folderIds ?: emptyList<String>()),
                    "personalNote" to cleanNote,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    suspend fun addCustomRecipe(
        userId: String,
        title: String,
        category: RecipeCategory,
        description: String,
        cookMinutes: Int,
        servings: Int,
        ingredients: List<String>,
        steps: List<String>
    ): Result<Unit> {
        var docPath = "users/$userId/customRecipes"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "User mismatch" }
            val cleanTitle = title.trim().take(120)
            val cleanDesc = description.trim().take(600)
            val cleanIngredients = ingredients.map { it.trim() }.filter { it.isNotEmpty() }.take(40)
            val cleanSteps = steps.map { it.trim() }.filter { it.isNotEmpty() }.take(30)
            require(cleanTitle.length >= 2) { "Название рецепта должно быть от 2 символов" }
            require(cleanIngredients.isNotEmpty()) { "Добавьте хотя бы один ингредиент" }
            require(cleanSteps.isNotEmpty()) { "Добавьте хотя бы один шаг приготовления" }

            val docRef = customRecipesCollection(uid).document()
            docPath = docRef.path
            val payload = mapOf(
                "userId" to uid,
                "title" to cleanTitle,
                "category" to category.key.take(40),
                "description" to cleanDesc,
                "cookMinutes" to cookMinutes.coerceIn(1, 600),
                "servings" to servings.coerceIn(1, 50),
                "ingredients" to cleanIngredients,
                "steps" to cleanSteps,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteCustomRecipe(userId: String, recipeId: String): Result<Unit> {
        val docPath = "users/$userId/customRecipes/$recipeId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "User mismatch" }
            require(recipeId.isNotBlank())
            customRecipesCollection(uid).document(recipeId).delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    companion object {
        const val DEFAULT_FOLDER_ID = "favorites_default"
        const val HOMESTYLE_FOLDER_ID = "homestyle_default"
    }
}
