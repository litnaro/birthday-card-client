package com.example.birthday.feature.birthday.data.di

import com.example.birthday.feature.birthday.data.mappers.BirthdayInfoMapper
import com.example.birthday.feature.birthday.data.mappers.impl.BirthdayInfoMapperImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal interface BirthdayMapperModule {

    @Binds
    @Singleton
    fun bindBirthdayInfoMapper(impl: BirthdayInfoMapperImpl): BirthdayInfoMapper
}