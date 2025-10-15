package com.waitlistly.shared.core.db

import android.content.Context
import app.cash.sqldelight.android.AndroidSqliteDriver
import com.waitlistly.shared.core.db.WaitlistlyDb

class AndroidDriverFactory(private val context: Context) : DriverFactory {
    override suspend fun createDriver() = AndroidSqliteDriver(WaitlistlyDb.Schema, context, "waitlistly.db")
}
