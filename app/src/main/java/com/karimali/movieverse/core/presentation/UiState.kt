package com.karimali.movieverse.core.presentation

import com.karimali.movieverse.core.error.DomainError

sealed class UiState<out T> {
    object Initial : UiState<Nothing>()
    object Loading: UiState<Nothing>()
    data class Success<T>(val data:T) : UiState<T>()
    data class Error(val error: DomainError) : UiState<Nothing>()
}