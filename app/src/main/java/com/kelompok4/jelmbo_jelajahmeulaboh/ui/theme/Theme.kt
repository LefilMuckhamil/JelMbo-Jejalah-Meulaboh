package com.kelompok4.jelmbo_jelajahmeulaboh.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = TropicalTeal,
    onPrimary = Color.White,
    primaryContainer = TropicalTealDark,
    onPrimaryContainer = TextPrimaryDark,
    secondary = GoldAccent,
    onSecondary = Color.Black,
    secondaryContainer = GoldAccentDark,
    onSecondaryContainer = Color.Black,
    background = BackgroundDark,
    onBackground = TextPrimaryDark,
    surface = SurfaceDark,
    onSurface = TextPrimaryDark,
    surfaceVariant = Color(0xFF222C31),
    onSurfaceVariant = TextSecondaryDark
)

private val LightColorScheme = lightColorScheme(
    primary = TropicalTeal,
    onPrimary = Color.White,
    primaryContainer = TropicalTealLight,
    onPrimaryContainer = TropicalTealDark,
    secondary = GoldAccent,
    onSecondary = Color.White,
    secondaryContainer = GoldAccentLight,
    onSecondaryContainer = Color(0xFF5D4037),
    background = BackgroundLight,
    onBackground = TextPrimaryLight,
    surface = SurfaceLight,
    onSurface = TextPrimaryLight,
    surfaceVariant = Color(0xFFE6F0F0),
    onSurfaceVariant = TextSecondaryLight
)

@Composable
fun JelMboJelajahMeulabohTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
