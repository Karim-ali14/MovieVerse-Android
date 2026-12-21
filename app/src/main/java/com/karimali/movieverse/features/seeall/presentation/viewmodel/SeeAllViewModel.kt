package com.karimali.movieverse.features.seeall.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.karimali.movieverse.features.movies.domain.entities.Movie
import com.karimali.movieverse.features.movies.domain.entities.MovieCategory
import com.karimali.movieverse.features.seeall.domain.usecases.GetCategoryMoviesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import javax.inject.Inject

@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
@HiltViewModel
class SeeAllViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    getCategoryMovies: GetCategoryMoviesUseCase
) : ViewModel() {

    // جاي من الـ navigation argument باسم "category"
    val category: MovieCategory = checkNotNull(savedStateHandle["category"])

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    val movies: Flow<PagingData<Movie>> = _query
        .map { it.trim() }
        .debounce { if (it.isEmpty()) 0L else DEBOUNCE_MS }   // المسح والبداية فوريين
        .distinctUntilChanged()
        .flatMapLatest { getCategoryMovies(category, it) }
        .cachedIn(viewModelScope)

    fun onQueryChanged(text: String) { _query.value = text }

    private companion object { const val DEBOUNCE_MS = 300L }
}