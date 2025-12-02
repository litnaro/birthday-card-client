package com.example.birthday.feature.birthday.presentation.navigation

import android.net.Uri
import com.example.birthday.feature.birthday.domain.entities.Theme

object ConnectionRoute {
    const val route = "connection"
}

object BirthdayRoute {
    private const val base = "birthday"
    const val nameArg = "name"
    const val dobArg = "dob"
    const val themeArg = "theme"

    const val route = "$base/{$nameArg}/{$dobArg}/{$themeArg}"

    fun createRoute(
        name: String,
        dobMillis: Long,
        theme: Theme,
    ): String {
        val encodedName = Uri.encode(name)
        return "$base/$encodedName/$dobMillis/${theme.name}"
    }
}