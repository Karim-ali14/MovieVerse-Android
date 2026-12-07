package com.karimali.movieverse.features.movies.data.dataSource.remote

import com.karimali.movieverse.features.movies.data.dataSource.remote.dtos.MovieResponseDto
import com.karimali.movieverse.features.movies.domain.entities.MovieCategory
import javax.inject.Inject

class MoviesRemoteDataSource @Inject constructor(
    private val api: MoviesApiService
) {
    suspend fun getMovies(category: MovieCategory, page: Int): MovieResponseDto =
        api.getMovies(category.toPath(), page)

    suspend fun searchMoviesPaged(query: String, page: Int): MovieResponseDto =
        api.searchMovies(query, page)

    private fun MovieCategory.toPath(): String = when (this) {
        MovieCategory.NOW_PLAYING -> "now_playing"
        MovieCategory.UPCOMING -> "upcoming"
        MovieCategory.POPULAR -> "popular"
        MovieCategory.TOP_RATED -> "top_rated"
    }
}