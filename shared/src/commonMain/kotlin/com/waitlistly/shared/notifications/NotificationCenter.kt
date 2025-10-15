package com.waitlistly.shared.notifications

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow

class NotificationCenter {
    private val events = MutableSharedFlow<String>()

    fun notifications(): Flow<String> = events

    suspend fun emit(message: String) {
        events.emit(message)
    }
}
