package com.waitlistly.shared.core.platform

actual fun logD(tag: String, message: String) {
    println("D/\$tag: \$message")
}

actual fun logE(tag: String, message: String, throwable: Throwable?) {
    println("E/\$tag: \$message")
    throwable?.printStackTrace()
}
