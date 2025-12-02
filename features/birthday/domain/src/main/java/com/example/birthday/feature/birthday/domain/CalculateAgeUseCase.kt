package com.example.birthday.feature.birthday.domain

import com.example.birthday.feature.birthday.domain.entities.Age

/**
 * Calculates age (in months or years) based on the given date of birth.
 */
interface CalculateAgeUseCase {
    operator fun invoke(dobMillis: Long, nowMillis: Long = System.currentTimeMillis()): Age
}