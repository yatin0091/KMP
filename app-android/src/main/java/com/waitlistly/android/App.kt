package com.waitlistly.android

import android.app.Application
import com.waitlistly.android.BuildConfig
import com.waitlistly.shared.core.db.DriverFactory
import com.waitlistly.shared.core.di.databaseModule
import com.waitlistly.shared.core.di.envModule
import com.waitlistly.shared.core.di.networkModule
import com.waitlistly.shared.core.di.platformModule
import com.waitlistly.shared.core.di.repoModule
import com.waitlistly.shared.core.env.ApiConfig
import com.waitlistly.shared.core.platform.SecureStore
import com.waitlistly.shared.core.platform.platformInfo
import com.waitlistly.shared.core.env.AppEnvironment
import com.waitlistly.shared.core.platform.AndroidSecureStore
import com.waitlistly.shared.core.db.AndroidDriverFactory
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        val secureStore: SecureStore = AndroidSecureStore(this)
        val driverFactory: DriverFactory = AndroidDriverFactory(this)
        val environment = AppEnvironment(
            api = ApiConfig(
                baseUrl = BuildConfig.API_BASE_URL,
                websocketBase = BuildConfig.WEBSOCKET_BASE,
            ),
        )

        startKoin {
            androidContext(this@App)
            modules(
                platformModule(secureStore, platformInfo(), driverFactory),
                envModule(environment),
                networkModule(),
                databaseModule(),
                repoModule(),
            )
        }
    }
}
