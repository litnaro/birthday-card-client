package com.example.birthday.feature.birthday.data.mappers.impl

import com.example.birthday.feature.birthday.data.mappers.BirthdayInfoMapper
import com.example.birthday.feature.birthday.data.remote.dto.BirthdayResponseDto
import com.example.birthday.feature.birthday.domain.entities.BirthdayInfo
import com.example.birthday.feature.birthday.domain.entities.Theme
import javax.inject.Inject

internal class BirthdayInfoMapperImpl @Inject constructor() : BirthdayInfoMapper {

    private companion object {
        const val THEME_PELICAN = "pelican"
        const val THEME_FOX = "fox"
        const val THEME_ELEPHANT = "elephant"
    }

    override fun map(dto: BirthdayResponseDto?): BirthdayInfo? {
        if (dto == null) return null

        val name = dto.name ?: return null
        val dobMillis = dto.dobMillis ?: return null
        val theme = when (dto.theme?.lowercase()) {
            THEME_PELICAN -> Theme.PELICAN
            THEME_FOX -> Theme.FOX
            THEME_ELEPHANT -> Theme.ELEPHANT
            else -> return null
        }

        return BirthdayInfo(
            name = name,
            dobMillis = dobMillis,
            theme = theme
        )
    }
}