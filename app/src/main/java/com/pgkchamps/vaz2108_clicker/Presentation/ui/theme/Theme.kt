package com.pgkchamps.vaz2108_clicker.Presentation.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Botton,          // цвет кнопок ("Вход", "Магазин", "Купить")
    onPrimary = Color.White,   // белый текст на кнопках
    background = BackGround,   // общий тёмный фон экранов
    surface = BackGround,      // фон шторки и поверхностей
    onSurfaceVariant = SecondText // цвет второстепенного текста
)
@Composable
fun Vaz2108_ClickerTheme(
    darkTheme: Boolean = true, // всегда тёмная тема
    dynamicColor: Boolean = false, // отключаем системную перекраску
    content: @Composable () -> Unit
) {
    val colorScheme = DarkColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
