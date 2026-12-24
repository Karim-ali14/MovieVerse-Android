package com.karimali.movieverse.features.search.domain.usecases

import androidx.paging.PagingData
import com.karimali.movieverse.features.movies.domain.entities.Movie
import com.karimali.movieverse.features.search.domain.repository.SearchRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FetchSearchUseCase @Inject constructor(
    private val searchRepository: SearchRepository,
) {

    operator fun invoke(query: String) : Flow<PagingData<Movie>> = searchRepository.searchMovies(query)
}