package com.waitlistly.shared.core.util

sealed class AppResult<out T> {
    data class Success<T>(val data: T) : AppResult<T>()
    data class Error(val throwable: Throwable) : AppResult<Nothing>()

    val isSuccess: Boolean get() = this is Success
}

inline fun <T> AppResult<T>.getOrNull(): T? = (this as? AppResult.Success)?.data
inline fun <T> AppResult<T>.onSuccess(block: (T) -> Unit): AppResult<T> = apply {
    if (this is AppResult.Success) block(data)
}
inline fun <T> AppResult<T>.onError(block: (Throwable) -> Unit): AppResult<T> = apply {
    if (this is AppResult.Error) block(throwable)
}

inline fun <T> runResult(block: () -> T): AppResult<T> = try {
    AppResult.Success(block())
} catch (t: Throwable) {
    AppResult.Error(t)
}
