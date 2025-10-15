package com.waitlistly.android.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.waitlistly.android.ui.components.PrimaryButton
import com.waitlistly.shared.auth.LogoutUseCase
import com.waitlistly.shared.core.env.AppEnvironment
import kotlinx.coroutines.launch
import org.koin.compose.koinInject

@Composable
fun SettingsScreen() {
    val environment: AppEnvironment = koinInject()
    val logout: LogoutUseCase = koinInject()
    var baseUrl by remember { mutableStateOf(environment.api.baseUrl) }
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
    ) {
        Text("Environment", modifier = Modifier.padding(bottom = 8.dp))
        OutlinedTextField(
            value = baseUrl,
            onValueChange = { baseUrl = it },
            label = { Text("API base URL") },
            modifier = Modifier.fillMaxWidth(),
            enabled = false,
            supportingText = { Text("TODO: Allow updating base URL") },
        )
        Spacer(modifier = Modifier.height(24.dp))
        PrimaryButton(text = "Sign out", modifier = Modifier.fillMaxWidth()) {
            scope.launch { logout() }
        }
    }
}
