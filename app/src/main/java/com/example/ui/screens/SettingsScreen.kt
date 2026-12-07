package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.BlurOn
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material.icons.rounded.Storage
import androidx.compose.material.icons.rounded.Vibration
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.settings.AppLanguage
import com.example.data.settings.AppSettings
import com.example.data.settings.AppThemeMode
import com.example.data.settings.BlurIntensity
import com.example.ui.components.FrostedGlassButton
import com.example.ui.components.LiquidGlassCard
import com.example.ui.i18n.LocalAppStrings

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SettingsScreen(
    settings: AppSettings,
    totalRecipeCount: Int,
    isOnline: Boolean,
    userDisplayName: String,
    userEmail: String,
    onBack: () -> Unit,
    onThemeChange: (AppThemeMode) -> Unit,
    onLanguageChange: (AppLanguage) -> Unit,
    onBlurChange: (BlurIntensity) -> Unit,
    onHapticsChange: (Boolean) -> Unit,
    onKeepScreenOnChange: (Boolean) -> Unit,
    onTimerSoundChange: (Boolean) -> Unit,
    onResetDefaults: () -> Unit
) {
    val strings = LocalAppStrings.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Minimalist Glisse Header with Back Pill
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            FrostedGlassButton(
                onClick = onBack,
                shape = CircleShape,
                contentPadding = PaddingValues(0.dp),
                modifier = Modifier
                    .size(48.dp)
                    .testTag("settings_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = strings.back,
                    tint = MaterialTheme.colorScheme.onSurface
                )
            }

            Text(
                text = strings.settingsTitle,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.weight(1f)
            )
        }

        // Section 1: Appearance & Motion
        SectionTitle(text = strings.settingsAppearanceSection)
        LiquidGlassCard(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Theme Mode with visual swatches
                SettingHeaderRow(
                    icon = Icons.Rounded.Palette,
                    title = strings.settingsThemeLabel
                )
                ThemeSwatchGrid(
                    selected = settings.themeMode,
                    themeOptions = listOf(
                        Triple(AppThemeMode.SYSTEM, strings.settingsThemeSystem, Color(0xFF0A84FF) to Color(0xFF14171D)),
                        Triple(AppThemeMode.LIGHT, strings.settingsThemeLight, Color(0xFFF5F6F8) to Color(0xFF0A84FF)),
                        Triple(AppThemeMode.DARK, strings.settingsThemeDark, Color(0xFF14171D) to Color(0xFF5AC8FA)),
                        Triple(AppThemeMode.MATCHA, strings.settingsThemeMatcha, Color(0xFF237A57) to Color(0xFFE6EEE5)),
                        Triple(AppThemeMode.OCEAN, strings.settingsThemeOcean, Color(0xFF0277BD) to Color(0xFF38BDF8)),
                        Triple(AppThemeMode.SUNSET, strings.settingsThemeSunset, Color(0xFFD95338) to Color(0xFFD9821E)),
                        Triple(AppThemeMode.MIDNIGHT, strings.settingsThemeMidnight, Color(0xFF818CF8) to Color(0xFF121526))
                    ),
                    onSelect = onThemeChange
                )

                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                // Language
                SettingHeaderRow(
                    icon = Icons.Rounded.Language,
                    title = strings.settingsLanguageLabel
                )
                SegmentedPillRow(
                    options = listOf(
                        AppLanguage.SYSTEM to strings.settingsLangSystem,
                        AppLanguage.RU to strings.settingsLangRu,
                        AppLanguage.EN to strings.settingsLangEn
                    ),
                    selected = settings.language,
                    tagPrefix = "setting_lang",
                    keyOf = { it.key },
                    onSelect = onLanguageChange
                )

                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                // Blur & Glass Transitions
                SettingHeaderRow(
                    icon = Icons.Rounded.BlurOn,
                    title = strings.settingsBlurLabel
                )
                SegmentedPillRow(
                    options = listOf(
                        BlurIntensity.OFF to strings.settingsBlurOff,
                        BlurIntensity.SUBTLE to strings.settingsBlurSubtle,
                        BlurIntensity.RICH to strings.settingsBlurRich
                    ),
                    selected = settings.blurIntensity,
                    tagPrefix = "setting_blur",
                    keyOf = { it.key },
                    onSelect = onBlurChange
                )

                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                SettingToggleRow(
                    icon = Icons.Rounded.Vibration,
                    title = strings.settingsHapticsTitle,
                    subtitle = strings.settingsHapticsDesc,
                    checked = settings.hapticsEnabled,
                    testTag = "setting_haptics_switch",
                    onCheckedChange = onHapticsChange
                )
            }
        }

        // Section 2: Cooking & Timer
        SectionTitle(text = strings.settingsCookingSection)
        LiquidGlassCard(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SettingToggleRow(
                    icon = Icons.Rounded.PhoneAndroid,
                    title = strings.settingsKeepScreenTitle,
                    subtitle = strings.settingsKeepScreenDesc,
                    checked = settings.keepScreenOnWhileCooking,
                    testTag = "setting_keep_screen_switch",
                    onCheckedChange = onKeepScreenOnChange
                )

                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                SettingToggleRow(
                    icon = Icons.Rounded.NotificationsActive,
                    title = strings.settingsTimerSoundTitle,
                    subtitle = strings.settingsTimerSoundDesc,
                    checked = settings.timerSoundEnabled,
                    testTag = "setting_timer_sound_switch",
                    onCheckedChange = onTimerSoundChange
                )
            }
        }

        // Section 3: Storage & Profile
        SectionTitle(text = strings.settingsDataSection)
        LiquidGlassCard(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.DarkMode,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = userDisplayName,
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = if (userEmail.isNotBlank()) {
                                "$userEmail • ${if (isOnline) strings.syncOnline else strings.syncOffline}"
                            } else {
                                if (isOnline) strings.syncOnline else strings.syncOffline
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Storage,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = strings.settingsCachedRecipes,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                    Text(
                        text = totalRecipeCount.toString(),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = strings.settingsVersionLabel,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "2.0",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Spacer(modifier = Modifier.height(2.dp))

                FrostedGlassButton(
                    onClick = onResetDefaults,
                    shape = RoundedCornerShape(14.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("setting_reset_button")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.RestartAlt,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = strings.settingsResetDefaults,
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(horizontal = 4.dp)
    )
}

@Composable
private fun SettingHeaderRow(
    icon: ImageVector,
    title: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(20.dp)
        )
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ThemeSwatchGrid(
    selected: AppThemeMode,
    themeOptions: List<Triple<AppThemeMode, String, Pair<Color, Color>>>,
    onSelect: (AppThemeMode) -> Unit
) {
    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        themeOptions.forEach { (mode, label, colors) ->
            val isSelected = mode == selected
            FrostedGlassButton(
                onClick = { onSelect(mode) },
                isAccent = isSelected,
                shape = CircleShape,
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                modifier = Modifier.testTag("setting_theme_${mode.key}")
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(14.dp)
                            .clip(CircleShape)
                            .background(colors.first)
                            .border(
                                width = 1.5.dp,
                                color = if (isSelected) Color.White else colors.second,
                                shape = CircleShape
                            )
                    )
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                        color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun <T> SegmentedPillRow(
    options: List<Pair<T, String>>,
    selected: T,
    tagPrefix: String,
    keyOf: (T) -> String,
    onSelect: (T) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        options.forEach { (value, label) ->
            val isSelected = value == selected
            FrostedGlassButton(
                onClick = { onSelect(value) },
                isAccent = isSelected,
                shape = CircleShape,
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 9.dp),
                modifier = Modifier
                    .weight(1f)
                    .testTag("${tagPrefix}_${keyOf(value)}")
            ) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                    color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun SettingToggleRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    testTag: String,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(20.dp)
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = Modifier.testTag(testTag)
        )
    }
}
