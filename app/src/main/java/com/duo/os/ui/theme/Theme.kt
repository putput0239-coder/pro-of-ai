package com.duo.os.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val DuoColorScheme = darkColorScheme(
    primary = DuoColors.Primary,
    onPrimary = DuoColors.Background,
    secondary = DuoColors.Secondary,
    onSecondary = DuoColors.Background,
    background = DuoColors.Background,
    onBackground = DuoColors.Text,
    surface = DuoColors.Surface,
    onSurface = DuoColors.Text,
    surfaceVariant = DuoColors.SurfaceHigh,
    onSurfaceVariant = DuoColors.TextMuted,
    error = DuoColors.Error,
)

private val DuoTypography = Typography(
    headlineLarge = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Bold, fontSize = 32.sp, letterSpacing = 2.sp),
    titleLarge = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.SemiBold, fontSize = 22.sp),
    titleMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Medium, fontSize = 16.sp),
    bodyLarge = TextStyle(fontFamily = FontFamily.SansSerif, fontSize = 16.sp),
    bodyMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontSize = 14.sp),
    labelMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Medium, fontSize = 12.sp, letterSpacing = 0.5.sp),
)

/** DUO OS is dark-only by design. */
@Composable
fun DuoTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = DuoColorScheme, typography = DuoTypography, content = content)
}
