package com.karimali.movieverse.core.error

class DomainException(
    val error: DomainError,
    cause: Throwable? = null
) : Exception(cause)