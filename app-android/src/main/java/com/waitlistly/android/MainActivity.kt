package com.waitlistly.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import com.waitlistly.android.ui.WaitlistlyApp
import com.waitlistly.android.ui.theme.WaitlistlyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContent {
            WaitlistlyTheme {
                WaitlistlyApp()
            }
        }
    }
}
