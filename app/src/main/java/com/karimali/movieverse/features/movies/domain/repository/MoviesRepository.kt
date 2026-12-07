package com.karimali.movieverse.features.movies.domain.repository

import androidx.paging.PagingData
import com.karimali.movieverse.features.movies.domain.entities.Movie
import com.karimali.movieverse.features.movies.domain.entities.MovieCategory
import kotlinx.coroutines.flow.Flow

interface MoviesRepository {
    suspend fun getMovies(category: MovieCategory, page: Int): List<Movie>

//    fun getMoviesPaged(category: MovieCategory): Flow<PagingData<Movie>>
//
//    fun searchMoviesPaged(query: String): Flow<PagingData<Movie>>

}