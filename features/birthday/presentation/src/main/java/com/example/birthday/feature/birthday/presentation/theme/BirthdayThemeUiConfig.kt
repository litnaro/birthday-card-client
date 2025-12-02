package com.example.birthday.feature.birthday.presentation.theme

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color

data class BirthdayThemeUiConfig(
    val backgroundColor: Color,
    @param:DrawableRes val backgroundRes: Int,
    @param:DrawableRes val photoPlaceholderRes: Int,
    @param:DrawableRes val choosePhotoIconRes: Int
)