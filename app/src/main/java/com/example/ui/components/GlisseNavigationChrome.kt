package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.CloudOff
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.QrCodeScanner
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.data.model.FavoriteFolder
import com.example.data.model.RecipeCategory
import com.example.data.model.RecipeCountry
import com.example.data.model.RecipeUserState
import com.example.ui.i18n.LocalAppStrings
import com.example.ui.i18n.localizedTitle
import com.example.ui.theme.AzureSecondary
import com.example.ui.theme.DarkGlassBorder
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.JetBrainsMonoFontFamily
import kotlinx.coroutines.withTimeoutOrNull
import kotlin.math.abs
import kotlin.math.roundToInt

/**
 * Glisse-style floating blurred translucent top Toolbar with grouped capsule controls,
 * SidebarTrigger, ToolbarTitle, spacer, and frosted icon pill clusters.
 */
@Composable
fun GlisseTopToolbar(
    title: String,
    isOnline: Boolean,
    onOpenSidebar: () -> Unit,
    onScanQrClick: () -> Unit,
    onAddRecipeClick: () -> Unit,
    onChatClick: () -> Unit = {},
    onSettingsClick: () -> Unit,
    userInitial: String,
    userNickColorHex: String = "",
    userBadgeKey: String = "",
    onAccountClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isDark = isAppDarkTheme()
    val blurScale = LocalBlurIntensity.current.scale
    val strings = LocalAppStrings.current
    val pillBorder = if (isDark) DarkGlassBorder else Color(0x18000000)

    Box(modifier = modifier.fillMaxWidth()) {
        // Blurred soft-focus atmospheric scrim behind top toolbar
        val barBackdropColor = if (isDark) Color(0xFF0E1015) else Color(0xFFF6F7FA)
        Box(
            modifier = Modifier
                .matchParentSize()
                .then(if (blurScale > 0f) Modifier.blur((20f * blurScale).dp) else Modifier)
                .background(
                    Brush.verticalGradient(
                        listOf(
                            barBackdropColor.copy(alpha = 0.88f),
                            barBackdropColor.copy(alpha = 0.56f),
                            Color.Transparent
                        )
                    )
                )
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Left Group: SidebarTrigger + Sync Status indicator with blurred glass pill
            Box(
                modifier = Modifier
                    .shadow(6.dp, CircleShape, ambientColor = Color.Black.copy(alpha = 0.09f))
                    .clip(CircleShape)
                    .border(1.dp, pillBorder, CircleShape)
            ) {
                FrostedBlurBackdrop(
                    shape = CircleShape,
                    isDark = isDark,
                    blurRadius = 16.dp,
                    tintAlpha = if (isDark) 0.78f else 0.86f,
                    modifier = Modifier.matchParentSize()
                )
                Row(
                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onOpenSidebar,
                        modifier = Modifier
                            .size(40.dp)
                            .testTag("sidebar_trigger")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Menu,
                            contentDescription = strings.openSidebar,
                            tint = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Box(
                        modifier = Modifier
                            .padding(end = 10.dp)
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(if (isOnline) EmeraldPrimary else AzureSecondary)
                    )
                }
            }

            // ToolbarTitle
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = if (isOnline) Icons.Rounded.CloudDone else Icons.Rounded.CloudOff,
                        contentDescription = null,
                        tint = if (isOnline) EmeraldPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(12.dp)
                    )
                    Text(
                        text = if (isOnline) strings.syncOnline else strings.syncOffline,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Right Action Cluster: Glisse grouped frosted blurred pill [QR | Add | Settings]
            Box(
                modifier = Modifier
                    .shadow(6.dp, CircleShape, ambientColor = Color.Black.copy(alpha = 0.09f))
                    .clip(CircleShape)
                    .border(1.dp, pillBorder, CircleShape)
            ) {
                FrostedBlurBackdrop(
                    shape = CircleShape,
                    isDark = isDark,
                    blurRadius = 16.dp,
                    tintAlpha = if (isDark) 0.78f else 0.86f,
                    modifier = Modifier.matchParentSize()
                )
                Row(
                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onChatClick,
                        modifier = Modifier
                            .size(40.dp)
                            .testTag("chat_toolbar_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Forum,
                            contentDescription = strings.chatTitle,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Box(
                        modifier = Modifier
                            .width(1.dp)
                            .height(18.dp)
                            .background(pillBorder)
                    )
                    IconButton(
                        onClick = onScanQrClick,
                        modifier = Modifier
                            .size(40.dp)
                            .testTag("scan_qr_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.QrCodeScanner,
                            contentDescription = strings.scanQr,
                            tint = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Box(
                        modifier = Modifier
                            .width(1.dp)
                            .height(18.dp)
                            .background(pillBorder)
                    )
                    IconButton(
                        onClick = onAddRecipeClick,
                        modifier = Modifier
                            .size(40.dp)
                            .testTag("add_recipe_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Add,
                            contentDescription = strings.addRecipe,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Box(
                        modifier = Modifier
                            .width(1.dp)
                            .height(18.dp)
                            .background(pillBorder)
                    )
                    IconButton(
                        onClick = onSettingsClick,
                        modifier = Modifier
                            .size(40.dp)
                            .testTag("settings_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Settings,
                            contentDescription = strings.settingsTitle,
                            tint = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            // Account pill
            val customRing = remember(userNickColorHex) { parseNickColorOrNull(userNickColorHex) }
            Box(modifier = Modifier.size(46.dp)) {
                FrostedGlassButton(
                    onClick = onAccountClick,
                    shape = CircleShape,
                    contentPadding = PaddingValues(0.dp),
                    modifier = Modifier
                        .size(44.dp)
                        .align(Alignment.Center)
                        .then(
                            if (customRing != null) {
                                Modifier.border(2.dp, customRing, CircleShape)
                            } else Modifier
                        )
                        .testTag("account_button")
                ) {
                    Text(
                        text = userInitial,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = customRing ?: MaterialTheme.colorScheme.onSurface
                    )
                }
                if (userBadgeKey.isNotBlank()) {
                    VectorSmileyBadge(
                        badgeKey = userBadgeKey,
                        size = 16.dp,
                        modifier = Modifier.align(Alignment.BottomEnd)
                    )
                }
            }
        }
    }
}

/**
 * Glisse-style minimalist Sidebar content (SearchField, Quick Links, Collapsible Categories,
 * Collapsible Favorite Folders with badges, Settings, and User Footer).
 */
@Composable
fun GlisseSidebarContent(
    searchQuery: String,
    selectedCategory: RecipeCategory,
    selectedCountry: RecipeCountry,
    totalRecipeCount: Int,
    folders: List<FavoriteFolder>,
    recipeStates: Map<String, RecipeUserState>,
    userDisplayName: String,
    userEmail: String,
    userHandle: String = "",
    userNickColorHex: String = "",
    userBadgeKey: String = "",
    isAdmin: Boolean = false,
    onSearchQueryChange: (String) -> Unit,
    onSelectCategory: (RecipeCategory) -> Unit,
    onSelectCountry: (RecipeCountry) -> Unit,
    onNavigateFolders: (String) -> Unit,
    onNavigateSearch: () -> Unit,
    onNavigateChat: () -> Unit = {},
    onNavigateTimer: () -> Unit,
    onNavigateSettings: () -> Unit,
    onCustomizeProfileClick: () -> Unit = {},
    onOpenAdminPanel: () -> Unit = {},
    onAccountClick: () -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isDark = isAppDarkTheme()
    val strings = LocalAppStrings.current
    var libraryExpanded by remember { mutableStateOf(true) }
    var countriesExpanded by remember { mutableStateOf(false) }
    var foldersExpanded by remember { mutableStateOf(true) }

    Column(
        modifier = modifier
            .fillMaxHeight()
            .width(292.dp)
            .background(if (isDark) Color(0xF214171F) else Color(0xF2F8F9FB))
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(14.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = strings.appName,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                IconButton(onClick = onClose, modifier = Modifier.size(36.dp)) {
                    Icon(
                        imageVector = Icons.Rounded.Menu,
                        contentDescription = strings.hideSidebar,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearchQueryChange,
                placeholder = { Text(strings.searchPlaceholder, style = MaterialTheme.typography.bodyMedium) },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Rounded.Search,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = if (isDark) Color(0xFF1E222D) else Color.White,
                    unfocusedContainerColor = if (isDark) Color(0xFF1E222D) else Color.White,
                    focusedBorderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
                    unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                ),
                modifier = Modifier.fillMaxWidth()
            )

            SidebarNavItem(
                label = strings.allRecipesLabel,
                badge = totalRecipeCount.toString(),
                selected = selectedCategory == RecipeCategory.ALL,
                onClick = {
                    onSelectCategory(RecipeCategory.ALL)
                    onClose()
                }
            )
            SidebarNavItem(
                label = strings.pantryMatchLabel,
                badge = null,
                selected = false,
                onClick = {
                    onNavigateSearch()
                    onClose()
                }
            )
            SidebarNavItem(
                label = strings.cookingTimerLabel,
                badge = null,
                selected = false,
                onClick = {
                    onNavigateTimer()
                    onClose()
                }
            )
            SidebarNavItem(
                label = strings.chatTitle,
                badge = null,
                selected = false,
                icon = Icons.Rounded.Forum,
                modifier = Modifier.testTag("sidebar_chat_item"),
                onClick = {
                    onNavigateChat()
                    onClose()
                }
            )
            SidebarNavItem(
                label = strings.subCustomizeTitle,
                badge = null,
                selected = false,
                icon = Icons.Rounded.Palette,
                modifier = Modifier.testTag("sidebar_customize_profile_item"),
                onClick = {
                    onCustomizeProfileClick()
                    onClose()
                }
            )
            if (isAdmin) {
                SidebarNavItem(
                    label = strings.adminButtonLabel,
                    badge = null,
                    selected = false,
                    icon = Icons.Rounded.AdminPanelSettings,
                    modifier = Modifier.testTag("sidebar_admin_item"),
                    onClick = {
                        onOpenAdminPanel()
                        onClose()
                    }
                )
            }
            SidebarNavItem(
                label = strings.settingsTitle,
                badge = null,
                selected = false,
                icon = Icons.Rounded.Settings,
                modifier = Modifier.testTag("sidebar_settings_item"),
                onClick = {
                    onNavigateSettings()
                    onClose()
                }
            )

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { libraryExpanded = !libraryExpanded }
                    .padding(horizontal = 6.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = strings.categoriesLabel,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Icon(
                    imageVector = if (libraryExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(18.dp)
                )
            }

            AnimatedVisibility(visible = libraryExpanded) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    RecipeCategory.entries.filter { it != RecipeCategory.ALL }.forEach { cat ->
                        SidebarNavItem(
                            label = cat.localizedTitle(strings),
                            badge = null,
                            selected = selectedCategory == cat,
                            onClick = {
                                onSelectCategory(cat)
                                onClose()
                            }
                        )
                    }
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            // Collapsible Countries Group
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { countriesExpanded = !countriesExpanded }
                    .padding(horizontal = 6.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = strings.countriesLabel,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Icon(
                    imageVector = if (countriesExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(18.dp)
                )
            }

            AnimatedVisibility(visible = countriesExpanded) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    RecipeCountry.entries.forEach { country ->
                        SidebarNavItem(
                            label = country.localizedTitle(strings),
                            badge = null,
                            selected = selectedCountry == country,
                            icon = Icons.Rounded.Public,
                            onClick = {
                                onSelectCountry(country)
                                onClose()
                            }
                        )
                    }
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { foldersExpanded = !foldersExpanded }
                    .padding(horizontal = 6.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = strings.favoriteFoldersLabel,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Icon(
                    imageVector = if (foldersExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(18.dp)
                )
            }

            AnimatedVisibility(visible = foldersExpanded) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    folders.forEach { folder ->
                        val count = recipeStates.values.count { state ->
                            folder.id in state.folderIds || (folder.defaultFolder && state.favorite && state.folderIds.isEmpty())
                        }
                        SidebarNavItem(
                            label = folder.name,
                            badge = if (count > 0) count.toString() else null,
                            selected = false,
                            icon = Icons.Rounded.Folder,
                            onClick = {
                                onNavigateFolders(folder.id)
                                onClose()
                            }
                        )
                    }
                }
            }
        }

        Column {
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .clickable(onClick = onAccountClick)
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = userDisplayName.firstOrNull()?.uppercase() ?: "Г",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    SubscriberNicknameRow(
                        displayName = userDisplayName,
                        handle = "",
                        colorHex = userNickColorHex,
                        badgeKey = userBadgeKey,
                        showHandle = false,
                        badgeSize = 16.dp
                    )
                    val secondaryText = if (userHandle.isNotBlank()) "@$userHandle" else userEmail
                    if (secondaryText.isNotBlank()) {
                        Text(
                            text = secondaryText,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SidebarNavItem(
    label: String,
    badge: String?,
    selected: Boolean,
    icon: ImageVector? = null,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val bg = if (selected) MaterialTheme.colorScheme.primary.copy(alpha = 0.12f) else Color.Transparent
    val textColor = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(bg)
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.weight(1f)
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = textColor,
                    modifier = Modifier.size(16.dp)
                )
            }
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                color = textColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        if (badge != null) {
            Text(
                text = badge,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

data class DockDestination(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val testTag: String
)

/**
 * Minimalist Glisse floating blurred TabBar pill at the bottom of the screen
 * with interactive finger-hold & drag sliding pill indicator.
 */
@Composable
fun LiquidGlassBottomDock(
    destinations: List<DockDestination>,
    currentRoute: String,
    onNavigate: (String) -> Unit,
    activeTimerSeconds: Int?,
    isTimerRunning: Boolean,
    onTimerPillClick: () -> Unit,
    onToggleTimerPause: () -> Unit,
    hapticsEnabled: Boolean = true,
    modifier: Modifier = Modifier
) {
    val isDark = isAppDarkTheme()
    val blurScale = LocalBlurIntensity.current.scale
    val strings = LocalAppStrings.current
    val density = LocalDensity.current
    val haptics = LocalHapticFeedback.current
    val tabBarBorder = if (isDark) Color(0x2EFFFFFF) else Color(0x18000000)

    val selectedIndex = destinations.indexOfFirst { it.route == currentRoute }.coerceAtLeast(0)
    var rowWidthPx by remember { mutableFloatStateOf(0f) }
    var isGliding by remember { mutableStateOf(false) }
    var dragCenterPx by remember { mutableFloatStateOf(0f) }
    var hoveredIndex by remember { mutableIntStateOf(selectedIndex) }

    val tabWidthPx = if (destinations.isNotEmpty() && rowWidthPx > 0f) {
        rowWidthPx / destinations.size
    } else 0f

    val targetCenterPx = if (isGliding && tabWidthPx > 0f) {
        dragCenterPx.coerceIn(tabWidthPx / 2f, rowWidthPx - tabWidthPx / 2f)
    } else if (tabWidthPx > 0f) {
        selectedIndex * tabWidthPx + tabWidthPx / 2f
    } else 0f

    val animatedCenterPx by animateFloatAsState(
        targetValue = targetCenterPx,
        animationSpec = if (isGliding) {
            spring(stiffness = Spring.StiffnessHigh, dampingRatio = Spring.DampingRatioNoBouncy)
        } else {
            spring(stiffness = Spring.StiffnessMediumLow, dampingRatio = Spring.DampingRatioLowBouncy)
        },
        label = "sliding_pill_center"
    )

    val pillScale by animateFloatAsState(
        targetValue = if (isGliding) 1.07f else 1f,
        animationSpec = spring(stiffness = Spring.StiffnessMedium, dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "sliding_pill_scale"
    )

    val pillBlurGlow by animateDpAsState(
        targetValue = if (isGliding) (14f * blurScale).dp else (6f * blurScale).dp,
        label = "sliding_pill_glow_blur"
    )

    val activeHighlightIndex = if (isGliding) hoveredIndex else selectedIndex

    Box(modifier = modifier.fillMaxWidth()) {
        // Soft blurred gradient mist behind bottom bar
        val dockScrimColor = if (isDark) Color(0xFF0C0E13) else Color(0xFFECEFF5)
        Box(
            modifier = Modifier
                .matchParentSize()
                .then(if (blurScale > 0f) Modifier.blur((22f * blurScale).dp) else Modifier)
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color.Transparent,
                            dockScrimColor.copy(alpha = 0.62f),
                            dockScrimColor.copy(alpha = 0.90f)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (activeTimerSeconds != null && activeTimerSeconds > 0) {
                val mins = activeTimerSeconds / 60
                val secs = activeTimerSeconds % 60
                val formatted = "%02d:%02d".format(mins, secs)

                LiquidGlassCard(
                    shape = CircleShape,
                    cornerRadiusDp = 999.dp,
                    onClick = onTimerPillClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("floating_timer_pill")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Timer,
                                contentDescription = strings.cookingTimerLabel,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(17.dp)
                            )
                            Text(
                                text = strings.cookingTimerLabel,
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = formatted,
                                fontFamily = JetBrainsMonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            IconButton(
                                onClick = onToggleTimerPause,
                                modifier = Modifier.size(32.dp)
                            ) {
                                Icon(
                                    imageVector = if (isTimerRunning) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                                    contentDescription = if (isTimerRunning) strings.timerPause else strings.timerStart,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Glisse Blurred TabBar Capsule with finger-following sliding pill
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = 12.dp,
                        shape = CircleShape,
                        ambientColor = Color.Black.copy(alpha = 0.12f),
                        spotColor = Color.Black.copy(alpha = 0.14f)
                    )
                    .clip(CircleShape)
                    .border(1.dp, tabBarBorder, CircleShape)
            ) {
                FrostedBlurBackdrop(
                    shape = CircleShape,
                    isDark = isDark,
                    blurRadius = 18.dp,
                    tintAlpha = if (isDark) 0.78f else 0.86f,
                    modifier = Modifier.matchParentSize()
                )

                // Top specular glass sheen
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .drawWithContent {
                            drawContent()
                            drawLine(
                                color = Color.White.copy(alpha = if (isDark) 0.16f else 0.85f),
                                start = Offset(28.dp.toPx(), 1f),
                                end = Offset(size.width - 28.dp.toPx(), 1f),
                                strokeWidth = 1.6f
                            )
                        }
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 6.dp, vertical = 5.dp)
                        .onSizeChanged { rowWidthPx = it.width.toFloat() }
                        .pointerInput(destinations, rowWidthPx, hapticsEnabled) {
                            awaitEachGesture {
                                try {
                                    val down = awaitFirstDown(requireUnconsumed = false)
                                    if (rowWidthPx <= 0f || destinations.isEmpty()) return@awaitEachGesture
                                    val segWidth = rowWidthPx / destinations.size
                                    val startX = down.position.x.coerceIn(0f, rowWidthPx)
                                    var currentX = startX
                                    var enteredGlide = false
                                    val touchSlop = viewConfiguration.touchSlop
                                    val holdThresholdMs = 135L
                                    val downMillis = System.currentTimeMillis()

                                    while (true) {
                                        val remaining = (holdThresholdMs - (System.currentTimeMillis() - downMillis))
                                            .coerceAtLeast(16L)
                                        val event = if (!enteredGlide) {
                                            withTimeoutOrNull(remaining) { awaitPointerEvent() }
                                        } else {
                                            awaitPointerEvent()
                                        }

                                        if (event == null) {
                                            // Hold threshold elapsed -> activate interactive pill gliding
                                            enteredGlide = true
                                            isGliding = true
                                            dragCenterPx = currentX
                                            hoveredIndex = (currentX / segWidth).toInt()
                                                .coerceIn(0, destinations.lastIndex)
                                            if (hapticsEnabled) {
                                                haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                                            }
                                            continue
                                        }

                                        val change = event.changes.firstOrNull { it.id == down.id }
                                            ?: event.changes.firstOrNull()
                                        if (change == null || !change.pressed) {
                                            val chosenIdx = (currentX / segWidth).toInt()
                                                .coerceIn(0, destinations.lastIndex)
                                            isGliding = false
                                            onNavigate(destinations[chosenIdx].route)
                                            break
                                        }

                                        currentX = change.position.x.coerceIn(0f, rowWidthPx)
                                        val moved = abs(change.position.x - startX)
                                        if (!enteredGlide && moved > touchSlop) {
                                            enteredGlide = true
                                            isGliding = true
                                            if (hapticsEnabled) {
                                                haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                                            }
                                        }

                                        if (enteredGlide) {
                                            change.consume()
                                            dragCenterPx = currentX
                                            val nextIdx = (currentX / segWidth).toInt()
                                                .coerceIn(0, destinations.lastIndex)
                                            if (nextIdx != hoveredIndex) {
                                                hoveredIndex = nextIdx
                                                if (hapticsEnabled) {
                                                    haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                                }
                                            }
                                        }
                                    }
                                } finally {
                                    isGliding = false
                                }
                            }
                        }
                ) {
                    // Sliding liquid-glass pill following the finger
                    if (tabWidthPx > 0f) {
                        val pillWidthDp = with(density) { tabWidthPx.toDp() }
                        val pillLeftPx = (animatedCenterPx - tabWidthPx / 2f)
                            .coerceIn(0f, (rowWidthPx - tabWidthPx).coerceAtLeast(0f))

                        val pillBg = if (isGliding) {
                            if (isDark) Color(0x4DFFFFFF) else Color(0xF5FFFFFF)
                        } else {
                            if (isDark) Color(0x30FFFFFF) else Color(0xFFE9EFF8)
                        }
                        val pillStroke = if (isGliding) {
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
                        } else {
                            if (isDark) Color(0x38FFFFFF) else Color(0x16000000)
                        }

                        Box(
                            modifier = Modifier
                                .offset { IntOffset(pillLeftPx.roundToInt(), 0) }
                                .width(pillWidthDp)
                                .height(52.dp)
                                .graphicsLayer {
                                    scaleX = pillScale
                                    scaleY = pillScale
                                }
                        ) {
                            if (pillBlurGlow > 0.dp) {
                                Box(
                                    modifier = Modifier
                                        .matchParentSize()
                                        .blur(pillBlurGlow)
                                        .clip(CircleShape)
                                        .background(
                                            MaterialTheme.colorScheme.primary.copy(
                                                alpha = if (isGliding) 0.24f else 0.08f
                                            )
                                        )
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .matchParentSize()
                                    .shadow(
                                        elevation = if (isGliding) 10.dp else 2.dp,
                                        shape = CircleShape,
                                        ambientColor = Color.Black.copy(alpha = 0.14f)
                                    )
                                    .clip(CircleShape)
                                    .background(pillBg)
                                    .border(1.dp, pillStroke, CircleShape)
                            )
                        }
                    }

                    // Tab items overlay
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(0.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        destinations.forEachIndexed { index, dest ->
                            val isHighlighted = activeHighlightIndex == index
                            val isSelected = selectedIndex == index
                            val contentColor by animateColorAsState(
                                targetValue = if (isHighlighted) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                },
                                animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
                                label = "tab_content_color"
                            )

                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(52.dp)
                                    .clip(CircleShape)
                                    .semantics {
                                        contentDescription = dest.label
                                        selected = isSelected
                                        role = Role.Tab
                                    }
                                    .testTag(dest.testTag),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    Icon(
                                        imageVector = dest.icon,
                                        contentDescription = dest.label,
                                        tint = contentColor,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = dest.label,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = if (isHighlighted) FontWeight.SemiBold else FontWeight.Medium,
                                        color = contentColor,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
