package com.waitlistly.shared.testing

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers

object TestDispatchers {
    val io: CoroutineDispatcher = Dispatchers.Default
}
