package com.example.pz8.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.example.pz8.R

/** Шрифт Ubuntu (отличается от стандартного Roboto), файлы лежат в res/font. */
val UbuntuFamily = FontFamily(
    Font(R.font.ubuntu_regular, FontWeight.Normal),
    Font(R.font.ubuntu_medium, FontWeight.Medium),
    Font(R.font.ubuntu_bold, FontWeight.Bold)
)

private val base = Typography()

/** Типографика приложения: все стили Material 3 переведены на шрифт Ubuntu. */
val AppTypography = Typography(
    displayLarge = base.displayLarge.copy(fontFamily = UbuntuFamily, fontWeight = FontWeight.Bold),
    displayMedium = base.displayMedium.copy(fontFamily = UbuntuFamily, fontWeight = FontWeight.Bold),
    displaySmall = base.displaySmall.copy(fontFamily = UbuntuFamily, fontWeight = FontWeight.Bold),
    headlineLarge = base.headlineLarge.copy(fontFamily = UbuntuFamily, fontWeight = FontWeight.Medium),
    headlineMedium = base.headlineMedium.copy(fontFamily = UbuntuFamily, fontWeight = FontWeight.Medium),
    headlineSmall = base.headlineSmall.copy(fontFamily = UbuntuFamily, fontWeight = FontWeight.Medium),
    titleLarge = base.titleLarge.copy(fontFamily = UbuntuFamily, fontWeight = FontWeight.Medium),
    titleMedium = base.titleMedium.copy(fontFamily = UbuntuFamily, fontWeight = FontWeight.Medium),
    titleSmall = base.titleSmall.copy(fontFamily = UbuntuFamily, fontWeight = FontWeight.Medium),
    bodyLarge = base.bodyLarge.copy(fontFamily = UbuntuFamily),
    bodyMedium = base.bodyMedium.copy(fontFamily = UbuntuFamily),
    bodySmall = base.bodySmall.copy(fontFamily = UbuntuFamily),
    labelLarge = base.labelLarge.copy(fontFamily = UbuntuFamily, fontWeight = FontWeight.Medium),
    labelMedium = base.labelMedium.copy(fontFamily = UbuntuFamily, fontWeight = FontWeight.Medium),
    labelSmall = base.labelSmall.copy(fontFamily = UbuntuFamily, fontWeight = FontWeight.Medium)
)
