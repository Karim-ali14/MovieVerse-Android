package com.karimali.movieverse.core.ui

import android.content.Context
import com.karimali.movieverse.R
import com.karimali.movieverse.core.error.DomainError
import com.karimali.movieverse.core.error.DomainException

fun Throwable.toDomainError(): DomainError =
    (this as? DomainException)?.error ?: DomainError.Unknown(message)

fun DomainError.asMessage(context: Context): String = when (this) {
    DomainError.NoInternet -> context.getString(R.string.error_no_internet)
    DomainError.Timeout -> context.getString(R.string.error_timeout)
    DomainError.Unauthorized -> context.getString(R.string.error_unauthorized)
    DomainError.NotFound -> context.getString(R.string.error_not_found)
    DomainError.RateLimited -> context.getString(R.string.error_rate_limited)
    is DomainError.Server -> context.getString(R.string.error_server, code)
    is DomainError.Unknown -> context.getString(R.string.error_unknown)
}