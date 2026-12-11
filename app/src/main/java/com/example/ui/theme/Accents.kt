package com.example.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/**
 * Semantic status colors that stay readable in both app themes.
 *
 * Use these instead of the raw [MintSecondary] / [AmberAccent] / [RedAccent] / [CyanPrimary]
 * constants whenever the color is used for text or icons on a tinted surface.
 */
object AppAccents {
    val green: Color
        @Composable get() = if (LocalIsDarkTheme.current) MintSecondary else GreenAccentLight

    val amber: Color
        @Composable get() = if (LocalIsDarkTheme.current) AmberAccent else AmberAccentLight

    val red: Color
        @Composable get() = if (LocalIsDarkTheme.current) RedAccentDark else RedAccentLight

    val blue: Color
        @Composable get() = if (LocalIsDarkTheme.current) BlueAccentDark else BlueAccentLight
}
