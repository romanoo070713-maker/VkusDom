package com.example

import com.example.data.local.OfflineRecipeHomestyleCatalog
import com.example.data.local.OfflineRecipeSeed
import com.example.data.model.RecipeCategory
import com.example.data.model.RecipeCountry
import com.example.data.remote.RecipePhotoCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Local unit tests validating core arithmetic and the offline bundled recipe catalog.
 */
class ExampleUnitTest {
  @Test
  fun addition_isCorrect() {
    assertEquals(4, 2 + 2)
  }

  @Test
  fun bundledRecipes_has171UniqueRecipesWithFullCoverage() {
    val recipes = OfflineRecipeSeed.bundledRecipes
    assertEquals(171, recipes.size)
    assertEquals(recipes.size, recipes.map { it.id }.toSet().size)

    val expectedCategories = RecipeCategory.entries.filter { it != RecipeCategory.ALL }.toSet()
    val coveredCategories = recipes.map { it.category }.toSet()
    assertEquals(expectedCategories, coveredCategories)

    val expectedCountries = RecipeCountry.entries.filter { it != RecipeCountry.ALL }.toSet()
    val coveredCountries = recipes.map { it.country }.toSet()
    assertEquals(expectedCountries, coveredCountries)

    val idRegex = Regex("^[a-zA-Z0-9_\\-]+$")
    assertTrue(recipes.all { idRegex.matches(it.id) && it.title.isNotBlank() && it.ingredients.isNotEmpty() && it.steps.isNotEmpty() && it.cookMinutes > 0 })
  }

  @Test
  fun homestyleCatalog_contains70SimpleHomeRecipes() {
    val homestyle = OfflineRecipeHomestyleCatalog.allRecipes
    assertEquals(70, homestyle.size)
    assertEquals(homestyle.size, homestyle.map { it.id }.toSet().size)
    val titles = homestyle.map { it.title }
    assertTrue(titles.any { it.contains("Манная каша", ignoreCase = true) })
    assertTrue(titles.any { it.contains("Горячие бутерброды", ignoreCase = true) })
    assertTrue(titles.any { it.contains("Куриные котлеты", ignoreCase = true) })
    assertTrue(titles.any { it.contains("Шарлотка", ignoreCase = true) })
    assertTrue(titles.any { it.contains("Пшённая каша", ignoreCase = true) })
    assertTrue(titles.any { it.contains("Ленивые вареники", ignoreCase = true) })
    assertTrue(titles.any { it.contains("Домашний гуляш", ignoreCase = true) })
    assertTrue(titles.any { it.contains("Шоколадная колбаса", ignoreCase = true) })
  }

  @Test
  fun photoCatalog_coversAllBundledRecipes() {
    val recipes = OfflineRecipeSeed.bundledRecipes
    val missingIds = recipes.map { it.id }.filter { it !in RecipePhotoCatalog.hintsById }
    assertTrue("Missing photo mappings: $missingIds", missingIds.isEmpty())
    assertTrue(RecipePhotoCatalog.hintsById.values.all { it.ruWiki.isNotBlank() && it.enWiki.isNotBlank() })
  }
}
