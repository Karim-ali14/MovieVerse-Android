package com.karimali.movieverse.features.search.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.paging.PagingData
import com.karimali.movieverse.features.movies.domain.entities.Movie
import com.karimali.movieverse.features.search.domain.usecases.FetchSearchUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import javax.inject.Inject

@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchUseCase: FetchSearchUseCase
) : ViewModel() {
    private val _query: MutableStateFlow<String> = MutableStateFlow("")
    val query: StateFlow<String> get() = _query

    val movies: Flow<PagingData<Movie>> = _query
        .map { it.trim() }
        .debounce { DEBOUNCE_MS }
        .distinctUntilChanged()
        .flatMapLatest {
            searchUseCase.invoke(
                query = it
            )
        }

    fun setQuery(newQuery: String) {
        _query.value = newQuery
    }

    companion object {
        private const val DEBOUNCE_MS = 400L
    }
}