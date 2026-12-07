package com.example.ui.viewmodel

import android.app.Application
import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.OfflineRecipeHomestyleCatalog
import com.example.data.model.FavoriteFolder
import com.example.data.model.RecipeCategory
import com.example.data.model.RecipeCountry
import com.example.data.model.RecipeItem
import com.example.data.model.RecipeUserState
import com.example.data.model.UiState
import com.example.data.network.NetworkConnectivityObserver
import com.example.data.qr.ImportedRecipePayload
import com.example.data.remote.RecipePhotoFetcher
import com.example.data.repository.RecipeSyncRepository
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class CookingTimerState(
    val recipeTitle: String? = null,
    val label: String = "Таймер готовки",
    val totalSeconds: Int = 600,
    val remainingSeconds: Int = 600,
    val isRunning: Boolean = false,
    val isFinished: Boolean = false
)

data class RecipeMatchResult(
    val recipe: RecipeItem,
    val matchedIngredients: List<String>,
    val missingIngredients: List<String>
)

class RecipeViewModel(
    private val repository: RecipeSyncRepository,
    connectivityObserver: NetworkConnectivityObserver,
    private val appContext: Context,
    private val currentUserId: String
) : ViewModel() {

    val isOnline: StateFlow<Boolean> = connectivityObserver.observeIsOnline()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), true)

    private val _selectedCategory = MutableStateFlow(RecipeCategory.ALL)
    val selectedCategory: StateFlow<RecipeCategory> = _selectedCategory.asStateFlow()

    private val _selectedCountry = MutableStateFlow(RecipeCountry.ALL)
    val selectedCountry: StateFlow<RecipeCountry> = _selectedCountry.asStateFlow()

    private val _selectedFolderId = MutableStateFlow<String?>(null)
    val selectedFolderId: StateFlow<String?> = _selectedFolderId.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedPantryIngredients = MutableStateFlow<Set<String>>(emptySet())
    val selectedPantryIngredients: StateFlow<Set<String>> = _selectedPantryIngredients.asStateFlow()

    private val _timerState = MutableStateFlow(CookingTimerState())
    val timerState: StateFlow<CookingTimerState> = _timerState.asStateFlow()

    private val _actionMessage = MutableStateFlow<String?>(null)
    val actionMessage: StateFlow<String?> = _actionMessage.asStateFlow()

    private var timerJob: Job? = null

    @Volatile
    var timerSoundEnabled: Boolean = true

    val catalogRecipes: StateFlow<List<RecipeItem>> = repository.observeOfflineCatalog()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), emptyList())

    val customRecipesState: StateFlow<UiState<List<RecipeItem>>> =
        repository.observeCustomRecipes(currentUserId)
            .map<List<RecipeItem>, UiState<List<RecipeItem>>> { UiState.Success(it) }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val rootError = firestoreError ?: error
                Log.w(TAG, "Error observing custom recipes", rootError)
                emit(UiState.Error(rootError.message ?: "Не удалось загрузить пользовательские рецепты"))
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), UiState.Loading)

    private val _customPhotoUrls = MutableStateFlow<Map<String, String>>(emptyMap())

    val allRecipes: StateFlow<List<RecipeItem>> = combine(
        catalogRecipes,
        customRecipesState,
        _customPhotoUrls
    ) { offlineList, customState, customPhotos ->
        val custom = ((customState as? UiState.Success)?.data ?: emptyList()).map { item ->
            val url = customPhotos[item.id].orEmpty()
            if (url.isNotBlank() && item.imageUrl.isBlank()) item.copy(imageUrl = url) else item
        }
        custom + offlineList
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), emptyList())

    val foldersState: StateFlow<UiState<List<FavoriteFolder>>> =
        repository.observeFolders(currentUserId)
            .map<List<FavoriteFolder>, UiState<List<FavoriteFolder>>> { UiState.Success(it) }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val rootError = firestoreError ?: error
                Log.w(TAG, "Error observing folders", rootError)
                emit(UiState.Error(rootError.message ?: "Не удалось загрузить папки"))
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), UiState.Loading)

    val recipeStatesMap: StateFlow<Map<String, RecipeUserState>> =
        repository.observeRecipeStates(currentUserId)
            .map { list -> list.associateBy { it.recipeId.ifBlank { it.id } } }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                Log.w(TAG, "Error observing recipe states", firestoreError ?: error)
                emit(emptyMap())
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), emptyMap())

    val filteredRecipes: StateFlow<List<RecipeItem>> = combine(
        allRecipes,
        selectedCategory,
        selectedCountry,
        searchQuery
    ) { recipes, category, country, query ->
        val q = query.trim().lowercase()
        recipes.filter { recipe ->
            val matchesCat = category == RecipeCategory.ALL || recipe.category == category
            val matchesCountry = country == RecipeCountry.ALL || recipe.country == country
            val matchesText = q.isEmpty() ||
                recipe.title.lowercase().contains(q) ||
                recipe.description.lowercase().contains(q) ||
                recipe.country.titleRu.lowercase().contains(q) ||
                recipe.country.titleEn.lowercase().contains(q) ||
                recipe.ingredients.any { it.lowercase().contains(q) }
            matchesCat && matchesCountry && matchesText
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), emptyList())

    val ingredientMatches: StateFlow<List<RecipeMatchResult>> = combine(
        allRecipes,
        selectedPantryIngredients,
        searchQuery
    ) { recipes, selectedChips, query ->
        val tokens = (selectedChips.map { it.lowercase() } +
            query.split(",", " ").map { it.trim().lowercase() }.filter { it.length >= 2 })
            .distinct()

        if (tokens.isEmpty()) {
            recipes.map { RecipeMatchResult(it, emptyList(), it.ingredients) }
        } else {
            recipes.mapNotNull { recipe ->
                val matched = recipe.ingredients.filter { ing ->
                    val low = ing.lowercase()
                    tokens.any { token -> low.contains(token) }
                }
                if (matched.isEmpty()) null
                else {
                    val missing = recipe.ingredients.filterNot { it in matched }
                    RecipeMatchResult(recipe, matched, missing)
                }
            }.sortedByDescending { it.matchedIngredients.size }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS), emptyList())

    init {
        viewModelScope.launch {
            repository.ensureOfflineCatalogSeeded()
            launch {
                isOnline.filter { it }.first()
                repository.resolveAndCacheMissingPhotos()
            }
            launch {
                customRecipesState.collect { state ->
                    val list = (state as? UiState.Success)?.data ?: return@collect
                    list.forEach { item ->
                        if (item.imageUrl.isBlank() && item.id !in _customPhotoUrls.value) {
                            launch {
                                val url = RecipePhotoFetcher.fetchPhotoForCustomTitle(item.title)
                                if (!url.isNullOrBlank()) {
                                    _customPhotoUrls.value = _customPhotoUrls.value + (item.id to url)
                                }
                            }
                        }
                    }
                }
            }
            val homestyleIds = OfflineRecipeHomestyleCatalog.allRecipes.map { it.id }
            val defaultRes = repository.ensureDefaultFolder(currentUserId)
            val homestyleRes = repository.ensureHomestyleFolderAndRecipes(currentUserId, homestyleIds)
            if (defaultRes.isFailure || homestyleRes.isFailure) {
                isOnline.filter { it }.first()
                if (defaultRes.isFailure) {
                    repository.ensureDefaultFolder(currentUserId)
                }
                if (homestyleRes.isFailure) {
                    repository.ensureHomestyleFolderAndRecipes(currentUserId, homestyleIds)
                }
            }
        }
    }

    fun selectCategory(category: RecipeCategory) {
        _selectedCategory.value = category
    }

    fun selectCountry(country: RecipeCountry) {
        _selectedCountry.value = country
    }

    fun selectFolder(folderId: String) {
        _selectedFolderId.value = folderId
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun togglePantryIngredient(ingredient: String) {
        val current = _selectedPantryIngredients.value.toMutableSet()
        if (!current.add(ingredient)) {
            current.remove(ingredient)
        }
        _selectedPantryIngredients.value = current
    }

    fun clearIngredientFilters() {
        _selectedPantryIngredients.value = emptySet()
        _searchQuery.value = ""
    }

    fun clearMessage() {
        _actionMessage.value = null
    }

    fun showMessage(message: String) {
        _actionMessage.value = message
    }

    fun importQrRecipe(payload: ImportedRecipePayload) {
        addCustomRecipe(
            title = payload.title,
            category = payload.category,
            description = payload.description,
            cookMinutes = payload.cookMinutes,
            servings = payload.servings,
            ingredients = payload.ingredients,
            steps = payload.steps
        )
    }

    fun toggleFavorite(recipeId: String) {
        viewModelScope.launch {
            val existing = recipeStatesMap.value[recipeId]
            val currentlyFav = existing?.favorite == true
            val nextFav = !currentlyFav
            val folders = (existing?.folderIds ?: emptyList()).toMutableList()
            if (nextFav) {
                if (RecipeSyncRepository.DEFAULT_FOLDER_ID !in folders) {
                    folders.add(0, RecipeSyncRepository.DEFAULT_FOLDER_ID)
                }
            } else {
                folders.remove(RecipeSyncRepository.DEFAULT_FOLDER_ID)
            }
            val result = repository.updateRecipeFavoriteAndFolders(
                userId = currentUserId,
                recipeId = recipeId,
                favorite = nextFav,
                folderIds = folders,
                existingState = existing
            )
            result.onFailure {
                _actionMessage.value = "Не удалось обновить избранное: ${it.localizedMessage}"
            }
        }
    }

    fun assignRecipeToFolders(recipeId: String, folderIds: List<String>) {
        viewModelScope.launch {
            val existing = recipeStatesMap.value[recipeId]
            val favorite = folderIds.isNotEmpty()
            val result = repository.updateRecipeFavoriteAndFolders(
                userId = currentUserId,
                recipeId = recipeId,
                favorite = favorite,
                folderIds = folderIds,
                existingState = existing
            )
            result.onSuccess {
                _actionMessage.value = "Сохранено в выбранные папки"
            }.onFailure {
                _actionMessage.value = "Ошибка сохранения папок: ${it.localizedMessage}"
            }
        }
    }

    fun savePersonalNote(recipeId: String, note: String) {
        viewModelScope.launch {
            val existing = recipeStatesMap.value[recipeId]
            val result = repository.savePersonalNote(
                userId = currentUserId,
                recipeId = recipeId,
                note = note,
                existingState = existing
            )
            result.onSuccess {
                _actionMessage.value = "Личная заметка сохранена"
            }.onFailure {
                _actionMessage.value = "Ошибка сохранения заметки: ${it.localizedMessage}"
            }
        }
    }

    fun createFolder(name: String, colorHex: String, iconName: String) {
        viewModelScope.launch {
            val result = repository.createFolder(currentUserId, name, colorHex, iconName)
            result.onSuccess {
                _actionMessage.value = "Папка «${name.trim()}» создана"
            }.onFailure {
                _actionMessage.value = "Не удалось создать папку: ${it.localizedMessage}"
            }
        }
    }

    fun renameFolder(folderId: String, newName: String) {
        viewModelScope.launch {
            val result = repository.renameFolder(currentUserId, folderId, newName)
            result.onSuccess {
                _actionMessage.value = "Папка переименована"
            }.onFailure {
                _actionMessage.value = "Ошибка переименования: ${it.localizedMessage}"
            }
        }
    }

    fun deleteFolder(folderId: String) {
        viewModelScope.launch {
            val result = repository.deleteFolder(currentUserId, folderId)
            result.onSuccess {
                _actionMessage.value = "Папка удалена"
            }.onFailure {
                _actionMessage.value = it.localizedMessage ?: "Не удалось удалить папку"
            }
        }
    }

    fun addCustomRecipe(
        title: String,
        category: RecipeCategory,
        description: String,
        cookMinutes: Int,
        servings: Int,
        ingredients: List<String>,
        steps: List<String>
    ) {
        viewModelScope.launch {
            val result = repository.addCustomRecipe(
                userId = currentUserId,
                title = title,
                category = category,
                description = description,
                cookMinutes = cookMinutes,
                servings = servings,
                ingredients = ingredients,
                steps = steps
            )
            result.onSuccess {
                _actionMessage.value = "Рецепт «$title» сохранён и синхронизирован"
            }.onFailure {
                _actionMessage.value = "Ошибка добавления рецепта: ${it.localizedMessage}"
            }
        }
    }

    fun deleteCustomRecipe(recipeId: String) {
        viewModelScope.launch {
            val result = repository.deleteCustomRecipe(currentUserId, recipeId)
            result.onSuccess {
                _actionMessage.value = "Рецепт удалён"
            }.onFailure {
                _actionMessage.value = "Ошибка удаления: ${it.localizedMessage}"
            }
        }
    }

    // --- Built-in Cooking Timer ---

    fun startTimer(minutes: Int, label: String = "Таймер готовки", recipeTitle: String? = null) {
        val total = (minutes * 60).coerceIn(10, 36000)
        timerJob?.cancel()
        _timerState.value = CookingTimerState(
            recipeTitle = recipeTitle,
            label = label,
            totalSeconds = total,
            remainingSeconds = total,
            isRunning = true,
            isFinished = false
        )
        launchTicker()
    }

    fun setTimerDurationSeconds(seconds: Int, label: String = "Таймер готовки") {
        val clamped = seconds.coerceIn(10, 36000)
        timerJob?.cancel()
        _timerState.value = CookingTimerState(
            recipeTitle = null,
            label = label,
            totalSeconds = clamped,
            remainingSeconds = clamped,
            isRunning = false,
            isFinished = false
        )
    }

    fun toggleTimerPause() {
        val current = _timerState.value
        if (current.remainingSeconds <= 0) {
            resetTimer()
            return
        }
        if (current.isRunning) {
            timerJob?.cancel()
            _timerState.value = current.copy(isRunning = false)
        } else {
            _timerState.value = current.copy(isRunning = true, isFinished = false)
            launchTicker()
        }
    }

    fun addOneMinute() {
        val current = _timerState.value
        _timerState.value = current.copy(
            totalSeconds = (current.totalSeconds + 60).coerceAtMost(36000),
            remainingSeconds = (current.remainingSeconds + 60).coerceAtMost(36000),
            isFinished = false
        )
    }

    fun resetTimer() {
        timerJob?.cancel()
        val current = _timerState.value
        _timerState.value = current.copy(
            remainingSeconds = current.totalSeconds,
            isRunning = false,
            isFinished = false
        )
    }

    fun dismissTimerFinished() {
        _timerState.value = _timerState.value.copy(isFinished = false)
    }

    private fun launchTicker() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (_timerState.value.isRunning && _timerState.value.remainingSeconds > 0) {
                delay(1000L)
                val cur = _timerState.value
                if (!cur.isRunning) break
                val next = (cur.remainingSeconds - 1).coerceAtLeast(0)
                if (next == 0) {
                    _timerState.value = cur.copy(
                        remainingSeconds = 0,
                        isRunning = false,
                        isFinished = true
                    )
                    triggerTimerAlert()
                    break
                } else {
                    _timerState.value = cur.copy(remainingSeconds = next)
                }
            }
        }
    }

    private fun triggerTimerAlert() {
        if (!timerSoundEnabled) return
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val vm = appContext.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
                vm?.defaultVibrator?.vibrate(
                    VibrationEffect.createWaveform(longArrayOf(0, 350, 150, 350), -1)
                )
            } else {
                @Suppress("DEPRECATION")
                val vibrator = appContext.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    vibrator?.vibrate(
                        VibrationEffect.createWaveform(longArrayOf(0, 350, 150, 350), -1)
                    )
                }
            }
        } catch (e: Exception) {
            Log.w(TAG, "Vibration alert skipped: ${e.message}")
        }
        try {
            val toneGen = ToneGenerator(AudioManager.STREAM_NOTIFICATION, 85)
            toneGen.startTone(ToneGenerator.TONE_PROP_BEEP2, 600)
        } catch (e: Exception) {
            Log.w(TAG, "Audio tone alert skipped: ${e.message}")
        }
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }

    private companion object {
        const val TAG = "RecipeVM"
        const val STOP_TIMEOUT_MILLIS = 5000L
    }
}
