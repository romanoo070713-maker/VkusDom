package com.example.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.model.RecipeCategory
import com.example.data.model.RecipeCountry
import com.example.data.model.RecipeItem
import com.example.data.model.RecipeStep
import kotlinx.coroutines.flow.Flow

private const val FIELD_SEPARATOR = "|||"
private const val STEP_TIMER_SEPARATOR = "::"

@Entity(tableName = "recipes")
data class RecipeEntity(
    @PrimaryKey val id: String,
    val title: String,
    val categoryKey: String,
    val countryKey: String,
    val description: String,
    val cookMinutes: Int,
    val servings: Int,
    val difficulty: String,
    val calories: Int,
    val imageKey: String,
    val imageUrl: String = "",
    val ingredientsSerialized: String,
    val stepsSerialized: String
) {
    fun toDomain(): RecipeItem {
        val ingredients = ingredientsSerialized
            .split(FIELD_SEPARATOR)
            .map { it.trim() }
            .filter { it.isNotEmpty() }

        val steps = stepsSerialized
            .split(FIELD_SEPARATOR)
            .mapNotNull { raw ->
                val parts = raw.split(STEP_TIMER_SEPARATOR, limit = 2)
                if (parts.size == 2) {
                    val minutes = parts[0].toIntOrNull()?.takeIf { it > 0 }
                    val instruction = parts[1].trim()
                    if (instruction.isNotEmpty()) minutes to instruction else null
                } else {
                    val instruction = raw.trim()
                    if (instruction.isNotEmpty()) null to instruction else null
                }
            }
            .mapIndexed { idx, (timerMinutes, instruction) ->
                RecipeStep(
                    stepNumber = idx + 1,
                    instruction = instruction,
                    timerMinutes = timerMinutes
                )
            }

        return RecipeItem(
            id = id,
            title = title,
            category = RecipeCategory.fromKey(categoryKey),
            country = RecipeCountry.fromKey(countryKey),
            description = description,
            cookMinutes = cookMinutes,
            servings = servings,
            difficulty = difficulty,
            calories = calories,
            imageKey = imageKey,
            imageUrl = imageUrl,
            ingredients = ingredients,
            steps = steps,
            isCustom = false
        )
    }

    companion object {
        fun fromDomain(item: RecipeItem): RecipeEntity {
            val ing = item.ingredients.joinToString(FIELD_SEPARATOR)
            val stp = item.steps.joinToString(FIELD_SEPARATOR) { step ->
                "${step.timerMinutes ?: 0}$STEP_TIMER_SEPARATOR${step.instruction}"
            }
            return RecipeEntity(
                id = item.id,
                title = item.title,
                categoryKey = item.category.key,
                countryKey = item.country.key,
                description = item.description,
                cookMinutes = item.cookMinutes,
                servings = item.servings,
                difficulty = item.difficulty,
                calories = item.calories,
                imageKey = item.imageKey,
                imageUrl = item.imageUrl,
                ingredientsSerialized = ing,
                stepsSerialized = stp
            )
        }
    }
}

@Dao
interface RecipeDao {
    @Query("SELECT * FROM recipes ORDER BY title ASC")
    fun observeAllRecipes(): Flow<List<RecipeEntity>>

    @Query("SELECT * FROM recipes")
    suspend fun getAllSync(): List<RecipeEntity>

    @Query("SELECT COUNT(*) FROM recipes")
    suspend fun getRecipeCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(recipes: List<RecipeEntity>)

    @Query("UPDATE recipes SET imageUrl = :imageUrl WHERE id = :id")
    suspend fun updateImageUrl(id: String, imageUrl: String)
}

@Database(entities = [RecipeEntity::class], version = 3, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun recipeDao(): RecipeDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "vkus_doma_recipes.db"
                )
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
