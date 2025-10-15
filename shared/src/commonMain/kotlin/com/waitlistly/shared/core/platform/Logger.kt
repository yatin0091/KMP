package com.waitlistly.shared.core.platform

expect fun logD(tag: String, message: String)
expect fun logE(tag: String, message: String, throwable: Throwable? = null)
