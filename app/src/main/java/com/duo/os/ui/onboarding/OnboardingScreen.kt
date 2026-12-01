package com.duo.os.ui.onboarding

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.duo.os.ui.theme.DuoColors

private data class Page(val title: String, val body: String)

private val pages = listOf(
    Page("Two devices, one experience", "DUO OS links two Android devices on your own Wi-Fi so they can share files, text and notes. Each device stays fully independent."),
    Page("Private by design", "No account and no cloud. Devices talk directly to each other over an encrypted connection, and only devices you have paired are ever trusted."),
    Page("You stay in control", "Clipboard and notification sharing are off until you turn them on, and you can unpair or disconnect at any time."),
)

@Composable
fun OnboardingScreen(onDone: () -> Unit) {
    var index by rememberSaveable { mutableIntStateOf(0) }
    val last = index == pages.lastIndex

    Box(
        Modifier.fillMaxSize().background(DuoColors.Background).statusBarsPadding().navigationBarsPadding(),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            Modifier.widthIn(max = 520.dp).fillMaxSize().padding(28.dp),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Spacer(Modifier.height(1.dp))
            AnimatedContent(targetState = index, label = "onboarding") { i ->
                Column {
                    Text(pages[i].title, style = MaterialTheme.typography.titleLarge, color = DuoColors.Text)
                    Spacer(Modifier.height(12.dp))
                    Text(pages[i].body, style = MaterialTheme.typography.bodyLarge, color = DuoColors.TextMuted)
                }
            }
            Column {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                    pages.indices.forEach { i ->
                        Box(
                            Modifier.padding(4.dp).size(if (i == index) 10.dp else 8.dp).clip(CircleShape)
                                .background(if (i == index) DuoColors.Primary else DuoColors.SurfaceHigh),
                        )
                    }
                }
                Spacer(Modifier.height(20.dp))
                Button(
                    onClick = { if (last) onDone() else index++ },
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = DuoColors.Primary, contentColor = DuoColors.Background),
                ) { Text(if (last) "Get started" else "Next") }
            }
        }
    }
}
