package com.waitlistly.shared.core.network

import com.waitlistly.shared.auth.Session
import com.waitlistly.shared.core.platform.SecureStore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class Authenticator(private val secureStore: SecureStore) {
    private val sessionState = MutableStateFlow<Session?>(null)

    fun sessionFlow(): StateFlow<Session?> = sessionState

    suspend fun persistSession(session: Session?) {
        if (session == null) {
            secureStore.remove(KEY_SESSION_TOKEN)
            sessionState.value = null
        } else {
            secureStore.putString(KEY_SESSION_TOKEN, session.accessToken)
            sessionState.value = session
        }
    }

    companion object {
        private const val KEY_SESSION_TOKEN = "session_token"
    }
}
