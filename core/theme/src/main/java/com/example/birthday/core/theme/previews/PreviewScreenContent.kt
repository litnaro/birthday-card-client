package com.example.birthday.core.theme.previews

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.birthday.core.theme.material.BirthdayTheme

@Composable
fun PreviewScreenContent(
    content: @Composable () -> Unit,
) {
    BirthdayTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            content()
        }
    }
}