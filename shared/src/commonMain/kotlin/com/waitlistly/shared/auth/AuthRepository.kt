package com.waitlistly.shared.auth

import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val session: Flow<Session?>

    suspend fun login(email: String, password: String): Session
    suspend fun logout()
}

class FakeAuthRepository : AuthRepository {
    private val sessionFlow = kotlinx.coroutines.flow.MutableStateFlow<Session?>(null)

    override val session: Flow<Session?> = sessionFlow

    override suspend fun login(email: String, password: String): Session {
        require(email.isNotBlank() && password.isNotBlank()) { "Email and password are required" }
        val fakeSession = Session(
            accessToken = "fake-token-$email",
            user = User(
                id = email,
                email = email,
                name = email.substringBefore("@", email),
            ),
        )
        sessionFlow.value = fakeSession
        return fakeSession
    }

    override suspend fun logout() {
        sessionFlow.value = null
    }
}
