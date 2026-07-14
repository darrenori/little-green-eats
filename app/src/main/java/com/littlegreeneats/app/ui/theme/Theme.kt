package com.littlegreeneats.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Green,
    onPrimary = Color.White,
    primaryContainer = GreenPale,
    onPrimaryContainer = GreenDeep,
    secondary = GreenDark,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFDCEFE4),
    onSecondaryContainer = GreenDeep,
    tertiary = Sunflower,
    background = Cream,
    onBackground = Ink,
    surface = Color.White,
    onSurface = Ink,
    surfaceVariant = Color(0xFFE8EFE9),
    onSurfaceVariant = Color(0xFF52655B),
    outline = Color(0xFFC3D2C8)
)

private val DarkColors = darkColorScheme(
    primary = GreenMint,
    onPrimary = GreenDeep,
    primaryContainer = GreenDark,
    onPrimaryContainer = GreenPale,
    secondary = GreenPale,
    onSecondary = GreenDeep,
    secondaryContainer = Color(0xFF1D3A2C),
    onSecondaryContainer = GreenPale,
    tertiary = Sunflower,
    background = NightBg,
    onBackground = Color(0xFFE4EFE8),
    surface = NightSurface,
    onSurface = Color(0xFFE4EFE8),
    surfaceVariant = Color(0xFF23392D),
    onSurfaceVariant = Color(0xFF9DB5A7),
    outline = Color(0xFF3C5648)
)

@Composable
fun LittleGreenEatsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = AppTypography,
        content = content
    )
}
