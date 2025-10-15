package com.waitlistly.shared.core.env

data class ApiConfig(
    val baseUrl: String,
    val websocketBase: String,
)

const val DEFAULT_BASE_URL = "http://10.0.2.2:8080/api/v1"
const val DEFAULT_WEBSOCKET_BASE = "ws://10.0.2.2:8080/realtime"

data class AppEnvironment(
    val api: ApiConfig = ApiConfig(
        baseUrl = DEFAULT_BASE_URL,
        websocketBase = DEFAULT_WEBSOCKET_BASE,
    ),
)
