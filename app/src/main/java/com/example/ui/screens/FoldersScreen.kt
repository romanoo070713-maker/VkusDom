package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CreateNewFolder
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.DinnerDining
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.LocalCafe
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.FavoriteFolder
import com.example.data.model.RecipeItem
import com.example.data.model.RecipeUserState
import com.example.data.model.UiState
import com.example.ui.components.FrostedGlassButton
import com.example.ui.components.LiquidGlassCard
import com.example.ui.i18n.LocalAppStrings
import com.example.ui.theme.AzureSecondary
import com.example.ui.theme.EmeraldPrimary

@Composable
fun FoldersScreen(
    foldersState: UiState<List<FavoriteFolder>>,
    selectedFolderId: String?,
    onSelectFolder: (String) -> Unit,
    allRecipes: List<RecipeItem>,
    recipeStates: Map<String, RecipeUserState>,
    onRecipeClick: (String) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onCreateFolder: (String, String, String) -> Unit,
    onRenameFolder: (String, String) -> Unit,
    onDeleteFolder: (String) -> Unit,
    contentPadding: PaddingValues
) {
    val strings = LocalAppStrings.current
    var showCreateDialog by remember { mutableStateOf(false) }
    var folderToRename by remember { mutableStateOf<FavoriteFolder?>(null) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = contentPadding.calculateTopPadding() + 8.dp,
            bottom = contentPadding.calculateBottomPadding() + 16.dp
        ),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = strings.foldersScreenHint,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f)
                )
                FrostedGlassButton(
                    onClick = { showCreateDialog = true },
                    isAccent = true,
                    shape = CircleShape,
                    modifier = Modifier.testTag("create_folder_button")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CreateNewFolder,
                            contentDescription = strings.newFolderButton,
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = strings.newFolderButton,
                            style = MaterialTheme.typography.labelLarge,
                            color = Color.White
                        )
                    }
                }
            }
        }

        when (foldersState) {
            is UiState.Loading -> {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
            }

            is UiState.Error -> {
                item {
                    LiquidGlassCard(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = foldersState.message,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }

            is UiState.Success -> {
                val folders = foldersState.data
                val activeFolderId = selectedFolderId?.takeIf { id -> folders.any { it.id == id } }
                    ?: folders.firstOrNull()?.id

                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(folders, key = { it.id }) { folder ->
                            val isSelected = folder.id == activeFolderId
                            val count = recipeStates.values.count { state ->
                                folder.id in state.folderIds || (folder.defaultFolder && state.favorite && state.folderIds.isEmpty())
                            }

                            LiquidGlassCard(
                                shape = RoundedCornerShape(22.dp),
                                cornerRadiusDp = 22.dp,
                                onClick = { onSelectFolder(folder.id) },
                                modifier = Modifier
                                    .testTag("folder_tab_${folder.id}")
                            ) {
                                Row(
                                    modifier = Modifier
                                        .background(
                                            if (isSelected) EmeraldPrimary.copy(alpha = 0.16f)
                                            else Color.Transparent
                                        )
                                        .padding(horizontal = 14.dp, vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(38.dp)
                                            .clip(CircleShape)
                                            .background(parseHexSafe(folder.colorHex).copy(alpha = 0.2f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = folderIconForName(folder.iconName),
                                            contentDescription = null,
                                            tint = parseHexSafe(folder.colorHex),
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                    Column {
                                        Text(
                                            text = folder.name,
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold
                                        )
                                        Text(
                                            text = "$count ${strings.dishesCountSuffix}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    if (!folder.defaultFolder && isSelected) {
                                        IconButton(
                                            onClick = { folderToRename = folder },
                                            modifier = Modifier.size(32.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.Edit,
                                                contentDescription = "Переименовать папку",
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                        IconButton(
                                            onClick = { onDeleteFolder(folder.id) },
                                            modifier = Modifier.size(32.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.Delete,
                                                contentDescription = "Удалить папку",
                                                tint = MaterialTheme.colorScheme.error,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                val activeFolder = folders.firstOrNull { it.id == activeFolderId }
                val savedRecipesInFolder = if (activeFolder == null) {
                    emptyList()
                } else {
                    allRecipes.filter { recipe ->
                        val st = recipeStates[recipe.id] ?: return@filter false
                        activeFolder.id in st.folderIds ||
                            (activeFolder.defaultFolder && st.favorite && st.folderIds.isEmpty())
                    }
                }

                if (savedRecipesInFolder.isEmpty()) {
                    item {
                        LiquidGlassCard(modifier = Modifier.fillMaxWidth()) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(28.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Folder,
                                    contentDescription = null,
                                    tint = AzureSecondary,
                                    modifier = Modifier.size(42.dp)
                                )
                                Text(
                                    text = strings.emptyFolderTitle,
                                    style = MaterialTheme.typography.titleLarge
                                )
                                Text(
                                    text = strings.emptyFolderHint,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                } else {
                    items(savedRecipesInFolder, key = { it.id }) { recipe ->
                        val state = recipeStates[recipe.id]
                        RecipeGridCardOverhauled(
                            recipe = recipe,
                            isFavorite = state?.favorite == true,
                            hasNote = !state?.personalNote.isNullOrBlank(),
                            onClick = { onRecipeClick(recipe.id) },
                            onToggleFavorite = { onToggleFavorite(recipe.id) }
                        )
                    }
                }
            }
        }
    }

    if (showCreateDialog) {
        CreateFolderDialog(
            onDismiss = { showCreateDialog = false },
            onConfirm = { name, colorHex, iconName ->
                onCreateFolder(name, colorHex, iconName)
                showCreateDialog = false
            }
        )
    }

    folderToRename?.let { folder ->
        var newName by remember(folder.id) { mutableStateOf(folder.name) }
        AlertDialog(
            onDismissRequest = { folderToRename = null },
            title = { Text("Переименовать папку") },
            text = {
                OutlinedTextField(
                    value = newName,
                    onValueChange = { newName = it },
                    label = { Text("Название") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (newName.isNotBlank()) {
                            onRenameFolder(folder.id, newName)
                            folderToRename = null
                        }
                    }
                ) {
                    Text("Сохранить")
                }
            },
            dismissButton = {
                TextButton(onClick = { folderToRename = null }) {
                    Text("Отмена")
                }
            }
        )
    }
}

@Composable
private fun CreateFolderDialog(
    onDismiss: () -> Unit,
    onConfirm: (String, String, String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    val colors = listOf("#0B8A70", "#0284C7", "#0D9488", "#F59E0B")
    var selectedColor by remember { mutableStateOf(colors.first()) }
    val icons = listOf("favorite", "dinner", "eco", "star", "local_cafe")
    var selectedIcon by remember { mutableStateOf(icons.first()) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Новая папка") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Название папки") },
                    placeholder = { Text("Например: Быстрый ужин") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("folder_name_input")
                )
                Text("Цвет и иконка", style = MaterialTheme.typography.labelLarge)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    icons.forEachIndexed { idx, iconKey ->
                        val hex = colors[idx % colors.size]
                        val selected = selectedIcon == iconKey
                        FrostedGlassButton(
                            onClick = {
                                selectedIcon = iconKey
                                selectedColor = hex
                            },
                            isAccent = selected,
                            shape = CircleShape,
                            contentPadding = PaddingValues(0.dp),
                            modifier = Modifier.size(44.dp)
                        ) {
                            Icon(
                                imageVector = folderIconForName(iconKey),
                                contentDescription = iconKey,
                                tint = if (selected) Color.White else parseHexSafe(hex),
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (name.isNotBlank()) {
                        onConfirm(name, selectedColor, selectedIcon)
                    }
                },
                modifier = Modifier.testTag("confirm_create_folder")
            ) {
                Text("Создать")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Отмена")
            }
        }
    )
}

fun folderIconForName(iconName: String) = when (iconName) {
    "dinner" -> Icons.Rounded.DinnerDining
    "eco" -> Icons.Rounded.Eco
    "star" -> Icons.Rounded.Star
    "local_cafe" -> Icons.Rounded.LocalCafe
    else -> Icons.Rounded.Favorite
}

fun parseHexSafe(hex: String): Color = try {
    Color(android.graphics.Color.parseColor(hex))
} catch (_: Exception) {
    EmeraldPrimary
}
