package com.example.birthday.feature.birthday.domain.entities

data class BirthdayInfo(
    val name: String,
    val dobMillis: Long,
    val theme: Theme
)
