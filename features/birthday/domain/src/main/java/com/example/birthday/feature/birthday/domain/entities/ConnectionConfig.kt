package com.example.birthday.feature.birthday.domain.entities

data class ConnectionConfig(
    val ip: String,
    val port: Int
)

fun ConnectionConfig.toWebSocketUrl(): String =
    "ws://${ip.trim()}:$port/nanit"