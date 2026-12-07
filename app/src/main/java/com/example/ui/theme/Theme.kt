package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.data.settings.AppThemeMode

private val LightColorScheme = lightColorScheme(
    primary = AzureSecondary,
    onPrimary = Color.White,
    primaryContainer = AzureContainer,
    onPrimaryContainer = OnAzureContainer,
    secondary = EmeraldPrimary,
    onSecondary = Color.White,
    secondaryContainer = EmeraldContainer,
    onSecondaryContainer = OnEmeraldContainer,
    tertiary = SeafoamTertiary,
    onTertiary = Color.White,
    tertiaryContainer = SeafoamContainer,
    onTertiaryContainer = OnSeafoamContainer,
    background = MistBackground,
    onBackground = DeepOceanInk,
    surface = Color(0xFFFFFFFF),
    onSurface = DeepOceanInk,
    surfaceVariant = Color(0xFFECEFF4),
    onSurfaceVariant = MutedOceanInk,
    outline = Color(0xFFD1D5DB),
    outlineVariant = Color(0xFFE5E7EB),
    error = ErrorCoral,
    onError = Color.White,
    errorContainer = ErrorContainerLight,
    onErrorContainer = Color(0xFF7F1D1D)
)

private val DarkColorScheme = darkColorScheme(
    primary = AzureBright,
    onPrimary = Color(0xFF00264D),
    primaryContainer = Color(0xFF0A3A66),
    onPrimaryContainer = Color(0xFFD6ECFF),
    secondary = EmeraldBright,
    onSecondary = Color(0xFF022C16),
    secondaryContainer = Color(0xFF0A3E24),
    onSecondaryContainer = Color(0xFFD1FAE5),
    tertiary = Color(0xFF64D2FF),
    onTertiary = Color(0xFF002A3A),
    tertiaryContainer = Color(0xFF0D3B4D),
    onTertiaryContainer = Color(0xFFD8F3FF),
    background = DarkOceanBg,
    onBackground = LightMintInk,
    surface = DarkOceanSurface,
    onSurface = LightMintInk,
    surfaceVariant = Color(0xFF232732),
    onSurfaceVariant = LightMutedAqua,
    outline = Color(0xFF374151),
    outlineVariant = Color(0xFF272B36),
    error = Color(0xFFFF453A),
    onError = Color(0xFF450A0A)
)

private val MatchaColorScheme = lightColorScheme(
    primary = Color(0xFF237A57),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFDDF3E7),
    onPrimaryContainer = Color(0xFF0B3A26),
    secondary = Color(0xFF5D8A5A),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE8F2E4),
    onSecondaryContainer = Color(0xFF1F381E),
    tertiary = Color(0xFFC07D3E),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFFAECDD),
    onTertiaryContainer = Color(0xFF48290A),
    background = Color(0xFFF3F7F2),
    onBackground = Color(0xFF142118),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF142118),
    surfaceVariant = Color(0xFFE6EEE5),
    onSurfaceVariant = Color(0xFF56685B),
    outline = Color(0xFFC5D6C7),
    outlineVariant = Color(0xFFDAE6DB),
    error = ErrorCoral,
    onError = Color.White
)

private val OceanColorScheme = lightColorScheme(
    primary = Color(0xFF0277BD),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFDDF1FC),
    onPrimaryContainer = Color(0xFF023454),
    secondary = Color(0xFF00897B),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFD9F4F0),
    onSecondaryContainer = Color(0xFF023832),
    tertiary = Color(0xFF38BDF8),
    onTertiary = Color(0xFF022B42),
    background = Color(0xFFEEF5FA),
    onBackground = Color(0xFF0F1E2B),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF0F1E2B),
    surfaceVariant = Color(0xFFE1ECF4),
    onSurfaceVariant = Color(0xFF50677A),
    outline = Color(0xFFC2D6E6),
    outlineVariant = Color(0xFFD8E7F2),
    error = ErrorCoral,
    onError = Color.White
)

private val SunsetColorScheme = lightColorScheme(
    primary = Color(0xFFD95338),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFEE8E2),
    onPrimaryContainer = Color(0xFF5C1B0D),
    secondary = Color(0xFFD9821E),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFEF0DB),
    onSecondaryContainer = Color(0xFF593204),
    tertiary = Color(0xFF9B4F6C),
    onTertiary = Color.White,
    background = Color(0xFFFDF5F0),
    onBackground = Color(0xFF281713),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF281713),
    surfaceVariant = Color(0xFFF5E7E0),
    onSurfaceVariant = Color(0xFF7A5D54),
    outline = Color(0xFFE6CFC5),
    outlineVariant = Color(0xFFF0DFD7),
    error = Color(0xFFDC2626),
    onError = Color.White
)

private val MidnightColorScheme = darkColorScheme(
    primary = Color(0xFF818CF8),
    onPrimary = Color(0xFF141747),
    primaryContainer = Color(0xFF272B66),
    onPrimaryContainer = Color(0xFFE0E7FF),
    secondary = Color(0xFF38BDF8),
    onSecondary = Color(0xFF042B42),
    secondaryContainer = Color(0xFF0B3F61),
    onSecondaryContainer = Color(0xFFD8F3FF),
    tertiary = Color(0xFFF472B6),
    onTertiary = Color(0xFF4B0C2B),
    background = Color(0xFF090B15),
    onBackground = Color(0xFFEEF0FA),
    surface = Color(0xFF121526),
    onSurface = Color(0xFFEEF0FA),
    surfaceVariant = Color(0xFF1B1F36),
    onSurfaceVariant = Color(0xFF9BA3C7),
    outline = Color(0xFF31375C),
    outlineVariant = Color(0xFF222642),
    error = Color(0xFFFF453A),
    onError = Color(0xFF450A0A)
)

val AppShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp)
)

@Composable
fun VkusDomaTheme(
    themeMode: AppThemeMode = AppThemeMode.SYSTEM,
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when (themeMode) {
        AppThemeMode.SYSTEM -> if (darkTheme) DarkColorScheme else LightColorScheme
        AppThemeMode.LIGHT -> LightColorScheme
        AppThemeMode.DARK -> DarkColorScheme
        AppThemeMode.MATCHA -> MatchaColorScheme
        AppThemeMode.OCEAN -> OceanColorScheme
        AppThemeMode.SUNSET -> SunsetColorScheme
        AppThemeMode.MIDNIGHT -> MidnightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
