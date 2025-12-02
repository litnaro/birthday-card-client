package com.example.birthday.feature.birthday.domain

import com.example.birthday.core.essentials.Container
import com.example.birthday.feature.birthday.domain.entities.BirthdayInfo
import com.example.birthday.feature.birthday.domain.entities.ConnectionConfig

/**
 * Fetches birthday information from the server using the provided connection config.
 */
interface GetBirthdayInfoUseCase {
    suspend operator fun invoke(config: ConnectionConfig): Container<BirthdayInfo?>
}