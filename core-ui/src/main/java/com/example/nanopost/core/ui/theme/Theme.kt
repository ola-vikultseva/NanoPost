package com.example.nanopost.core.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = darkColorScheme(
    primary = LavenderGlow,
    secondary = ShadowPlum,
    tertiary = RoyalAmethyst,
    surface = MidnightStone,
    surfaceVariant = ObsidianNight,

    onPrimary = RoyalAmethyst,
    onSecondary = MoonlitMist,
    onTertiary = LavenderGlow,
    onSurface = MoonlitMist,
    onSurfaceVariant = LavenderGlow,
)

private val DarkColorScheme = darkColorScheme(
    primary = LavenderGlow,
    secondary = ShadowPlum,
    tertiary = RoyalAmethyst,
    surface = MidnightStone,
    surfaceVariant = ObsidianNight,

    onPrimary = RoyalAmethyst,
    onSecondary = MoonlitMist,
    onTertiary = LavenderGlow,
    onSurface = MoonlitMist,
    onSurfaceVariant = LavenderGlow,
)

@Composable
fun NanoPostTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content,
    )
}