package com.waitlistly.shared.auth

import com.waitlistly.shared.core.util.AppResult
import com.waitlistly.shared.core.util.runResult
import kotlinx.coroutines.flow.Flow

class LoginUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(email: String, password: String): AppResult<Session> = runResult {
        repository.login(email, password)
    }
}

class LogoutUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke() {
        repository.logout()
    }
}

class ObserveSessionUseCase(private val repository: AuthRepository) {
    operator fun invoke(): Flow<Session?> = repository.session
}
