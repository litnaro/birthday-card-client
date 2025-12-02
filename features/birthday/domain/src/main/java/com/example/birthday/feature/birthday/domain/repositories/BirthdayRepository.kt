package com.example.birthday.feature.birthday.domain.repositories

import com.example.birthday.core.essentials.Container
import com.example.birthday.feature.birthday.domain.entities.BirthdayInfo
import com.example.birthday.feature.birthday.domain.entities.ConnectionConfig

/**
 * Provides birthday data received from the server.
 */
interface BirthdayRepository {
    suspend fun getBirthdayInfo(config: ConnectionConfig): Container<BirthdayInfo?>
}