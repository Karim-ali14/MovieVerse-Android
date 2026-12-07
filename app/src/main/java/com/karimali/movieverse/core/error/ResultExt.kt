package com.karimali.movieverse.core.error

import com.karimali.movieverse.core.network.toDomainException
import kotlin.coroutines.cancellation.CancellationException

inline fun <T> runAppCatching(block: () -> T): AppResult<T> = try {
    AppResult.Success(block())
} catch (e: CancellationException) {
    throw e
} catch (e: Exception) {
    AppResult.Failure(e.toDomainException().error)
}