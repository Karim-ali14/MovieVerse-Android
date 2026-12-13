package com.karimali.movieverse.features.home.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.karimali.movieverse.core.error.AppResult
import com.karimali.movieverse.core.error.DomainError
import com.karimali.movieverse.core.presentation.UiState
import com.karimali.movieverse.features.home.domain.usecases.ObserveHomeDataUseCase
import com.karimali.movieverse.features.home.domain.usecases.RefreshHomeDataUseCase
import com.karimali.movieverse.features.home.presentation.mapper.toHomeItems
import com.karimali.movieverse.features.home.presentation.model.HomeItem
import com.karimali.movieverse.features.home.presentation.model.HomeScrollState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val observeHomeData: ObserveHomeDataUseCase,
    private val refreshHomeData: RefreshHomeDataUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<UiState<List<HomeItem>>>(UiState.Loading)
    val state: StateFlow<UiState<List<HomeItem>>> = _state.asStateFlow()

    val scrollState = HomeScrollState()
    private var refreshJob: Job? = null

    init {
        observe()
        refresh()
    }

    private fun observe() {
        viewModelScope.launch {
            observeHomeData().collect { data ->
                if (!data.isEmpty) _state.value = UiState.Success(data.toHomeItems())
            }
        }
    }

    fun refresh() {
        refreshJob?.cancel()
        refreshJob = viewModelScope.launch {
            if (_state.value !is UiState.Success) _state.value = UiState.Loading
            val result = refreshHomeData()
            if (result is AppResult.Success && _state.value !is UiState.Success) {
                _state.value = UiState.Error(DomainError.Unknown(null))
            }
            if (result is AppResult.Failure && _state.value !is UiState.Success) {
                _state.value = UiState.Error(result.error)
            }
        }
    }
}