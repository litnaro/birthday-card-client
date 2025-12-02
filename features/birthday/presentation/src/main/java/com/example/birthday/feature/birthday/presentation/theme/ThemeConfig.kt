package com.example.birthday.feature.birthday.presentation.theme

import androidx.compose.ui.graphics.Color
import com.example.birthday.feature.birthday.domain.entities.Theme
import com.example.birthday.feature.birthday.presentation.R

fun themeConfig(theme: Theme): BirthdayThemeUiConfig = when (theme) {
    Theme.PELICAN -> pelican
    Theme.FOX -> fox
    Theme.ELEPHANT -> elephant
}

private val pelican = BirthdayThemeUiConfig(
    backgroundColor = Color(0xFFDAF1F6),
    backgroundRes = R.drawable.bg_pelican,
    photoPlaceholderRes = R.drawable.ic_placeholder_pelican,
    choosePhotoIconRes = R.drawable.ic_take_photo_pelican
)

private val fox = BirthdayThemeUiConfig(
    backgroundColor = Color(0xFFC5E8DF),
    backgroundRes = R.drawable.bg_fox,
    photoPlaceholderRes = R.drawable.ic_placeholder_fox,
    choosePhotoIconRes = R.drawable.ic_take_photo_fox
)

private val elephant = BirthdayThemeUiConfig(
    backgroundColor = Color(0xFFFEEFCB),
    backgroundRes = R.drawable.bg_elephant,
    photoPlaceholderRes = R.drawable.ic_placeholder_elephant,
    choosePhotoIconRes = R.drawable.ic_take_photo_elephant
)