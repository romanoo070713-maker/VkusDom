package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.FrostedGlassButton
import com.example.ui.components.LiquidGlassCard
import com.example.ui.i18n.LocalAppStrings
import com.example.ui.theme.AzureBright
import com.example.ui.theme.AzureSecondary
import com.example.ui.theme.EmeraldBright
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.viewmodel.CookingTimerState

private data class TimerPreset(val label: String, val minutes: Int)

private val TIMER_PRESETS = listOf(
    TimerPreset("Яйцо всмятку • 4 м", 4),
    TimerPreset("Паста аль денте • 9 м", 9),
    TimerPreset("Овощи на пару • 12 м", 12),
    TimerPreset("Запекание • 25 м", 25),
    TimerPreset("Томление • 40 м", 40)
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TimerScreen(
    timerState: CookingTimerState,
    onTogglePause: () -> Unit,
    onReset: () -> Unit,
    onAddMinute: () -> Unit,
    onSetDurationSeconds: (Int, String) -> Unit,
    onStartPreset: (Int, String) -> Unit,
    onDismissFinished: () -> Unit,
    contentPadding: PaddingValues,
    keepScreenOn: Boolean = true
) {
    val strings = LocalAppStrings.current
    val view = LocalView.current
    DisposableEffect(view, keepScreenOn, timerState.isRunning) {
        val prev = view.keepScreenOn
        if (keepScreenOn && timerState.isRunning) {
            view.keepScreenOn = true
        }
        onDispose { view.keepScreenOn = prev }
    }

    val progressTarget = if (timerState.totalSeconds > 0) {
        timerState.remainingSeconds.toFloat() / timerState.totalSeconds.toFloat()
    } else 0f
    val animatedProgress by animateFloatAsState(targetValue = progressTarget, label = "timer_progress")

    val mins = timerState.remainingSeconds / 60
    val secs = timerState.remainingSeconds % 60
    val formatted = "%02d:%02d".format(mins, secs)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(
                start = 16.dp,
                end = 16.dp,
                top = contentPadding.calculateTopPadding() + 8.dp,
                bottom = contentPadding.calculateBottomPadding() + 16.dp
            ),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = timerState.recipeTitle ?: timerState.label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.fillMaxWidth()
        )

        LiquidGlassCard(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Box(
                    modifier = Modifier.size(220.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val strokePx = 16.dp.toPx()
                        drawArc(
                            color = EmeraldPrimary.copy(alpha = 0.14f),
                            startAngle = 0f,
                            sweepAngle = 360f,
                            useCenter = false,
                            style = Stroke(width = strokePx, cap = StrokeCap.Round)
                        )
                        drawArc(
                            brush = Brush.sweepGradient(
                                listOf(EmeraldPrimary, EmeraldBright, AzureBright, AzureSecondary, EmeraldPrimary)
                            ),
                            startAngle = -90f,
                            sweepAngle = 360f * animatedProgress,
                            useCenter = false,
                            style = Stroke(width = strokePx, cap = StrokeCap.Round)
                        )
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = formatted,
                            fontFamily = JetBrainsMonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 42.sp,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.testTag("timer_display_text")
                        )
                        Text(
                            text = if (timerState.isRunning) strings.timerRunning else strings.timerReady,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                // Adjust duration +/- 1 min when not running
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FrostedGlassButton(
                        onClick = {
                            onSetDurationSeconds(
                                (timerState.remainingSeconds - 60).coerceAtLeast(60),
                                timerState.label
                            )
                        },
                        enabled = !timerState.isRunning,
                        shape = CircleShape,
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Remove,
                            contentDescription = "Минус 1 минута",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    FrostedGlassButton(
                        onClick = onTogglePause,
                        isAccent = true,
                        shape = RoundedCornerShape(22.dp),
                        contentPadding = PaddingValues(horizontal = 26.dp, vertical = 14.dp),
                        modifier = Modifier.testTag("timer_play_pause_button")
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = if (timerState.isRunning) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                                contentDescription = if (timerState.isRunning) strings.timerPause else strings.timerStart,
                                tint = Color.White
                            )
                            Text(
                                text = if (timerState.isRunning) strings.timerPause else strings.timerStart,
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White
                            )
                        }
                    }

                    FrostedGlassButton(
                        onClick = onAddMinute,
                        shape = CircleShape,
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Add,
                            contentDescription = "Плюс 1 минута",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                FrostedGlassButton(
                    onClick = onReset,
                    shape = RoundedCornerShape(14.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    modifier = Modifier.testTag("timer_reset_button")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Refresh,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = strings.timerReset,
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }

        LiquidGlassCard(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = strings.timerPresetsTitle,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    TIMER_PRESETS.forEach { preset ->
                        FrostedGlassButton(
                            onClick = { onStartPreset(preset.minutes, preset.label) },
                            shape = RoundedCornerShape(14.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                            modifier = Modifier.testTag("timer_preset_${preset.minutes}")
                        ) {
                            Text(
                                text = preset.label,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
    }

    if (timerState.isFinished) {
        AlertDialog(
            onDismissRequest = onDismissFinished,
            title = { Text(strings.timerFinishedTitle) },
            text = {
                Text(
                    text = "${timerState.recipeTitle ?: timerState.label} — ${strings.timerDone}",
                    style = MaterialTheme.typography.bodyLarge
                )
            },
            confirmButton = {
                TextButton(onClick = onDismissFinished) {
                    Text(strings.timerDone)
                }
            }
        )
    }
}
