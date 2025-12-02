package com.example.birthday.feature.birthday.presentation.card

import android.net.Uri
import androidx.lifecycle.SavedStateHandle
import com.example.birthday.feature.birthday.domain.entities.Theme
import com.example.birthday.feature.birthday.presentation.navigation.BirthdayRoute

data class BirthdayNavArgs(
    val name: String,
    val dobMillis: Long,
    val theme: Theme,
) {
    companion object {
        fun from(savedStateHandle: SavedStateHandle): BirthdayNavArgs {
            val rawName: String = checkNotNull(savedStateHandle[BirthdayRoute.nameArg])
            val dob: Long = checkNotNull(savedStateHandle[BirthdayRoute.dobArg])
            val themeStr: String = checkNotNull(savedStateHandle[BirthdayRoute.themeArg])

            return BirthdayNavArgs(
                name = Uri.decode(rawName),
                dobMillis = dob,
                theme = Theme.valueOf(themeStr),
            )
        }
    }
}