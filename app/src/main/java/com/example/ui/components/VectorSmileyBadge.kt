package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import com.example.ui.theme.JetBrainsMonoFontFamily
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

data class NickColorOption(
    val hex: String,
    val labelRu: String,
    val labelEn: String
)

val SubscriberNickColorPalette = listOf(
    NickColorOption("", "Стандартный", "Default"),
    NickColorOption("#EF4444", "Рубин", "Ruby"),
    NickColorOption("#F97316", "Мандарин", "Tangerine"),
    NickColorOption("#10B981", "Изумруд", "Emerald"),
    NickColorOption("#0EA5E9", "Лазурь", "Sky"),
    NickColorOption("#6366F1", "Индиго", "Indigo"),
    NickColorOption("#EC4899", "Малина", "Berry"),
    NickColorOption("#8B5CF6", "Аметист", "Violet"),
    NickColorOption("#D97706", "Золото", "Gold")
)

data class VectorSmileyOption(
    val key: String,
    val labelRu: String,
    val labelEn: String
)

val VectorSmileyCatalog = listOf(
    VectorSmileyOption("happy", "Радостный", "Happy"),
    VectorSmileyOption("wink", "Подмигивает", "Wink"),
    VectorSmileyOption("cool", "Крутой", "Cool"),
    VectorSmileyOption("star_eyes", "Звёздный", "Star Eyes"),
    VectorSmileyOption("cheeky", "Озорной", "Playful"),
    VectorSmileyOption("chef_smile", "Шеф", "Chef"),
    VectorSmileyOption("blush", "Нежный", "Blush"),
    VectorSmileyOption("sparkle", "Сияющий", "Sparkle")
)

fun parseNickColorOrNull(hex: String): Color? {
    val clean = hex.trim()
    if (!clean.startsWith("#") || (clean.length != 7 && clean.length != 9)) return null
    return try {
        Color(android.graphics.Color.parseColor(clean))
    } catch (_: Exception) {
        null
    }
}

/**
 * Custom Canvas-drawn vector smiley badge (explicitly NOT a Unicode emoji).
 */
@Composable
fun VectorSmileyBadge(
    badgeKey: String,
    size: Dp = 18.dp,
    modifier: Modifier = Modifier
) {
    if (badgeKey.isBlank()) return
    val option = remember(badgeKey) {
        VectorSmileyCatalog.firstOrNull { it.key == badgeKey } ?: VectorSmileyCatalog.first()
    }

    Canvas(
        modifier = modifier
            .size(size)
            .semantics { contentDescription = option.labelRu }
    ) {
        val w = this.size.width
        val h = this.size.height
        val radius = minOf(w, h) / 2f
        val cx = w / 2f
        val cy = h / 2f

        val (topColor, bottomColor, strokeColor) = when (option.key) {
            "wink" -> Triple(Color(0xFFFFD56B), Color(0xFFF59E0B), Color(0xFFB45309))
            "cool" -> Triple(Color(0xFF7DD3FC), Color(0xFF0284C7), Color(0xFF075985))
            "star_eyes" -> Triple(Color(0xFFE9D5FF), Color(0xFFA855F7), Color(0xFF6B21A8))
            "cheeky" -> Triple(Color(0xFFA7F3D0), Color(0xFF10B981), Color(0xFF047857))
            "chef_smile" -> Triple(Color(0xFFFFFBEB), Color(0xFFFDE68A), Color(0xFFD97706))
            "blush" -> Triple(Color(0xFFFBCFE8), Color(0xFFF472B6), Color(0xFFBE185D))
            "sparkle" -> Triple(Color(0xFFBAE6FD), Color(0xFF6366F1), Color(0xFF3730A3))
            else -> Triple(Color(0xFFFDE047), Color(0xFFF59E0B), Color(0xFFB45309))
        }

        val faceRadius = if (option.key == "chef_smile") radius * 0.80f else radius * 0.92f
        val faceCenterY = if (option.key == "chef_smile") cy + radius * 0.14f else cy

        // Chef toque on top for "chef_smile"
        if (option.key == "chef_smile") {
            drawCircle(
                color = Color.White,
                radius = radius * 0.28f,
                center = Offset(cx - radius * 0.24f, radius * 0.30f)
            )
            drawCircle(
                color = Color.White,
                radius = radius * 0.32f,
                center = Offset(cx, radius * 0.24f)
            )
            drawCircle(
                color = Color.White,
                radius = radius * 0.28f,
                center = Offset(cx + radius * 0.24f, radius * 0.30f)
            )
            drawCircle(
                color = Color(0xFFD97706),
                radius = radius * 0.32f,
                center = Offset(cx, radius * 0.24f),
                style = Stroke(width = w * 0.05f)
            )
        }

        // Base vector face circle
        drawCircle(
            brush = Brush.verticalGradient(listOf(topColor, bottomColor)),
            radius = faceRadius,
            center = Offset(cx, faceCenterY)
        )
        drawCircle(
            color = strokeColor.copy(alpha = 0.72f),
            radius = faceRadius,
            center = Offset(cx, faceCenterY),
            style = Stroke(width = w * 0.06f)
        )
        // Subtle specular reflection arc on upper-left
        drawCircle(
            color = Color.White.copy(alpha = 0.42f),
            radius = faceRadius * 0.22f,
            center = Offset(cx - faceRadius * 0.42f, faceCenterY - faceRadius * 0.44f)
        )

        val ink = Color(0xFF1E293B)
        val eyeY = faceCenterY - faceRadius * 0.20f
        val eyeOffsetX = faceRadius * 0.34f
        val strokeW = (w * 0.085f).coerceAtLeast(1.4f)

        when (option.key) {
            "wink" -> {
                // Left closed winking arc
                drawArc(
                    color = ink,
                    startAngle = 200f,
                    sweepAngle = 140f,
                    useCenter = false,
                    topLeft = Offset(cx - eyeOffsetX - faceRadius * 0.16f, eyeY - faceRadius * 0.08f),
                    size = Size(faceRadius * 0.32f, faceRadius * 0.22f),
                    style = Stroke(width = strokeW, cap = StrokeCap.Round)
                )
                // Right open dot eye
                drawCircle(color = ink, radius = faceRadius * 0.12f, center = Offset(cx + eyeOffsetX, eyeY))
                // Playful smile
                drawArc(
                    color = ink,
                    startAngle = 15f,
                    sweepAngle = 150f,
                    useCenter = false,
                    topLeft = Offset(cx - faceRadius * 0.40f, faceCenterY - faceRadius * 0.04f),
                    size = Size(faceRadius * 0.80f, faceRadius * 0.56f),
                    style = Stroke(width = strokeW, cap = StrokeCap.Round)
                )
            }

            "cool" -> {
                // Vector sunglasses frames + bridge
                val glassW = faceRadius * 0.56f
                val glassH = faceRadius * 0.38f
                drawRoundRect(
                    color = Color(0xFF0F172A),
                    topLeft = Offset(cx - faceRadius * 0.66f, eyeY - glassH / 2f),
                    size = Size(glassW, glassH),
                    cornerRadius = CornerRadius(faceRadius * 0.14f, faceRadius * 0.14f)
                )
                drawRoundRect(
                    color = Color(0xFF0F172A),
                    topLeft = Offset(cx + faceRadius * 0.10f, eyeY - glassH / 2f),
                    size = Size(glassW, glassH),
                    cornerRadius = CornerRadius(faceRadius * 0.14f, faceRadius * 0.14f)
                )
                drawLine(
                    color = Color(0xFF0F172A),
                    start = Offset(cx - faceRadius * 0.12f, eyeY - glassH * 0.15f),
                    end = Offset(cx + faceRadius * 0.12f, eyeY - glassH * 0.15f),
                    strokeWidth = strokeW
                )
                // Smirk
                drawArc(
                    color = ink,
                    startAngle = 25f,
                    sweepAngle = 125f,
                    useCenter = false,
                    topLeft = Offset(cx - faceRadius * 0.32f, faceCenterY + faceRadius * 0.02f),
                    size = Size(faceRadius * 0.72f, faceRadius * 0.44f),
                    style = Stroke(width = strokeW, cap = StrokeCap.Round)
                )
            }

            "star_eyes" -> {
                drawVectorFourPointStar(
                    center = Offset(cx - eyeOffsetX, eyeY),
                    outerRadius = faceRadius * 0.22f,
                    color = Color(0xFFFDE047)
                )
                drawVectorFourPointStar(
                    center = Offset(cx + eyeOffsetX, eyeY),
                    outerRadius = faceRadius * 0.22f,
                    color = Color(0xFFFDE047)
                )
                drawArc(
                    color = ink,
                    startAngle = 10f,
                    sweepAngle = 160f,
                    useCenter = false,
                    topLeft = Offset(cx - faceRadius * 0.40f, faceCenterY - faceRadius * 0.02f),
                    size = Size(faceRadius * 0.80f, faceRadius * 0.56f),
                    style = Stroke(width = strokeW, cap = StrokeCap.Round)
                )
            }

            "cheeky" -> {
                // Happy upturned arches
                drawArc(
                    color = ink,
                    startAngle = 195f,
                    sweepAngle = 150f,
                    useCenter = false,
                    topLeft = Offset(cx - eyeOffsetX - faceRadius * 0.15f, eyeY - faceRadius * 0.08f),
                    size = Size(faceRadius * 0.30f, faceRadius * 0.22f),
                    style = Stroke(width = strokeW, cap = StrokeCap.Round)
                )
                drawArc(
                    color = ink,
                    startAngle = 195f,
                    sweepAngle = 150f,
                    useCenter = false,
                    topLeft = Offset(cx + eyeOffsetX - faceRadius * 0.15f, eyeY - faceRadius * 0.08f),
                    size = Size(faceRadius * 0.30f, faceRadius * 0.22f),
                    style = Stroke(width = strokeW, cap = StrokeCap.Round)
                )
                // Rosy vector cheeks
                drawCircle(
                    color = Color(0xFFF43F5E).copy(alpha = 0.45f),
                    radius = faceRadius * 0.16f,
                    center = Offset(cx - faceRadius * 0.52f, faceCenterY + faceRadius * 0.12f)
                )
                drawCircle(
                    color = Color(0xFFF43F5E).copy(alpha = 0.45f),
                    radius = faceRadius * 0.16f,
                    center = Offset(cx + faceRadius * 0.52f, faceCenterY + faceRadius * 0.12f)
                )
                drawArc(
                    color = ink,
                    startAngle = 20f,
                    sweepAngle = 140f,
                    useCenter = false,
                    topLeft = Offset(cx - faceRadius * 0.36f, faceCenterY),
                    size = Size(faceRadius * 0.72f, faceRadius * 0.48f),
                    style = Stroke(width = strokeW, cap = StrokeCap.Round)
                )
            }

            "blush" -> {
                drawCircle(color = ink, radius = faceRadius * 0.11f, center = Offset(cx - eyeOffsetX, eyeY))
                drawCircle(color = ink, radius = faceRadius * 0.11f, center = Offset(cx + eyeOffsetX, eyeY))
                drawCircle(
                    color = Color(0xFFE11D48).copy(alpha = 0.45f),
                    radius = faceRadius * 0.17f,
                    center = Offset(cx - faceRadius * 0.50f, faceCenterY + faceRadius * 0.14f)
                )
                drawCircle(
                    color = Color(0xFFE11D48).copy(alpha = 0.45f),
                    radius = faceRadius * 0.17f,
                    center = Offset(cx + faceRadius * 0.50f, faceCenterY + faceRadius * 0.14f)
                )
                drawArc(
                    color = ink,
                    startAngle = 25f,
                    sweepAngle = 130f,
                    useCenter = false,
                    topLeft = Offset(cx - faceRadius * 0.30f, faceCenterY + faceRadius * 0.04f),
                    size = Size(faceRadius * 0.60f, faceRadius * 0.42f),
                    style = Stroke(width = strokeW, cap = StrokeCap.Round)
                )
            }

            "sparkle" -> {
                drawVectorFourPointStar(
                    center = Offset(cx - eyeOffsetX, eyeY),
                    outerRadius = faceRadius * 0.21f,
                    color = Color.White
                )
                drawVectorFourPointStar(
                    center = Offset(cx + eyeOffsetX, eyeY),
                    outerRadius = faceRadius * 0.21f,
                    color = Color.White
                )
                drawArc(
                    color = Color.White,
                    startAngle = 15f,
                    sweepAngle = 150f,
                    useCenter = false,
                    topLeft = Offset(cx - faceRadius * 0.38f, faceCenterY - faceRadius * 0.02f),
                    size = Size(faceRadius * 0.76f, faceRadius * 0.52f),
                    style = Stroke(width = strokeW, cap = StrokeCap.Round)
                )
            }

            else -> {
                drawCircle(color = ink, radius = faceRadius * 0.115f, center = Offset(cx - eyeOffsetX, eyeY))
                drawCircle(color = ink, radius = faceRadius * 0.115f, center = Offset(cx + eyeOffsetX, eyeY))
                drawArc(
                    color = ink,
                    startAngle = 18f,
                    sweepAngle = 144f,
                    useCenter = false,
                    topLeft = Offset(cx - faceRadius * 0.38f, faceCenterY - faceRadius * 0.02f),
                    size = Size(faceRadius * 0.76f, faceRadius * 0.52f),
                    style = Stroke(width = strokeW, cap = StrokeCap.Round)
                )
            }
        }
    }
}

private fun DrawScope.drawVectorFourPointStar(
    center: Offset,
    outerRadius: Float,
    color: Color
) {
    val innerRadius = outerRadius * 0.38f
    val path = Path()
    for (i in 0 until 8) {
        val angle = (i * 45.0 - 90.0) * (PI / 180.0)
        val r = if (i % 2 == 0) outerRadius else innerRadius
        val x = center.x + (r * cos(angle)).toFloat()
        val y = center.y + (r * sin(angle)).toFloat()
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()
    drawPath(
        path = path,
        color = color,
        style = androidx.compose.ui.graphics.drawscope.Fill
    )
    drawPath(
        path = path,
        color = Color(0xFF1E293B).copy(alpha = 0.45f),
        style = Stroke(width = 1f, join = StrokeJoin.Round)
    )
}

@Composable
fun SubscriberNicknameRow(
    displayName: String,
    handle: String = "",
    colorHex: String = "",
    badgeKey: String = "",
    defaultColor: Color = MaterialTheme.colorScheme.onSurface,
    fontSize: TextUnit = TextUnit.Unspecified,
    showHandle: Boolean = true,
    badgeSize: Dp = 17.dp,
    modifier: Modifier = Modifier
) {
    val resolvedColor = remember(colorHex, defaultColor) {
        parseNickColorOrNull(colorHex) ?: defaultColor
    }
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Text(
            text = displayName.ifBlank { "Шеф" },
            color = resolvedColor,
            fontSize = fontSize,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = if (colorHex.isNotBlank()) FontWeight.Bold else FontWeight.SemiBold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        if (badgeKey.isNotBlank()) {
            VectorSmileyBadge(badgeKey = badgeKey, size = badgeSize)
        }
        if (showHandle && handle.isNotBlank()) {
            Spacer(modifier = Modifier.width(1.dp))
            Text(
                text = "@$handle",
                fontFamily = JetBrainsMonoFontFamily,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
