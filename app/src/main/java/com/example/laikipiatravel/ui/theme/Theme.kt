package com.example.laikipiatravel.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors: ColorScheme = lightColorScheme(
    primary = SavannaGold,
    onPrimary = Night,
    secondary = SkyBlue,
    onSecondary = ColorWhite,
    tertiary = Mint,
    background = Sand,
    onBackground = Night,
    surface = ColorWhite,
    onSurface = Night,
    error = CoralSunset,
)

private val DarkColors: ColorScheme = darkColorScheme(
    primary = SavannaGold,
    onPrimary = Night,
    secondary = SkyBlue,
    onSecondary = ColorBlack,
    tertiary = Mint,
    background = Night,
    onBackground = Sand,
    surface = Night,
    onSurface = Sand,
    error = CoralSunset,
)

private val ColorWhite = androidx.compose.ui.graphics.Color(0xFFFFFFFF)
private val ColorBlack = androidx.compose.ui.graphics.Color(0xFF000000)

@Composable
fun LaikipiaTravelTheme(
    useDarkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (useDarkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colors,
        typography = Typography,
        content = content
    )
}
