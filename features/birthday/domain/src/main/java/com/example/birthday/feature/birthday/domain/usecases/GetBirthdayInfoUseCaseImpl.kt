package com.example.birthday.feature.birthday.domain.usecases

import com.example.birthday.core.essentials.Container
import com.example.birthday.feature.birthday.domain.GetBirthdayInfoUseCase
import com.example.birthday.feature.birthday.domain.entities.BirthdayInfo
import com.example.birthday.feature.birthday.domain.entities.ConnectionConfig
import com.example.birthday.feature.birthday.domain.repositories.BirthdayRepository
import javax.inject.Inject

internal class GetBirthdayInfoUseCaseImpl @Inject constructor(
    private val birthdayRepository: BirthdayRepository
) : GetBirthdayInfoUseCase {

    override suspend fun invoke(config: ConnectionConfig): Container<BirthdayInfo?> {
        return birthdayRepository.getBirthdayInfo(config)
    }
}