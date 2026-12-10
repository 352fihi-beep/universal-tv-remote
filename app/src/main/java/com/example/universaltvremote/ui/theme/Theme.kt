package com.example.universaltvremote.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFE91E63),
    secondary = Color(0xFF4A148C),
    background = Color(0xFF1A0A2E),
    surface = Color(0xFF2D1B4E)
)

@Composable
fun UniversalTvRemoteTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        content = content
    )
}
