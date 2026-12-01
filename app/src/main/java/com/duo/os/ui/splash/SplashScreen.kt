package com.duo.os.ui.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import com.duo.os.ui.theme.DuoColors
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    val alpha = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        alpha.animateTo(1f, tween(700))
        delay(700)
        onFinished()
    }
    Box(
        Modifier.fillMaxSize().background(DuoColors.Background),
        contentAlignment = Alignment.Center,
    ) {
        Column(Modifier.alpha(alpha.value), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                "DUO OS",
                style = MaterialTheme.typography.headlineLarge.copy(
                    brush = Brush.linearGradient(listOf(DuoColors.Primary, DuoColors.Secondary)),
                ),
            )
            Spacer(Modifier.height(8.dp))
            Text(
                "Two phones. One shared experience.",
                style = MaterialTheme.typography.bodyMedium,
                color = DuoColors.TextMuted,
                modifier = Modifier.padding(horizontal = 24.dp),
            )
        }
    }
}
