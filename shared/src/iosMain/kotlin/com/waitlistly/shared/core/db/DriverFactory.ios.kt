package com.waitlistly.shared.core.db

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import com.waitlistly.shared.core.db.WaitlistlyDb

class IosDriverFactory : DriverFactory {
    override suspend fun createDriver(): SqlDriver = NativeSqliteDriver(WaitlistlyDb.Schema, "waitlistly.db")
}
