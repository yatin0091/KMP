package com.waitlistly.shared.queue

import kotlin.math.max

class EtaCalculator {
    fun minutesUntilSeated(position: Int, averageTurnMinutes: Int = 7): Int {
        require(position >= 0) { "Position must be >= 0" }
        return max(0, position * averageTurnMinutes)
    }
}
