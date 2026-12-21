package com.karimali.movieverse.features.seeall.domain.usecases

import androidx.paging.PagingData
import com.karimali.movieverse.features.movies.domain.entities.Movie
import com.karimali.movieverse.features.movies.domain.entities.MovieCategory
import com.karimali.movieverse.features.seeall.domain.repository.SeeAllRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCategoryMoviesUseCase @Inject constructor(
    private val repository: SeeAllRepository
) {
    operator fun invoke(category: MovieCategory, query: String): Flow<PagingData<Movie>> =
        repository.getMovies(category, query.trim())
}