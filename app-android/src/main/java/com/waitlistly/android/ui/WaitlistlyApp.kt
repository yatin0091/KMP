package com.waitlistly.android.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.waitlistly.android.ui.screens.LoginScreen
import com.waitlistly.android.ui.screens.StaffHomeScreen
import com.waitlistly.shared.auth.ObserveSessionUseCase
import org.koin.compose.KoinContext
import org.koin.compose.koinInject
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun WaitlistlyApp() {
    KoinContext {
        val observeSession: ObserveSessionUseCase = koinInject()
        val sessionState = observeSession()
        val session by sessionState.collectAsStateWithLifecycle(initialValue = null)
        Navigator(screen = LoginScreen()) { navigator ->
            LaunchedEffect(session) {
                if (session != null) {
                    navigator.replaceAll(StaffHomeScreen())
                } else {
                    navigator.replaceAll(LoginScreen())
                }
            }

            navigator.currentOrThrow.Content()
        }
    }
}
