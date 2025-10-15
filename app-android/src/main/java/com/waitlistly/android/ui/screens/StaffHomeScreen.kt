package com.waitlistly.android.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.tab.CurrentTab
import cafe.adriel.voyager.navigator.tab.LocalTabNavigator
import androidx.compose.material3.icons.Icons
import androidx.compose.material3.icons.filled.Event
import androidx.compose.material3.icons.filled.List
import androidx.compose.material3.icons.filled.Settings
import androidx.compose.material3.Icon
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabNavigator
import cafe.adriel.voyager.navigator.tab.TabOptions

class StaffHomeScreen : Screen {
    @Composable
    override fun Content() {
        TabNavigator(WaitlistTab) {
            Scaffold(
                bottomBar = { BottomBar() },
            ) { padding ->
                CurrentTab(modifier = Modifier.padding(padding))
            }
        }
    }
}

private object WaitlistTab : Tab {
    @Composable
    override fun Content() {
        WaitlistScreen()
    }

    override val options: TabOptions
        @Composable
        get() {
            val title = "Waitlist"
            return remember { TabOptions(index = 0u, title = title) }
        }
}

private object ReservationsTab : Tab {
    @Composable
    override fun Content() {
        ReservationListScreen()
    }

    override val options: TabOptions
        @Composable
        get() {
            val title = "Reservations"
            return remember { TabOptions(index = 1u, title = title) }
        }
}

private object SettingsTab : Tab {
    @Composable
    override fun Content() {
        SettingsScreen()
    }

    override val options: TabOptions
        @Composable
        get() {
            val title = "Settings"
            return remember { TabOptions(index = 2u, title = title) }
        }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BottomBar() {
    val tabNavigator = LocalTabNavigator.current
    val tabs = listOf(WaitlistTab, ReservationsTab, SettingsTab)
    NavigationBar {
        tabs.forEach { tab ->
            val selected = tabNavigator.current == tab
            val icon = when (tab) {
                WaitlistTab -> Icons.Default.List
                ReservationsTab -> Icons.Default.Event
                SettingsTab -> Icons.Default.Settings
                else -> Icons.Default.List
            }
            NavigationBarItem(
                selected = selected,
                onClick = { tabNavigator.current = tab },
                label = { Text(tab.options.title) },
                icon = { Icon(icon, contentDescription = tab.options.title) }
            )
        }
    }
}
