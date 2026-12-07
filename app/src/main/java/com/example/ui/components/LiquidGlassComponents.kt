package com.example.ui.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.R
import com.example.data.settings.AppThemeMode
import com.example.data.settings.BlurIntensity

val LocalBlurIntensity = staticCompositionLocalOf { BlurIntensity.RICH }
val LocalIsDarkTheme = staticCompositionLocalOf<Boolean?> { null }
val LocalThemeMode = staticCompositionLocalOf { AppThemeMode.SYSTEM }

@Composable
fun isAppDarkTheme(): Boolean = LocalIsDarkTheme.current ?: isSystemInDarkTheme()

@Composable
fun SereneLandscapeBackdrop(
    modifier: Modifier = Modifier
) {
    val isDark = isAppDarkTheme()
    val themeMode = LocalThemeMode.current
    val blurScale = LocalBlurIntensity.current.scale

    val bgColors = when (themeMode) {
        AppThemeMode.MATCHA -> listOf(Color(0xFFF3F7F2), Color(0xFFEAF2E9), Color(0xFFE2ECE1))
        AppThemeMode.OCEAN -> listOf(Color(0xFFEEF5FA), Color(0xFFE5F0F8), Color(0xFFDCEAF5))
        AppThemeMode.SUNSET -> listOf(Color(0xFFFDF5F0), Color(0xFFFBEDE5), Color(0xFFF7E4DA))
        AppThemeMode.MIDNIGHT -> listOf(Color(0xFF090B15), Color(0xFF0E1225), Color(0xFF080912))
        else -> if (isDark) {
            listOf(Color(0xFF0E1015), Color(0xFF121620), Color(0xFF0C0E13))
        } else {
            listOf(Color(0xFFF6F7FA), Color(0xFFF1F4F9), Color(0xFFECEFF5))
        }
    }

    val glowColors = when (themeMode) {
        AppThemeMode.MATCHA -> listOf(Color(0x24237A57), Color(0x185D8A5A), Color.Transparent)
        AppThemeMode.OCEAN -> listOf(Color(0x260277BD), Color(0x1C38BDF8), Color.Transparent)
        AppThemeMode.SUNSET -> listOf(Color(0x26D95338), Color(0x1CD9821E), Color.Transparent)
        AppThemeMode.MIDNIGHT -> listOf(Color(0x2E818CF8), Color(0x1CF472B6), Color.Transparent)
        else -> if (isDark) {
            listOf(Color(0x220A84FF), Color(0x140E8F6E), Color.Transparent)
        } else {
            listOf(Color(0x1F0A84FF), Color(0x1634C759), Color.Transparent)
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(colors = bgColors))
        )

        if (blurScale > 0f) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .blur((48f * blurScale).dp)
                    .background(
                        Brush.radialGradient(
                            colors = glowColors,
                            center = Offset(300f, 260f),
                            radius = 900f
                        )
                    )
            )
        }
    }
}

@Composable
fun FrostedBlurBackdrop(
    shape: Shape,
    isDark: Boolean,
    blurRadius: Dp = 16.dp,
    tintAlpha: Float = 0.86f,
    modifier: Modifier = Modifier
) {
    val blurScale = LocalBlurIntensity.current.scale
    val themeMode = LocalThemeMode.current
    val effectiveBlur = blurRadius * blurScale

    val baseBrush = when (themeMode) {
        AppThemeMode.MATCHA -> Brush.verticalGradient(
            listOf(
                Color(0xFFF9FCF8).copy(alpha = tintAlpha),
                Color(0xFFEDF5EC).copy(alpha = (tintAlpha + 0.05f).coerceAtMost(0.96f))
            )
        )
        AppThemeMode.OCEAN -> Brush.verticalGradient(
            listOf(
                Color(0xFFF7FBFF).copy(alpha = tintAlpha),
                Color(0xFFEAF3FA).copy(alpha = (tintAlpha + 0.05f).coerceAtMost(0.96f))
            )
        )
        AppThemeMode.SUNSET -> Brush.verticalGradient(
            listOf(
                Color(0xFFFFFAF7).copy(alpha = tintAlpha),
                Color(0xFFFBF0EA).copy(alpha = (tintAlpha + 0.05f).coerceAtMost(0.96f))
            )
        )
        AppThemeMode.MIDNIGHT -> Brush.verticalGradient(
            listOf(
                Color(0xFF1A1E36).copy(alpha = tintAlpha),
                Color(0xFF121528).copy(alpha = (tintAlpha + 0.06f).coerceAtMost(0.96f))
            )
        )
        else -> if (isDark) {
            Brush.verticalGradient(
                listOf(
                    Color(0xFF232836).copy(alpha = tintAlpha),
                    Color(0xFF191D27).copy(alpha = (tintAlpha + 0.06f).coerceAtMost(0.96f))
                )
            )
        } else {
            Brush.verticalGradient(
                listOf(
                    Color(0xFFFFFFFF).copy(alpha = tintAlpha),
                    Color(0xFFF3F6FB).copy(alpha = (tintAlpha + 0.05f).coerceAtMost(0.96f))
                )
            )
        }
    }

    Box(
        modifier = modifier
            .clip(shape)
            .then(if (effectiveBlur > 0.dp) Modifier.blur(effectiveBlur) else Modifier)
            .background(baseBrush)
    )
}

@Composable
fun LiquidGlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(18.dp),
    cornerRadiusDp: Dp = 18.dp,
    onClick: (() -> Unit)? = null,
    content: @Composable BoxScope.() -> Unit
) {
    val isDark = isAppDarkTheme()
    val borderColor = if (isDark) Color(0x26FFFFFF) else Color(0x14000000)

    Box(
        modifier = modifier
            .shadow(
                elevation = if (isDark) 6.dp else 4.dp,
                shape = shape,
                ambientColor = Color.Black.copy(alpha = 0.08f),
                spotColor = Color.Black.copy(alpha = 0.08f)
            )
            .clip(shape)
            .border(width = 1.dp, color = borderColor, shape = shape)
            .then(
                if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier
            )
    ) {
        FrostedBlurBackdrop(
            shape = shape,
            isDark = isDark,
            blurRadius = 14.dp,
            tintAlpha = if (isDark) 0.80f else 0.90f,
            modifier = Modifier.matchParentSize()
        )
        Box(
            modifier = Modifier
                .drawWithContent {
                    drawContent()
                    drawLine(
                        color = Color.White.copy(alpha = if (isDark) 0.12f else 0.82f),
                        start = Offset(cornerRadiusDp.toPx() * 0.4f, 1f),
                        end = Offset(size.width - cornerRadiusDp.toPx() * 0.4f, 1f),
                        strokeWidth = 1.5f
                    )
                },
            content = content
        )
    }
}

@Composable
fun FrostedGlassButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isAccent: Boolean = false,
    shape: Shape = RoundedCornerShape(999.dp),
    contentPadding: PaddingValues = PaddingValues(horizontal = 14.dp, vertical = 9.dp),
    content: @Composable BoxScope.() -> Unit
) {
    val isDark = isAppDarkTheme()
    val blurScale = LocalBlurIntensity.current.scale
    val bgColor = when {
        !enabled -> Color.Gray.copy(alpha = 0.25f)
        isAccent -> MaterialTheme.colorScheme.primary
        isDark -> Color(0xCC222733)
        else -> Color(0xE8FFFFFF)
    }

    val borderColor = when {
        isAccent -> Color.White.copy(alpha = 0.28f)
        isDark -> Color(0x2EFFFFFF)
        else -> Color(0x18000000)
    }

    Box(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .shadow(
                elevation = if (isAccent) 4.dp else 2.dp,
                shape = shape,
                ambientColor = Color.Black.copy(alpha = 0.08f),
                spotColor = Color.Black.copy(alpha = 0.10f)
            )
            .clip(shape)
            .border(BorderStroke(1.dp, borderColor), shape)
            .clickable(enabled = enabled, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .then(if (!isAccent && blurScale > 0f) Modifier.blur((10f * blurScale).dp) else Modifier)
                .background(bgColor)
        )
        Box(
            modifier = Modifier.padding(contentPadding),
            contentAlignment = Alignment.Center,
            content = content
        )
    }
}

/**
 * Smooth blur + fade + subtle scale entrance wrapper for dialogs and overlays.
 */
@Composable
fun BlurRevealContainer(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val blurScale = LocalBlurIntensity.current.scale
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    val blurRadius by animateDpAsState(
        targetValue = if (visible) 0.dp else (14f * blurScale).dp,
        animationSpec = tween(durationMillis = 240),
        label = "dialog_blur_reveal"
    )
    val scale by animateFloatAsState(
        targetValue = if (visible) 1f else 0.96f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "dialog_scale_reveal"
    )
    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(durationMillis = 200),
        label = "dialog_alpha_reveal"
    )

    Box(
        modifier = modifier
            .graphicsLayer {
                this.alpha = alpha
                scaleX = scale
                scaleY = scale
            }
            .then(if (blurRadius > 0.2.dp) Modifier.blur(blurRadius) else Modifier)
    ) {
        content()
    }
}

fun recipeDrawableForKey(imageKey: String): Int = when (imageKey) {
    "soup" -> R.drawable.img_dish_soup
    "bowl" -> R.drawable.img_dish_bowl
    "landscape" -> R.drawable.img_serene_landscape
    else -> R.drawable.img_hero_culinary
}

@Composable
fun RecipePhotoImage(
    imageUrl: String,
    fallbackImageKey: String,
    contentDescription: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop
) {
    val context = LocalContext.current
    val fallbackPainter = painterResource(id = recipeDrawableForKey(fallbackImageKey))
    val request = remember(imageUrl, context) {
        ImageRequest.Builder(context)
            .data(imageUrl.takeIf { it.isNotBlank() })
            .crossfade(true)
            .build()
    }
    AsyncImage(
        model = request,
        contentDescription = contentDescription,
        placeholder = fallbackPainter,
        error = fallbackPainter,
        fallback = fallbackPainter,
        contentScale = contentScale,
        modifier = modifier
    )
}
