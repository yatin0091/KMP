package com.waitlistly.shared.queue

import app.cash.turbine.test
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

class FakeQueueRepositoryTest {
    private val repository = FakeQueueRepository()

    @Test
    fun `adds guest to waitlist`() = runTest {
        repository.waitlist.test {
            skipItems(1)
            repository.addGuest(FakeQueueRepository.DEFAULT_LOCATION, "Dana", "555", 2)
            val added = awaitItem()
            assertEquals(true, added.any { it.name == "Dana" })
        }
    }
}
