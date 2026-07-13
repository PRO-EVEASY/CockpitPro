package com.cockpitpro.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val CockpitAccent = Color(0xFF00E5A8)
val CockpitBackground = Color(0xFF0F1B2B)
val CockpitSurface = Color(0xFF16233A)
val CockpitOnSurface = Color(0xFFE7EEF7)

private val CockpitDarkScheme = darkColorScheme(
    primary = CockpitAccent,
    secondary = CockpitAccent,
    background = CockpitBackground,
    surface = CockpitSurface,
    onBackground = CockpitOnSurface,
    onSurface = CockpitOnSurface,
    onPrimary = Color(0xFF00251A)
)

@Composable
fun CockpitProTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = CockpitDarkScheme,
        typography = CockpitTypography,
        content = content
    )
}
