package com.jarvis.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val JarvisColorScheme = darkColorScheme(
    primary = JarvisGreen,
    onPrimary = JarvisBlack,
    secondary = JarvisDimGreen,
    onSecondary = JarvisBlack,
    background = JarvisBlack,
    onBackground = JarvisGreen,
    surface = JarvisDeepGreen,
    onSurface = JarvisGreen,
    surfaceVariant = JarvisDarkGreen,
    onSurfaceVariant = JarvisTextMuted,
    error = JarvisError,
    onError = JarvisBlack
)

@Composable
fun JarvisTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = JarvisColorScheme,
        content = content
    )
}
