package com.waitlistly.shared.queue

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.datetime.Clock
import kotlinx.datetime.Instant
import kotlin.random.Random
import kotlin.time.Duration.Companion.minutes

class FakeQueueRepository : QueueRepository {
    private val entries = MutableStateFlow(sampleEntries())

    override val waitlist: Flow<List<WaitlistEntry>> = entries.asStateFlow()

    override suspend fun refresh(locationId: String) {
        // No-op for fakes
    }

    override suspend fun addGuest(locationId: String, name: String, phone: String, partySize: Int) {
        val newEntry = WaitlistEntry(
            id = Random.nextLong().toString(),
            locationId = locationId,
            name = name,
            phone = phone,
            partySize = partySize,
            status = WaitlistStatus.WAITING,
            quotedMinutes = 15 + partySize,
            createdAt = Clock.System.now(),
        )
        entries.value = entries.value + newEntry
    }

    override suspend fun markNotified(id: String) {
        updateStatus(id, WaitlistStatus.NOTIFIED)
    }

    override suspend fun markSeated(id: String) {
        updateStatus(id, WaitlistStatus.SEATED)
    }

    override suspend fun remove(id: String) {
        entries.value = entries.value.filterNot { it.id == id }
    }

    private fun updateStatus(id: String, status: WaitlistStatus) {
        entries.value = entries.value.map {
            if (it.id == id) it.copy(status = status) else it
        }
    }

    private fun sampleEntries(): List<WaitlistEntry> {
        val now = Clock.System.now()
        return listOf(
            sampleEntry("a1", "Alice", 2, now - 5.minutes),
            sampleEntry("b2", "Bob", 4, now - 12.minutes),
            sampleEntry("c3", "Charlie", 3, now - 20.minutes),
        )
    }

    private fun sampleEntry(idSuffix: String, name: String, party: Int, createdAt: Instant): WaitlistEntry {
        return WaitlistEntry(
            id = "seed-$idSuffix",
            locationId = DEFAULT_LOCATION,
            name = name,
            phone = "555-010$idSuffix",
            partySize = party,
            status = WaitlistStatus.WAITING,
            quotedMinutes = 20,
            createdAt = createdAt,
        )
    }

    companion object {
        const val DEFAULT_LOCATION = "default-location"
    }
}
