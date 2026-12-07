package com.karimali.movieverse.core.utils

import com.karimali.movieverse.core.network.toDomainException
import kotlinx.coroutines.CancellationException
import retrofit2.HttpException
import java.io.IOException

suspend inline fun <T> safeApiCall(crossinline block : suspend () -> T) = try {
    block()
}catch (e: CancellationException){
    throw e
} catch (e: Exception) {
    throw e.toDomainException()
}
