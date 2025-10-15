package com.waitlistly.shared.core.db

import app.cash.sqldelight.db.SqlDriver
import com.waitlistly.shared.core.platform.logE
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class DatabaseProvider(private val driverFactory: DriverFactory) {
    private val mutex = Mutex()
    private var driver: SqlDriver? = null

    suspend fun getDriver(): SqlDriver = mutex.withLock {
        driver ?: runCatching { driverFactory.createDriver() }
            .onFailure { logE(TAG, "Failed to create driver", it) }
            .getOrThrow()
            .also { driver = it }
    }

    companion object {
        private const val TAG = "DatabaseProvider"
    }
}
