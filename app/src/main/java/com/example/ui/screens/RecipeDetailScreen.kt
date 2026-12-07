package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckBox
import androidx.compose.material.icons.rounded.CheckBoxOutlineBlank
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.FolderSpecial
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.QrCode2
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.data.model.FavoriteFolder
import com.example.data.model.RecipeItem
import com.example.data.model.RecipeUserState
import com.example.ui.components.FrostedGlassButton
import com.example.ui.components.LiquidGlassCard
import com.example.ui.components.RecipePhotoImage
import com.example.ui.components.RecipeQrShareDialog
import com.example.ui.i18n.LocalAppStrings
import com.example.ui.i18n.localizedTitle
import com.example.ui.theme.AzureSecondary
import com.example.ui.theme.EmeraldPrimary

@Composable
fun RecipeDetailScreen(
    recipe: RecipeItem,
    userState: RecipeUserState?,
    folders: List<FavoriteFolder>,
    onBack: () -> Unit,
    onToggleFavorite: () -> Unit,
    onAssignFolders: (List<String>) -> Unit,
    onSaveNote: (String) -> Unit,
    onStartStepTimer: (Int, String) -> Unit,
    onShowMessage: (String) -> Unit,
    onShareToChat: (() -> Unit)? = null,
    onDeleteCustomRecipe: (() -> Unit)? = null,
    keepScreenOn: Boolean = true
) {
    val view = LocalView.current
    androidx.compose.runtime.DisposableEffect(view, keepScreenOn) {
        val prev = view.keepScreenOn
        if (keepScreenOn) {
            view.keepScreenOn = true
        }
        onDispose { view.keepScreenOn = prev }
    }
    var noteText by remember(recipe.id) { mutableStateOf(userState?.personalNote ?: "") }
    LaunchedEffect(userState?.personalNote) {
        if (userState != null && noteText != userState.personalNote && noteText.isEmpty()) {
            noteText = userState.personalNote
        }
    }
    var showFolderPicker by remember { mutableStateOf(false) }
    var showQrShareDialog by remember { mutableStateOf(false) }
    val checkedIngredients = remember(recipe.id) { mutableStateMapOf<Int, Boolean>() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Top Action Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            FrostedGlassButton(
                onClick = onBack,
                shape = CircleShape,
                contentPadding = PaddingValues(0.dp),
                modifier = Modifier
                    .size(48.dp)
                    .testTag("detail_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Назад",
                    tint = MaterialTheme.colorScheme.onSurface
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (onDeleteCustomRecipe != null) {
                    FrostedGlassButton(
                        onClick = onDeleteCustomRecipe,
                        shape = CircleShape,
                        contentPadding = PaddingValues(0.dp),
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Delete,
                            contentDescription = "Удалить рецепт",
                            tint = MaterialTheme.colorScheme.error
                        )
                    }
                }

                if (onShareToChat != null) {
                    FrostedGlassButton(
                        onClick = onShareToChat,
                        shape = CircleShape,
                        contentPadding = PaddingValues(0.dp),
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("detail_share_chat_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Forum,
                            contentDescription = LocalAppStrings.current.chatShareRecipeBtn,
                            tint = AzureSecondary
                        )
                    }
                }

                FrostedGlassButton(
                    onClick = { showQrShareDialog = true },
                    shape = CircleShape,
                    contentPadding = PaddingValues(0.dp),
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("detail_qr_share_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.QrCode2,
                        contentDescription = "Поделиться QR-кодом",
                        tint = EmeraldPrimary
                    )
                }

                FrostedGlassButton(
                    onClick = { showFolderPicker = true },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.testTag("detail_folders_button")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.FolderSpecial,
                            contentDescription = null,
                            tint = AzureSecondary,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "В папку",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                FrostedGlassButton(
                    onClick = onToggleFavorite,
                    isAccent = userState?.favorite == true,
                    shape = CircleShape,
                    contentPadding = PaddingValues(0.dp),
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("detail_favorite_button")
                ) {
                    Icon(
                        imageVector = if (userState?.favorite == true) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                        contentDescription = "Избранное",
                        tint = if (userState?.favorite == true) Color.White else EmeraldPrimary
                    )
                }
            }
        }

        // Hero Image & Title
        LiquidGlassCard(modifier = Modifier.fillMaxWidth()) {
            Column {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(210.dp)
                ) {
                    RecipePhotoImage(
                        imageUrl = recipe.imageUrl,
                        fallbackImageKey = recipe.imageKey,
                        contentDescription = recipe.title,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    listOf(Color.Transparent, Color(0x99042228))
                                )
                            )
                    )
                    val strings = LocalAppStrings.current
                    Text(
                        text = "${recipe.country.localizedTitle(strings)} • ${recipe.category.localizedTitle(strings)}",
                        style = MaterialTheme.typography.labelLarge,
                        color = Color.White,
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(14.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(EmeraldPrimary.copy(alpha = 0.85f))
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = recipe.title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = recipe.description,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        MetaBadge(Icons.Rounded.Schedule, "${recipe.cookMinutes} мин")
                        MetaBadge(Icons.Rounded.Restaurant, "${recipe.servings} порц.")
                        MetaBadge(Icons.Rounded.LocalFireDepartment, "${recipe.calories} ккал")
                    }
                }
            }
        }

        // Start full recipe timer button
        FrostedGlassButton(
            onClick = { onStartStepTimer(recipe.cookMinutes, recipe.title) },
            isAccent = true,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .testTag("detail_start_timer_button")
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Rounded.Timer, contentDescription = null, tint = Color.White)
                Text(
                    text = "Запустить общий таймер (${recipe.cookMinutes} мин)",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White
                )
            }
        }

        // Ingredients Checklist
        LiquidGlassCard(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Ингредиенты",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                recipe.ingredients.forEachIndexed { index, ing ->
                    val checked = checkedIngredients[index] == true
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { checkedIngredients[index] = !checked }
                            .padding(vertical = 6.dp, horizontal = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = if (checked) Icons.Rounded.CheckBox else Icons.Rounded.CheckBoxOutlineBlank,
                            contentDescription = null,
                            tint = if (checked) EmeraldPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = ing,
                            style = MaterialTheme.typography.bodyLarge,
                            textDecoration = if (checked) TextDecoration.LineThrough else TextDecoration.None,
                            color = if (checked) MaterialTheme.colorScheme.onSurfaceVariant
                            else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        // Cooking Steps with Per-Step Timer
        LiquidGlassCard(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Приготовление",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                recipe.steps.forEach { step ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.55f))
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Шаг ${step.stepNumber}",
                            style = MaterialTheme.typography.labelLarge,
                            color = EmeraldPrimary
                        )
                        Text(
                            text = step.instruction,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (step.timerMinutes != null) {
                            FrostedGlassButton(
                                onClick = {
                                    onStartStepTimer(
                                        step.timerMinutes,
                                        "${recipe.title} • Шаг ${step.stepNumber}"
                                    )
                                },
                                shape = RoundedCornerShape(12.dp),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                                modifier = Modifier.testTag("step_timer_${step.stepNumber}")
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Timer,
                                        contentDescription = null,
                                        tint = AzureSecondary,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = "Таймер: ${step.timerMinutes} мин",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = AzureSecondary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Personal Note Card (Synced across devices)
        LiquidGlassCard(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.EditNote,
                        contentDescription = null,
                        tint = EmeraldPrimary
                    )
                    Text(
                        text = "Личная заметка к рецепту",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                OutlinedTextField(
                    value = noteText,
                    onValueChange = { noteText = it },
                    placeholder = { Text("Например: добавить чуть меньше соли, подавать с зеленью...") },
                    minLines = 3,
                    maxLines = 6,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("personal_note_input")
                )
                FrostedGlassButton(
                    onClick = { onSaveNote(noteText) },
                    isAccent = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("save_note_button")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Rounded.Save, contentDescription = null, tint = Color.White)
                        Text(
                            text = "Сохранить заметку",
                            style = MaterialTheme.typography.labelLarge,
                            color = Color.White
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
    }

    if (showFolderPicker) {
        val currentSelection = remember(userState) {
            mutableStateMapOf<String, Boolean>().apply {
                folders.forEach { folder ->
                    put(folder.id, folder.id in (userState?.folderIds ?: emptyList()))
                }
            }
        }

        AlertDialog(
            onDismissRequest = { showFolderPicker = false },
            title = { Text("Сохранить в папки") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    if (folders.isEmpty()) {
                        Text("Создайте папку на вкладке «Папки», чтобы добавлять туда рецепты.")
                    } else {
                        folders.forEach { folder ->
                            val checked = currentSelection[folder.id] == true
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { currentSelection[folder.id] = !checked }
                                    .padding(vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Checkbox(
                                    checked = checked,
                                    onCheckedChange = { currentSelection[folder.id] = it }
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(folder.name, style = MaterialTheme.typography.bodyLarge)
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val chosen = currentSelection.filterValues { it }.keys.toList()
                        onAssignFolders(chosen)
                        showFolderPicker = false
                    },
                    modifier = Modifier.testTag("confirm_folder_assign")
                ) {
                    Text("Сохранить")
                }
            },
            dismissButton = {
                TextButton(onClick = { showFolderPicker = false }) {
                    Text("Отмена")
                }
            }
        )
    }

    if (showQrShareDialog) {
        RecipeQrShareDialog(
            recipe = recipe,
            onDismiss = { showQrShareDialog = false },
            onCopiedMessage = { msg -> onShowMessage(msg) }
        )
    }
}

@Composable
private fun MetaBadge(icon: androidx.compose.ui.graphics.vector.ImageVector, text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(EmeraldPrimary.copy(alpha = 0.12f))
            .padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = EmeraldPrimary,
            modifier = Modifier.size(16.dp)
        )
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
