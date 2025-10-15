package com.waitlistly.shared.core.platform

class IosSecureStore : SecureStore {
    private val memory = mutableMapOf<String, String>()

    override suspend fun putString(key: String, value: String) {
        memory[key] = value
    }

    override suspend fun getString(key: String): String? = memory[key]

    override suspend fun remove(key: String) {
        memory.remove(key)
    }
}
