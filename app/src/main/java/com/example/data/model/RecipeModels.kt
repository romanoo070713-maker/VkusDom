package com.example.data.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

enum class RecipeCategory(val key: String, val titleRu: String) {
    ALL("all", "Все рецепты"),
    SWEET_ROLLS("sweet_rolls", "Сладкие рулеты"),
    SOUPS("soups", "Супы"),
    DESSERTS("desserts", "Сладкое и десерты"),
    BREAKFAST("breakfast", "Завтраки"),
    MAINS("mains", "Основные"),
    SALADS("salads", "Салаты"),
    DRINKS("drinks", "Напитки");

    companion object {
        fun fromKey(raw: String): RecipeCategory =
            entries.firstOrNull { it.key == raw } ?: MAINS
    }
}

enum class RecipeCountry(val key: String, val titleRu: String, val titleEn: String) {
    ALL("all", "Все страны", "All Countries"),
    RUSSIA("russia", "Россия", "Russia"),
    FRANCE("france", "Франция", "France"),
    ITALY("italy", "Италия", "Italy"),
    JAPAN("japan", "Япония", "Japan"),
    SWEDEN("sweden", "Швеция", "Sweden"),
    GEORGIA("georgia", "Грузия", "Georgia"),
    THAILAND("thailand", "Таиланд", "Thailand"),
    USA("usa", "США", "USA"),
    AUSTRIA("austria", "Австрия", "Austria"),
    VIETNAM("vietnam", "Вьетнам", "Vietnam"),
    GREECE("greece", "Греция", "Greece"),
    MEXICO("mexico", "Мексика", "Mexico");

    companion object {
        fun fromKey(raw: String?): RecipeCountry =
            entries.firstOrNull { it.key == raw } ?: RUSSIA
    }
}

data class RecipeStep(
    val stepNumber: Int,
    val instruction: String,
    val timerMinutes: Int? = null
)

data class RecipeItem(
    val id: String,
    val title: String,
    val category: RecipeCategory,
    val country: RecipeCountry = RecipeCountry.RUSSIA,
    val description: String,
    val cookMinutes: Int,
    val servings: Int,
    val difficulty: String,
    val calories: Int,
    val imageKey: String,
    val imageUrl: String = "",
    val ingredients: List<String>,
    val steps: List<RecipeStep>,
    val isCustom: Boolean = false
)

@Keep
@IgnoreExtraProperties
data class FavoriteFolder(
    @DocumentId val id: String = "",
    val userId: String = "",
    val name: String = "",
    val colorHex: String = "#0B8A70",
    val iconName: String = "favorite",
    val defaultFolder: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class RecipeUserState(
    @DocumentId val id: String = "",
    val userId: String = "",
    val recipeId: String = "",
    val favorite: Boolean = false,
    val folderIds: List<String> = emptyList(),
    val personalNote: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CustomRecipeDoc(
    @DocumentId val id: String = "",
    val userId: String = "",
    val title: String = "",
    val category: String = "mains",
    val country: String = "russia",
    val description: String = "",
    val cookMinutes: Long = 20L,
    val servings: Long = 2L,
    val ingredients: List<String> = emptyList(),
    val steps: List<String> = emptyList(),
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}
