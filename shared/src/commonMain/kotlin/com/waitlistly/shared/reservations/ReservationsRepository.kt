package com.waitlistly.shared.reservations

import kotlinx.coroutines.flow.Flow

interface ReservationsRepository {
    val reservations: Flow<List<Reservation>>

    suspend fun refresh(locationId: String)
    suspend fun create(reservation: Reservation)
    suspend fun cancel(id: String)
}

class FakeReservationsRepository : ReservationsRepository {
    private val state = kotlinx.coroutines.flow.MutableStateFlow(sampleReservations())

    override val reservations: Flow<List<Reservation>> = state

    override suspend fun refresh(locationId: String) {
        // No-op for now
    }

    override suspend fun create(reservation: Reservation) {
        state.value = state.value + reservation
    }

    override suspend fun cancel(id: String) {
        state.value = state.value.map {
            if (it.id == id) it.copy(status = ReservationStatus.CANCELLED) else it
        }
    }

    private fun sampleReservations(): List<Reservation> = emptyList()
}
