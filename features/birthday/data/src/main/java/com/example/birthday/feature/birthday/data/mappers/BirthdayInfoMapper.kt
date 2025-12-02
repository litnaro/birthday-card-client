package com.example.birthday.feature.birthday.data.mappers

import com.example.birthday.feature.birthday.data.remote.dto.BirthdayResponseDto
import com.example.birthday.feature.birthday.domain.entities.BirthdayInfo

interface BirthdayInfoMapper {
    fun map(dto: BirthdayResponseDto?): BirthdayInfo?
}