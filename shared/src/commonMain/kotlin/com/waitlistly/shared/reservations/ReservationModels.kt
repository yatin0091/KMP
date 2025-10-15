package com.waitlistly.shared.reservations

import kotlinx.datetime.Instant
import kotlinx.serialization.Serializable

@Serializable
data class Reservation(
    val id: String,
    val locationId: String,
    val name: String,
    val phone: String,
    val partySize: Int,
    val startTime: Instant,
    val status: ReservationStatus,
)

@Serializable
enum class ReservationStatus { CONFIRMED, CANCELLED, COMPLETED }
