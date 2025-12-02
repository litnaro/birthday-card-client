package com.example.birthday.feature.birthday.data.repositories

import com.example.birthday.core.essentials.Container
import com.example.birthday.feature.birthday.data.mappers.BirthdayInfoMapper
import com.example.birthday.feature.birthday.data.remote.BirthdayRemoteDataSource
import com.example.birthday.feature.birthday.domain.entities.BirthdayInfo
import com.example.birthday.feature.birthday.domain.entities.ConnectionConfig
import com.example.birthday.feature.birthday.domain.repositories.BirthdayRepository
import javax.inject.Inject

internal class BirthdayRepositoryImpl @Inject constructor(
    private val remoteDataSource: BirthdayRemoteDataSource,
    private val birthdayInfoMapper: BirthdayInfoMapper
) : BirthdayRepository {

    override suspend fun getBirthdayInfo(config: ConnectionConfig): Container<BirthdayInfo?> {
        return try {
            val dto = remoteDataSource.fetchBirthdayInfo(config)
            val domain = birthdayInfoMapper.map(dto)
            Container.Success(domain)
        } catch (t: Throwable) {
            val exception = t as? Exception ?: Exception(t)
            Container.Error(exception)
        }
    }
}