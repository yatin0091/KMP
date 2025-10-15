package com.waitlistly.shared.queue

import kotlinx.datetime.Instant
import kotlinx.serialization.Serializable

@Serializable
data class WaitlistEntry(
    val id: String,
    val locationId: String,
    val name: String,
    val phone: String,
    val partySize: Int,
    val status: WaitlistStatus,
    val quotedMinutes: Int,
    val createdAt: Instant,
)

@Serializable
enum class WaitlistStatus { WAITING, NOTIFIED, SEATED, CANCELLED }
