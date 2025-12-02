package com.example.birthday.feature.birthday.domain.usecases

import com.example.birthday.feature.birthday.domain.CalculateAgeUseCase
import com.example.birthday.feature.birthday.domain.entities.Age
import java.time.Instant
import java.time.ZoneId
import javax.inject.Inject

internal class CalculateAgeUseCaseImpl @Inject constructor() : CalculateAgeUseCase {

    override fun invoke(dobMillis: Long, nowMillis: Long): Age {
        // TODO: Consider extracting date/age calculation logic into a separate utility
        val zone = ZoneId.systemDefault()
        val dob = Instant.ofEpochMilli(dobMillis).atZone(zone).toLocalDate()
        val now = Instant.ofEpochMilli(nowMillis).atZone(zone).toLocalDate()

        val years = dob.until(now).years
        val months = dob.until(now).months

        return if (years == 0) {
            Age.InMonths(months.coerceIn(0, 11))
        } else {
            Age.InYears(years.coerceIn(1, 9))
        }
    }
}