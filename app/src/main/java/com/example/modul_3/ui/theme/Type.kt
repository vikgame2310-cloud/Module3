package com.example.modul_3.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.example.modul_3.R

val Montserrat = FontFamily(
    Font(R.font.montserrat_regular, FontWeight.Normal),
    Font(R.font.montserrat_medium, FontWeight.Medium),
    Font(R.font.montserrat_bold, FontWeight.Bold)
)

private val DefaultTypography = Typography()

val AppTypography = Typography(
    displayLarge = DefaultTypography.displayLarge.copy(fontFamily = Montserrat),
    displayMedium = DefaultTypography.displayMedium.copy(fontFamily = Montserrat),
    displaySmall = DefaultTypography.displaySmall.copy(fontFamily = Montserrat),
    headlineLarge = DefaultTypography.headlineLarge.copy(fontFamily = Montserrat),
    headlineMedium = DefaultTypography.headlineMedium.copy(fontFamily = Montserrat, fontWeight = FontWeight.Bold),
    headlineSmall = DefaultTypography.headlineSmall.copy(fontFamily = Montserrat),
    titleLarge = DefaultTypography.titleLarge.copy(fontFamily = Montserrat, fontWeight = FontWeight.Bold),
    titleMedium = DefaultTypography.titleMedium.copy(fontFamily = Montserrat),
    titleSmall = DefaultTypography.titleSmall.copy(fontFamily = Montserrat),
    bodyLarge = DefaultTypography.bodyLarge.copy(fontFamily = Montserrat),
    bodyMedium = DefaultTypography.bodyMedium.copy(fontFamily = Montserrat),
    bodySmall = DefaultTypography.bodySmall.copy(fontFamily = Montserrat),
    labelLarge = DefaultTypography.labelLarge.copy(fontFamily = Montserrat),
    labelMedium = DefaultTypography.labelMedium.copy(fontFamily = Montserrat),
    labelSmall = DefaultTypography.labelSmall.copy(fontFamily = Montserrat)
)
