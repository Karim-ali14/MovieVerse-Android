package com.karimali.movieverse.features.home.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.karimali.movieverse.core.error.AppResult
import com.karimali.movieverse.core.presentation.UiState
import com.karimali.movieverse.features.home.domain.usecases.GetHomeDataUseCase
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
    private val getHomeData: GetHomeDataUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<UiState<List<HomeItem>>>(UiState.Loading)
    val state: StateFlow<UiState<List<HomeItem>>> = _state.asStateFlow()

    val scrollState = HomeScrollState()
    private var loadJob: Job? = null

    init { load() }

    fun load() {
        loadJob?.cancel()
        loadJob = viewModelScope.launch {
            _state.value = UiState.Loading
            _state.value = when (val result = getHomeData()) {
                is AppResult.Success -> UiState.Success(result.data.toHomeItems())
                is AppResult.Failure -> UiState.Error(result.error)
            }
        }
    }
}