package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.model.RecipeCategory
import com.example.ui.components.BlurRevealContainer
import com.example.ui.components.FrostedGlassButton

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AddRecipeDialog(
    onDismiss: () -> Unit,
    onConfirm: (
        title: String,
        category: RecipeCategory,
        description: String,
        cookMinutes: Int,
        servings: Int,
        ingredients: List<String>,
        steps: List<String>
    ) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(RecipeCategory.MAINS) }
    var description by remember { mutableStateOf("") }
    var minutesText by remember { mutableStateOf("25") }
    var servingsText by remember { mutableStateOf("2") }
    var ingredientsText by remember { mutableStateOf("") }
    var stepsText by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Новый рецепт") },
        text = {
            BlurRevealContainer {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Название блюда") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("new_recipe_title")
                )

                Text("Категория", style = MaterialTheme.typography.labelLarge)
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    RecipeCategory.entries.filter { it != RecipeCategory.ALL }.forEach { cat ->
                        val selected = cat == selectedCategory
                        FrostedGlassButton(
                            onClick = { selectedCategory = cat },
                            isAccent = selected,
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = cat.titleRu,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Краткое описание") },
                    maxLines = 2,
                    modifier = Modifier.fillMaxWidth()
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = minutesText,
                        onValueChange = { minutesText = it.filter(Char::isDigit) },
                        label = { Text("Время (мин)") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = servingsText,
                        onValueChange = { servingsText = it.filter(Char::isDigit) },
                        label = { Text("Порции") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                }

                OutlinedTextField(
                    value = ingredientsText,
                    onValueChange = { ingredientsText = it },
                    label = { Text("Ингредиенты (с новой строки)") },
                    minLines = 3,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("new_recipe_ingredients")
                )

                OutlinedTextField(
                    value = stepsText,
                    onValueChange = { stepsText = it },
                    label = { Text("Шаги (с новой строки)") },
                    minLines = 3,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("new_recipe_steps")
                )
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val ings = ingredientsText.lines().map { it.trim() }.filter { it.isNotEmpty() }
                    val stps = stepsText.lines().map { it.trim() }.filter { it.isNotEmpty() }
                    if (title.trim().length >= 2 && ings.isNotEmpty() && stps.isNotEmpty()) {
                        onConfirm(
                            title.trim(),
                            selectedCategory,
                            description.trim(),
                            minutesText.toIntOrNull()?.coerceIn(1, 600) ?: 25,
                            servingsText.toIntOrNull()?.coerceIn(1, 50) ?: 2,
                            ings,
                            stps
                        )
                    }
                },
                modifier = Modifier.testTag("confirm_add_recipe")
            ) {
                Text("Сохранить")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Отмена")
            }
        }
    )
}
