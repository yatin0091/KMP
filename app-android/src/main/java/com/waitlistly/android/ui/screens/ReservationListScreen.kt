package com.waitlistly.android.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.waitlistly.android.ui.components.EmptyState
import com.waitlistly.shared.reservations.Reservation
import com.waitlistly.shared.reservations.ReservationsRepository
import org.koin.compose.koinInject

@Composable
fun ReservationListScreen() {
    val repository: ReservationsRepository = koinInject()
    val reservations by repository.reservations.collectAsStateWithLifecycle(emptyList())

    if (reservations.isEmpty()) {
        EmptyState("No reservations yet")
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(reservations, key = { it.id }) { reservation ->
                ReservationCard(reservation)
            }
        }
    }
}

@Composable
private fun ReservationCard(reservation: Reservation) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(reservation.name, style = MaterialTheme.typography.titleMedium)
            Text("Party of ${reservation.partySize}")
            Text("Status: ${reservation.status}")
        }
    }
}
