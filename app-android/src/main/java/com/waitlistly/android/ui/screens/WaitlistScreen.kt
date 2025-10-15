package com.waitlistly.android.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.icons.Icons
import androidx.compose.material3.icons.filled.Add
import androidx.compose.material3.icons.filled.Check
import androidx.compose.material3.icons.filled.Delete
import androidx.compose.material3.icons.filled.Notifications
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.waitlistly.android.ui.components.EmptyState
import com.waitlistly.shared.queue.AddGuestUseCase
import com.waitlistly.shared.queue.FakeQueueRepository
import com.waitlistly.shared.queue.MarkNotifiedUseCase
import com.waitlistly.shared.queue.MarkSeatedUseCase
import com.waitlistly.shared.queue.ObserveWaitlistUseCase
import com.waitlistly.shared.queue.RemoveGuestUseCase
import com.waitlistly.shared.queue.WaitlistEntry
import com.waitlistly.shared.queue.WaitlistStatus
import kotlinx.coroutines.launch
import org.koin.compose.koinInject

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WaitlistScreen() {
    val observeWaitlist: ObserveWaitlistUseCase = koinInject()
    val addGuest: AddGuestUseCase = koinInject()
    val markNotified: MarkNotifiedUseCase = koinInject()
    val markSeated: MarkSeatedUseCase = koinInject()
    val removeGuest: RemoveGuestUseCase = koinInject()
    val waitlist by observeWaitlist().collectAsStateWithLifecycle(emptyList())
    var showAddDialog by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add guest")
            }
        },
    ) { padding ->
        Box(modifier = Modifier
            .padding(padding)
            .fillMaxSize()) {
            if (waitlist.isEmpty()) {
                EmptyState("No guests waiting")
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
                ) {
                    items(waitlist, key = { it.id }) { entry ->
                        WaitlistCard(
                            entry = entry,
                            onNotify = { scope.launch { markNotified(entry.id) } },
                            onSeat = { scope.launch { markSeated(entry.id) } },
                            onRemove = { scope.launch { removeGuest(entry.id) } },
                        )
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        AddGuestDialog(
            onDismiss = { showAddDialog = false },
            onAdd = { name, phone, partySize ->
                scope.launch {
                    addGuest(FakeQueueRepository.DEFAULT_LOCATION, name, phone, partySize)
                    showAddDialog = false
                }
            },
        )
    }
}

@Composable
private fun WaitlistCard(
    entry: WaitlistEntry,
    onNotify: () -> Unit,
    onSeat: () -> Unit,
    onRemove: () -> Unit,
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(entry.name, style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(4.dp))
            Text("Party of ${entry.partySize}")
            Text("Status: ${entry.status}")
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    IconButton(onClick = onNotify, enabled = entry.status == WaitlistStatus.WAITING) {
                        Icon(Icons.Default.Notifications, contentDescription = "Notify")
                    }
                    IconButton(onClick = onSeat, enabled = entry.status != WaitlistStatus.SEATED) {
                        Icon(Icons.Default.Check, contentDescription = "Seat")
                    }
                }
                IconButton(onClick = onRemove) {
                    Icon(Icons.Default.Delete, contentDescription = "Remove")
                }
            }
        }
    }
}

@Composable
private fun AddGuestDialog(onDismiss: () -> Unit, onAdd: (String, String, Int) -> Unit) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var partySize by remember { mutableStateOf("2") }
    var error by remember { mutableStateOf<String?>(null) }

    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = {
                error = null
                val party = partySize.toIntOrNull()
                if (name.isBlank() || party == null || party <= 0) {
                    error = "Provide guest name and party size"
                    return@TextButton
                }
                onAdd(name.trim(), phone.trim(), party)
            }) {
                Text("Add")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        },
        title = { Text("Add guest") },
        text = {
            Column {
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") })
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone") })
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = partySize,
                    onValueChange = { partySize = it.filter { char -> char.isDigit() } },
                    label = { Text("Party size") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                )
                error?.let {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(it, color = MaterialTheme.colorScheme.error)
                }
            }
        },
    )
}
