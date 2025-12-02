package com.example.birthday.feature.birthday.domain.di

import com.example.birthday.feature.birthday.domain.CalculateAgeUseCase
import com.example.birthday.feature.birthday.domain.GetBirthdayInfoUseCase
import com.example.birthday.feature.birthday.domain.usecases.CalculateAgeUseCaseImpl
import com.example.birthday.feature.birthday.domain.usecases.GetBirthdayInfoUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
internal interface UseCasesModule {

    @Binds
    fun bindGetBirthdayInfoUseCase(impl: GetBirthdayInfoUseCaseImpl): GetBirthdayInfoUseCase

    @Binds
    fun bindCalculateAgeUseCase(impl: CalculateAgeUseCaseImpl): CalculateAgeUseCase

}