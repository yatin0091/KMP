package com.waitlistly.shared.queue

import kotlinx.coroutines.flow.Flow

interface QueueRepository {
    val waitlist: Flow<List<WaitlistEntry>>

    suspend fun refresh(locationId: String)
    suspend fun addGuest(locationId: String, name: String, phone: String, partySize: Int)
    suspend fun markNotified(id: String)
    suspend fun markSeated(id: String)
    suspend fun remove(id: String)
}
