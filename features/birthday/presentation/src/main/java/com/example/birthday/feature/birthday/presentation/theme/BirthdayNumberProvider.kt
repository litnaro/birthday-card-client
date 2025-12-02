package com.example.birthday.feature.birthday.presentation.theme

import com.example.birthday.feature.birthday.presentation.R

object BirthdayNumberProvider {

    private val numbers = listOf(
        R.drawable.number_0,
        R.drawable.number_1,
        R.drawable.number_2,
        R.drawable.number_3,
        R.drawable.number_4,
        R.drawable.number_5,
        R.drawable.number_6,
        R.drawable.number_7,
        R.drawable.number_8,
        R.drawable.number_9,
        R.drawable.number_10,
        R.drawable.number_11,
        R.drawable.number_12,
    )

    fun forValue(value: Int): Int? =
        numbers.getOrNull(value)
}