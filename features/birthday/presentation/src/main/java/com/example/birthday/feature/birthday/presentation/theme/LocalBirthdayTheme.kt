package com.example.birthday.feature.birthday.presentation.theme

import androidx.compose.runtime.staticCompositionLocalOf

val LocalBirthdayTheme = staticCompositionLocalOf<BirthdayThemeUiConfig> {
    error("BirthdayThemeUiConfig not provided")
}