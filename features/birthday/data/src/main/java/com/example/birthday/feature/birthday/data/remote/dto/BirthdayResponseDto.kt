package com.example.birthday.feature.birthday.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BirthdayResponseDto(
    @SerialName("name") val name: String? = null,
    @SerialName("dob") val dobMillis: Long? = null,
    @SerialName("theme") val theme: String? = null
)