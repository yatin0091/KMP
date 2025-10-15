package com.waitlistly.shared.core.platform

import android.util.Log

private const val DEFAULT_TAG = "Waitlistly"

actual fun logD(tag: String, message: String) {
    Log.d(tag.ifBlank { DEFAULT_TAG }, message)
}

actual fun logE(tag: String, message: String, throwable: Throwable?) {
    Log.e(tag.ifBlank { DEFAULT_TAG }, message, throwable)
}
