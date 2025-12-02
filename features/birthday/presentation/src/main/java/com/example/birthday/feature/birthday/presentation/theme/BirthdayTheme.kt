package com.example.birthday.feature.birthday.presentation.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import com.example.birthday.feature.birthday.domain.entities.Theme

@Composable
fun BirthdayTheme(
    theme: Theme,
    content: @Composable () -> Unit
) {
    val config = remember(theme) { themeConfig(theme) }

    CompositionLocalProvider(
        LocalBirthdayTheme provides config,
        content = content
    )
}