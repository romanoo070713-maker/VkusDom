package com.example.ui.components

import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.EnterExitState
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.unit.dp

/**
 * Applies a real-time Gaussian blur transition during Enter/Exit animations
 * across NavHost destinations and AnimatedContent windows.
 */
@Composable
fun AnimatedContentScope.BlurNavTransitionContainer(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val blurScale = LocalBlurIntensity.current.scale
    val maxBlurDp = (18f * blurScale).dp

    val blurRadius by transition.animateDp(
        transitionSpec = { tween(durationMillis = 260) },
        label = "window_transition_blur"
    ) { state ->
        when (state) {
            EnterExitState.PreEnter -> maxBlurDp
            EnterExitState.Visible -> 0.dp
            EnterExitState.PostExit -> maxBlurDp
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .then(if (blurRadius > 0.2.dp) Modifier.blur(blurRadius) else Modifier)
    ) {
        content()
    }
}
