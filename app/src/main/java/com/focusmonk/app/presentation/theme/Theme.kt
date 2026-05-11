package com.focusmonk.app.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val MonkGreenDark = Color(0xFF1B5E20)
private val MonkGreenLight = Color(0xFF2E7D32)
private val AccentLight = Color(0xFF66BB6A)

private val LightColors =
    lightColorScheme(
        primary = MonkGreenLight,
        secondary = AccentLight,
        tertiary = MonkGreenDark,
        background = Color(0xFFFAFAFA),
        surface = Color(0xFFFFFFFF),
    )

private val DarkColors =
    darkColorScheme(
        primary = Color(0xFF81C784),
        secondary = Color(0xFFA5D6A7),
        tertiary = MonkGreenDark,
        background = Color(0xFF121212),
        surface = Color(0xFF1E1E1E),
    )

@Composable
fun FocusMonkTheme(
    useDarkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colors = if (useDarkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colors,
        content = content,
    )
}
