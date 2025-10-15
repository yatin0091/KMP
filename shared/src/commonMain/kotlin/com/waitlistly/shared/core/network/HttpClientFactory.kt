package com.waitlistly.shared.core.network

import com.waitlistly.shared.core.env.ApiConfig
import com.waitlistly.shared.core.platform.SecureStore
import com.waitlistly.shared.core.platform.logD
import io.ktor.client.HttpClient
import io.ktor.client.HttpClientConfig
import io.ktor.client.plugins.ContentNegotiation
import io.ktor.client.plugins.HttpSend
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.providers.BearerTokens
import io.ktor.client.plugins.auth.providers.bearer
import io.ktor.client.plugins.contentnegotiation.json
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.URLBuilder
import io.ktor.http.takeFrom
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.serialization.json.Json

private const val TAG = "HttpClientFactory"

class HttpClientFactory(
    private val secureStore: SecureStore,
    private val apiConfig: ApiConfig,
    private val engineConfigurator: HttpClientConfig<*>.() -> Unit = {},
) {
    private val mutex = Mutex()
    private var tokenCache: BearerTokens? = null

    suspend fun create(): HttpClient = HttpClient {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true; coerceInputValues = true })
        }
        install(Logging) {
            logger = object : Logger {
                override fun log(message: String) {
                    logD(TAG, message)
                }
            }
            level = LogLevel.INFO
        }
        install(Auth) {
            bearer {
                loadTokens {
                    mutex.withLock {
                        tokenCache ?: secureStore.getString(KEY_TOKEN)?.let {
                            BearerTokens(it, it).also { cached -> tokenCache = cached }
                        }
                    }
                }
                sendWithoutRequest { request ->
                    request.url.host == URLBuilder(apiConfig.baseUrl).host
                }
            }
        }
        install(HttpSend) {
            intercept { request ->
                request.url.takeFrom(apiConfig.baseUrl)
                execute(request)
            }
        }
        defaultRequest {
            url.takeFrom(apiConfig.baseUrl)
        }
        engineConfigurator()
    }

    suspend fun updateToken(token: String?) {
        mutex.withLock {
            if (token == null) {
                secureStore.remove(KEY_TOKEN)
                tokenCache = null
            } else {
                secureStore.putString(KEY_TOKEN, token)
                tokenCache = BearerTokens(token, token)
            }
        }
    }

    companion object {
        private const val KEY_TOKEN = "auth_token"
    }
}
