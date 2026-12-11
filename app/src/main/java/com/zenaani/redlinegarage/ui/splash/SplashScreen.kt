package com.zenaani.redlinegarage.ui.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.zenaani.redlinegarage.core.components.RedlineLogo
import kotlinx.coroutines.delay

private const val FadeInDurationMs = 350
private const val RedRevealDurationMs = 850
private const val SplashHoldDurationMs = 500L

@Composable
fun SplashScreen(
    onSplashFinished: () -> Unit,
) {
    val alpha = remember { Animatable(0f) }
    val redReveal = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        alpha.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = FadeInDurationMs),
        )
        redReveal.animateTo(
            targetValue = 1f,
            animationSpec = tween(
                durationMillis = RedRevealDurationMs,
                easing = FastOutSlowInEasing,
            ),
        )
        delay(SplashHoldDurationMs)
        onSplashFinished()
    }

    SplashScreenContent(
        alpha = alpha.value,
        redRevealProvider = { redReveal.value },
    )
}

@Composable
private fun SplashScreenContent(
    alpha: Float,
    redRevealProvider: () -> Float,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center,
    ) {
        RedlineLogo(
            modifier = Modifier.alpha(alpha),
            titleSize = 38.sp,
            subtitleSize = 14.sp,
            subtitleLetterSpacing = 5.sp,
            horizontalAlignment = Alignment.CenterHorizontally,
            titleRevealProgress = redRevealProvider,
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
private fun SplashScreenPreview() {
    SplashScreenContent(
        alpha = 1f,
        redRevealProvider = { 0.65f },
    )
}
