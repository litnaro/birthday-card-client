package com.example.birthday.feature.birthday.data.di

import com.example.birthday.feature.birthday.data.repositories.BirthdayRepositoryImpl
import com.example.birthday.feature.birthday.domain.repositories.BirthdayRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
internal interface BirthdayRepositoryModule {

    @Binds
    fun bindRepo(impl: BirthdayRepositoryImpl): BirthdayRepository
}