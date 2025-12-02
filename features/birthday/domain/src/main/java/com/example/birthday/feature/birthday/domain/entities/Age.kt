package com.example.birthday.feature.birthday.domain.entities

sealed class Age {
    data class InMonths(val value: Int) : Age()
    data class InYears(val value: Int) : Age()
}