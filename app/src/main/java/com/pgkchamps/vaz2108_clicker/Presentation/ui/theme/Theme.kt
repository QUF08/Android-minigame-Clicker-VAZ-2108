package com.pgkchamps.vaz2108_clicker.Presentation.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = DarkButton,
    onPrimary = Color.White,
    background = DarkBackGround,
    onBackground = Color.White,
    surface = DarkBackGround,
    onSurface = Color.White,
    surfaceVariant = DarkCard,
    onSurfaceVariant = DarkSecondText
)

private val LightColorScheme = lightColorScheme(
    primary = LightButton,
    onPrimary = Color.White,
    background = LightBackGround,
    onBackground = Color(0xFF1D1D25),
    surface = LightBackGround,
    onSurface = Color(0xFF1D1D25),
    surfaceVariant = Color(0xFFE6E4F0),
    onSurfaceVariant = LightSecondText
)

val LocalAppColors = staticCompositionLocalOf { DarkAppColors }

object AppTheme {
    val colors: AppColors
        @Composable
        @ReadOnlyComposable
        get() = LocalAppColors.current
}

@Composable
fun Vaz2108_ClickerTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val appColors = if (darkTheme) DarkAppColors else LightAppColors

    CompositionLocalProvider(LocalAppColors provides appColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}