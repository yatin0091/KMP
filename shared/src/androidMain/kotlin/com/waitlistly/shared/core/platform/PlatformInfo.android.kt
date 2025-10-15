package com.waitlistly.shared.core.platform

import android.os.Build
import com.waitlistly.shared.BuildConfig

actual fun platformInfo(): PlatformInfo = PlatformInfo(
    platformName = "Android ${Build.VERSION.RELEASE ?: ""}".trim(),
    appVersion = BuildConfig.LIB_VERSION_NAME,
)
