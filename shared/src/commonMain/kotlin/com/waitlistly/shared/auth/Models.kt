package com.waitlistly.shared.auth

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val id: String,
    val email: String,
    val name: String,
)

@Serializable
data class Session(
    val accessToken: String,
    val user: User,
)
