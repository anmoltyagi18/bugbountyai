package com.bountyai.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = BountyGreen,
    onPrimary = Color.Black,
    primaryContainer = BountyGreenDim,
    background = BountyDark,
    surface = BountyCard,
    surfaceVariant = BountySurface,
    onBackground = Color.White,
    onSurface = Color.White,
    outline = BountyBorder,
    secondary = InfoBlue,
    error = CriticalRed,
)

@Composable
fun BountyAITheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = BountyTypography,
        content = content
    )
}
