package com.pgkchamps.vaz2108_clicker.Presentation.ui.theme

import androidx.compose.ui.graphics.Color

// Тёмная тема
val DarkBackGround = Color(0xFF1D1D25)
val DarkCard = Color(0xFF23252A)
val DarkNavBar = Color(0xFF23252A)
val DarkButton = Color(0xFF372D44)
val DarkSecondText = Color(0xFFA7A0D7)
val DarkMutedText = Color(0xFFB0B3B8)

// Светлая тема (та же гамма, противоположная по светлости)
val LightBackGround = Color(0xFFF3F2F8)
val LightCard = Color(0xFFFFFFFF)
val LightNavBar = Color(0xFFEAE8F3)
val LightButton = Color(0xFF6D5988)
val LightSecondText = Color(0xFF534D7A)
val LightMutedText = Color(0xFF5E5A6E)

data class AppColors(
    val cardContainer: Color,
    val navBarContainer: Color,
    val secondaryText: Color,
    val accentGreen: Color,
    val accentRed: Color,
    val dangerContainer: Color,
    val dangerContent: Color,
    val fieldUnfocusedBorder: Color,
    val fieldUnfocusedLabel: Color
)

val DarkAppColors = AppColors(
    cardContainer = DarkCard,
    navBarContainer = DarkNavBar,
    secondaryText = DarkMutedText,
    accentGreen = Color(0xFF195634),
    accentRed = Color(0xFF790606),
    dangerContainer = Color(0xFF281111),
    dangerContent = Color.White,
    fieldUnfocusedBorder = Color(0xFF4A4D57),
    fieldUnfocusedLabel = Color(0xFF7A7E8A)
)

val LightAppColors = AppColors(
    cardContainer = LightCard,
    navBarContainer = LightNavBar,
    secondaryText = LightMutedText,
    accentGreen = Color(0xFF2E7D52),
    accentRed = Color(0xFFB3261E),
    dangerContainer = Color(0xFFFCE8E8),
    dangerContent = Color(0xFF9E1B1B),
    fieldUnfocusedBorder = Color(0xFFC5C2D4),
    fieldUnfocusedLabel = Color(0xFF6E6A80)
)