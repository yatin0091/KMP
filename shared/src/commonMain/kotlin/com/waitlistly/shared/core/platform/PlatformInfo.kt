package com.waitlistly.shared.core.platform

data class PlatformInfo(
    val platformName: String,
    val appVersion: String,
)

expect fun platformInfo(): PlatformInfo
