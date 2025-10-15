package com.waitlistly.shared.queue

import kotlin.test.Test
import kotlin.test.assertEquals

class EtaCalculatorTest {
    private val calculator = EtaCalculator()

    @Test
    fun `calculates zero for first position`() {
        assertEquals(0, calculator.minutesUntilSeated(0))
    }

    @Test
    fun `calculates expected eta`() {
        assertEquals(21, calculator.minutesUntilSeated(3))
    }
}
