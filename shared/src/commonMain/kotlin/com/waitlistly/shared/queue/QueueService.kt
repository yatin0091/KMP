package com.waitlistly.shared.queue

import com.waitlistly.shared.core.env.ApiConfig
import com.waitlistly.shared.core.network.HttpClientFactory

class QueueService(
    private val clientFactory: HttpClientFactory,
    private val apiConfig: ApiConfig,
) {
    suspend fun fetchQueue(locationId: String): List<WaitlistEntry> {
        // TODO real network call via clientFactory
        return emptyList()
    }
}
