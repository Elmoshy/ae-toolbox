package com.elmoshy.aetoolbox.core.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val darkScheme = darkColorScheme(
    primary = AeColors.accent,
    onPrimary = AeColors.onAccent,
    background = AeColors.bg,
    onBackground = AeColors.textPrimary,
    surface = AeColors.surface,
    onSurface = AeColors.textPrimary,
    surfaceVariant = AeColors.surfaceRaised,
    onSurfaceVariant = AeColors.textSecondary,
    outline = AeColors.outline,
    error = AeColors.error
)

@Composable
fun AeTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkScheme,
        typography = AeType.typography,
        content = content
    )
}
