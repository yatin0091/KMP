package com.waitlistly.shared.core.realtime

import com.waitlistly.shared.core.env.ApiConfig
import io.ktor.client.HttpClient
import io.ktor.websocket.Frame
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.consumeAsFlow

class WebSocketClient(
    private val client: HttpClient,
    private val config: ApiConfig,
) {
    fun subscribe(locationId: String): Flow<Frame> {
        val channel = Channel<Frame>(Channel.BUFFERED)
        // TODO integrate backend stream when available
        return channel.consumeAsFlow()
    }
}
