package com.luminastudios.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = GoldAmber,
    onPrimary = DeepCharcoal,
    background = DeepCharcoal,
    onBackground = WarmCream,
    surface = CardSurface,
    onSurface = WarmCream,
    secondary = MutedGold,
    onSecondary = DeepCharcoal,
    tertiary = SoftGold,
    outline = BorderColor
)

@Composable
fun LuminaStudiosTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = LuminaTypography,
        content = content
    )
}
