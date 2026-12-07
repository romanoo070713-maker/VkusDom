package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.AlternateEmail
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.ChatProfile
import com.example.data.model.TagLookupResult
import com.example.data.model.UiState
import com.example.data.repository.ChatRepository
import com.example.ui.components.FrostedGlassButton
import com.example.ui.components.LiquidGlassCard
import com.example.ui.components.SereneLandscapeBackdrop
import com.example.ui.components.SubscriberNickColorPalette
import com.example.ui.components.SubscriberNicknameRow
import com.example.ui.components.VectorSmileyBadge
import com.example.ui.components.VectorSmileyCatalog
import com.example.ui.components.isAppDarkTheme
import com.example.ui.components.parseNickColorOrNull
import com.example.ui.i18n.LocalAppStrings
import com.example.ui.theme.AzureSecondary
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.JetBrainsMonoFontFamily

@Composable
fun TagSetupScreen(
    initialDisplayName: String,
    userEmail: String,
    isLoading: Boolean,
    errorMessage: String?,
    onClaimTag: (rawHandle: String, displayName: String) -> Unit,
    onSignOut: () -> Unit
) {
    val strings = LocalAppStrings.current
    val isDark = isAppDarkTheme()

    var displayName by remember(initialDisplayName) {
        mutableStateOf(initialDisplayName.ifBlank { "Шеф" })
    }
    var handleInput by remember(userEmail) {
        val suggested = userEmail.substringBefore("@")
            .lowercase()
            .filter { it in 'a'..'z' || it in '0'..'9' || it == '_' }
            .take(18)
        mutableStateOf(if (suggested.length >= 3) suggested else "")
    }

    val cleanPreview = ChatRepository.normalizeHandle(handleInput)
    val isHandleValid = ChatRepository.isValidHandleFormat(cleanPreview)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding(),
        contentAlignment = Alignment.Center
    ) {
        SereneLandscapeBackdrop()

        LiquidGlassCard(
            modifier = Modifier
                .padding(20.dp)
                .widthIn(max = 460.dp)
                .fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(CircleShape)
                            .background(Brush.linearGradient(listOf(EmeraldPrimary, AzureSecondary))),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AlternateEmail,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Column {
                        Text(
                            text = strings.tagSetupTitle,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (userEmail.isNotBlank()) {
                            Text(
                                text = userEmail,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                Text(
                    text = strings.tagSetupSubtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                OutlinedTextField(
                    value = displayName,
                    onValueChange = { displayName = it.take(60) },
                    label = { Text(strings.displayNameLabel) },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("tag_setup_display_name")
                )

                OutlinedTextField(
                    value = handleInput,
                    onValueChange = { raw ->
                        handleInput = raw
                            .lowercase()
                            .filter { it in 'a'..'z' || it in '0'..'9' || it == '_' }
                            .take(24)
                    },
                    label = { Text(strings.tagInputLabel) },
                    placeholder = { Text(strings.tagInputHint) },
                    prefix = {
                        Text(
                            text = "@",
                            fontFamily = JetBrainsMonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    },
                    supportingText = {
                        Text(
                            text = if (errorMessage != null) errorMessage else strings.tagRulesHint,
                            color = if (errorMessage != null) {
                                MaterialTheme.colorScheme.error
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        )
                    },
                    isError = errorMessage != null || (handleInput.isNotEmpty() && !isHandleValid),
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("tag_setup_handle_input")
                )

                FrostedGlassButton(
                    onClick = { onClaimTag(cleanPreview, displayName) },
                    enabled = !isLoading && isHandleValid && displayName.isNotBlank(),
                    isAccent = true,
                    contentPadding = PaddingValues(vertical = 14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("tag_setup_submit_button")
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            color = Color.White,
                            strokeWidth = 2.dp,
                            modifier = Modifier.size(20.dp)
                        )
                    } else {
                        Text(
                            text = strings.tagClaimButton,
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    TextButton(
                        onClick = onSignOut,
                        modifier = Modifier.testTag("tag_setup_signout_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.Logout,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                            tint = if (isDark) Color(0xFFB8C1D1) else Color(0xFF4B5563)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(strings.signOut)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SubscriberCustomizationDialog(
    profile: ChatProfile?,
    hasSubscription: Boolean,
    isAdmin: Boolean,
    onDismiss: () -> Unit,
    onSave: (displayName: String, nickColorHex: String, badgeKey: String) -> Unit
) {
    val strings = LocalAppStrings.current
    var displayName by remember(profile?.displayName) {
        mutableStateOf(profile?.displayName?.ifBlank { "Шеф" } ?: "Шеф")
    }
    var selectedColorHex by remember(profile?.nickColorHex) {
        mutableStateOf(profile?.nickColorHex.orEmpty())
    }
    var selectedBadgeKey by remember(profile?.badgeKey) {
        mutableStateOf(profile?.badgeKey.orEmpty())
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(strings.subCustomizeTitle) },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Live preview pill
                LiquidGlassCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = if (hasSubscription) Icons.Rounded.VerifiedUser else Icons.Rounded.Lock,
                                contentDescription = null,
                                tint = if (hasSubscription) EmeraldPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = if (hasSubscription) strings.subStatusActive else strings.subStatusInactive,
                                style = MaterialTheme.typography.labelMedium,
                                color = if (hasSubscription) EmeraldPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        SubscriberNicknameRow(
                            displayName = displayName,
                            handle = profile?.handle.orEmpty(),
                            colorHex = if (hasSubscription) selectedColorHex else "",
                            badgeKey = if (hasSubscription) selectedBadgeKey else "",
                            badgeSize = 20.dp
                        )
                    }
                }

                OutlinedTextField(
                    value = displayName,
                    onValueChange = { displayName = it.take(60) },
                    label = { Text(strings.displayNameLabel) },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("sub_display_name_input")
                )

                Text(
                    text = strings.subColorLabel,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    SubscriberNickColorPalette.forEach { colorOption ->
                        val isSelected = selectedColorHex == colorOption.hex
                        val parsed = parseNickColorOrNull(colorOption.hex)
                        val swatchColor = parsed ?: MaterialTheme.colorScheme.primary
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(
                                    if (parsed == null) swatchColor.copy(alpha = 0.2f) else swatchColor
                                )
                                .border(
                                    width = if (isSelected) 2.5.dp else 1.dp,
                                    color = if (isSelected) MaterialTheme.colorScheme.onSurface else Color.White.copy(alpha = 0.4f),
                                    shape = CircleShape
                                )
                                .clickable(enabled = hasSubscription || isAdmin) {
                                    selectedColorHex = colorOption.hex
                                }
                                .testTag("nick_color_${colorOption.hex.ifBlank { "default" }}"),
                            contentAlignment = Alignment.Center
                        ) {
                            if (isSelected) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = colorOption.labelRu,
                                    tint = if (parsed == null) MaterialTheme.colorScheme.primary else Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }

                Text(
                    text = strings.subSmileyLabel,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Option to clear smiley
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(
                                if (selectedBadgeKey.isEmpty()) MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)
                                else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                            )
                            .border(
                                1.dp,
                                if (selectedBadgeKey.isEmpty()) MaterialTheme.colorScheme.primary else Color.Transparent,
                                RoundedCornerShape(12.dp)
                            )
                            .clickable(enabled = hasSubscription || isAdmin) {
                                selectedBadgeKey = ""
                            }
                            .padding(horizontal = 10.dp, vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "—",
                            style = MaterialTheme.typography.labelMedium
                        )
                    }

                    VectorSmileyCatalog.forEach { option ->
                        val isSelected = selectedBadgeKey == option.key
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)
                                    else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                                )
                                .border(
                                    1.dp,
                                    if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent,
                                    RoundedCornerShape(12.dp)
                                )
                                .clickable(enabled = hasSubscription || isAdmin) {
                                    selectedBadgeKey = option.key
                                }
                                .padding(horizontal = 10.dp, vertical = 7.dp)
                                .testTag("vector_smiley_${option.key}"),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            VectorSmileyBadge(badgeKey = option.key, size = 20.dp)
                            Text(
                                text = if (strings.isEnglishUi) option.labelEn else option.labelRu,
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                    }
                }

                if (!hasSubscription && !isAdmin) {
                    Text(
                        text = strings.subGateDesc,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onSave(
                        displayName,
                        if (hasSubscription || isAdmin) selectedColorHex else "",
                        if (hasSubscription || isAdmin) selectedBadgeKey else ""
                    )
                },
                modifier = Modifier.testTag("save_sub_perks_button")
            ) {
                Text(strings.saveLabel)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(strings.close)
            }
        }
    )
}

@Composable
fun AdminGrantSubscriptionDialog(
    lookupState: UiState<TagLookupResult>?,
    isUpdating: Boolean,
    onDismiss: () -> Unit,
    onLookup: (String) -> Unit,
    onSetSubscription: (handle: String, grant: Boolean) -> Unit
) {
    val strings = LocalAppStrings.current
    var handleQuery by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.AdminPanelSettings,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Text(strings.adminDialogTitle)
            }
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = handleQuery,
                    onValueChange = { handleQuery = it.trim().lowercase() },
                    placeholder = { Text(strings.adminSearchHint) },
                    prefix = {
                        Text(
                            text = "@",
                            fontFamily = JetBrainsMonoFontFamily,
                            color = MaterialTheme.colorScheme.primary
                        )
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("admin_tag_search_input")
                )

                FrostedGlassButton(
                    onClick = { onLookup(handleQuery) },
                    enabled = handleQuery.isNotBlank(),
                    isAccent = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("admin_lookup_tag_button")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(Icons.Rounded.Search, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                        Text(strings.adminFindUser, color = Color.White)
                    }
                }

                when (lookupState) {
                    is UiState.Loading -> {
                        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator(modifier = Modifier.size(28.dp))
                        }
                    }
                    is UiState.Error -> {
                        Text(
                            text = lookupState.message,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                    is UiState.Success -> {
                        val user = lookupState.data
                        val isSub = user.subscribed == true
                        LiquidGlassCard(modifier = Modifier.fillMaxWidth()) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = user.displayName,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text = "@${user.handle}",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    color = MaterialTheme.colorScheme.primary,
                                    style = MaterialTheme.typography.labelLarge
                                )
                                Text(
                                    text = if (isSub) strings.subStatusActive else strings.subStatusInactive,
                                    color = if (isSub) EmeraldPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                                    style = MaterialTheme.typography.labelMedium
                                )
                                HorizontalDivider(modifier = Modifier.padding(vertical = 2.dp))
                                FrostedGlassButton(
                                    onClick = { onSetSubscription(user.handle, !isSub) },
                                    enabled = !isUpdating,
                                    isAccent = !isSub,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("admin_toggle_subscription_button")
                                ) {
                                    if (isUpdating) {
                                        CircularProgressIndicator(
                                            strokeWidth = 2.dp,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    } else {
                                        Text(
                                            text = if (isSub) strings.adminRevokeSub else strings.adminGrantSub,
                                            color = if (!isSub) Color.White else MaterialTheme.colorScheme.error,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                }
                            }
                        }
                    }
                    null -> Unit
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(strings.close)
            }
        }
    )
}
