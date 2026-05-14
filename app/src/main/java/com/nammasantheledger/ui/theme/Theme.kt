package com.nammasantheledger.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightScheme = lightColorScheme(
    primary = DeepGreen,
    onPrimary = SoftWhite,
    secondary = Clay,
    background = SoftWhite,
    surface = Color.White,
    tertiary = WarmYellow
)

private val DarkScheme = darkColorScheme(
    primary = Clay,
    secondary = WarmYellow,
    background = DeepGreenDark,
    surface = DeepGreen,
    onPrimary = DeepGreenDark
)

@Composable
fun NammaSantheLedgerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkScheme else LightScheme,
        typography = AppTypography,
        content = content
    )
}
