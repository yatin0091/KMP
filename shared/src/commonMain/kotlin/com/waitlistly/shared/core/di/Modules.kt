package com.waitlistly.shared.core.di

import com.waitlistly.shared.auth.AuthRepository
import com.waitlistly.shared.auth.FakeAuthRepository
import com.waitlistly.shared.auth.LoginUseCase
import com.waitlistly.shared.auth.LogoutUseCase
import com.waitlistly.shared.auth.ObserveSessionUseCase
import com.waitlistly.shared.core.db.DatabaseProvider
import com.waitlistly.shared.core.env.AppEnvironment
import com.waitlistly.shared.core.network.Authenticator
import com.waitlistly.shared.core.network.HttpClientFactory
import com.waitlistly.shared.core.platform.PlatformInfo
import com.waitlistly.shared.core.platform.SecureStore
import com.waitlistly.shared.queue.AddGuestUseCase
import com.waitlistly.shared.queue.EtaCalculator
import com.waitlistly.shared.queue.FakeQueueRepository
import com.waitlistly.shared.queue.MarkNotifiedUseCase
import com.waitlistly.shared.queue.MarkSeatedUseCase
import com.waitlistly.shared.queue.ObserveWaitlistUseCase
import com.waitlistly.shared.queue.QueueRepository
import com.waitlistly.shared.queue.RemoveGuestUseCase
import com.waitlistly.shared.reservations.FakeReservationsRepository
import com.waitlistly.shared.reservations.ReservationsRepository
import org.koin.core.module.Module
import org.koin.dsl.module

fun platformModule(
    secureStore: SecureStore,
    platformInfo: PlatformInfo,
    driverFactory: com.waitlistly.shared.core.db.DriverFactory,
): Module = module {
    single<SecureStore> { secureStore }
    single { platformInfo }
    single<com.waitlistly.shared.core.db.DriverFactory> { driverFactory }
}

fun envModule(environment: AppEnvironment = AppEnvironment()): Module = module {
    single { environment }
    single { environment.api }
}

fun networkModule(): Module = module {
    single { Authenticator(get()) }
    single { HttpClientFactory(get(), get()) }
}

fun databaseModule(): Module = module {
    single { DatabaseProvider(get()) }
}

fun repoModule(): Module = module {
    single<AuthRepository> { FakeAuthRepository() }
    single<QueueRepository> { FakeQueueRepository() }
    single<ReservationsRepository> { FakeReservationsRepository() }

    single { LoginUseCase(get()) }
    single { LogoutUseCase(get()) }
    single { ObserveSessionUseCase(get()) }

    single { ObserveWaitlistUseCase(get()) }
    single { AddGuestUseCase(get()) }
    single { MarkNotifiedUseCase(get()) }
    single { MarkSeatedUseCase(get()) }
    single { RemoveGuestUseCase(get()) }
    single { EtaCalculator() }
}
