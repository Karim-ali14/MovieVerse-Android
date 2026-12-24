package com.karimali.movieverse.features.search.domain.repository

import androidx.paging.PagingData
import com.karimali.movieverse.features.movies.domain.entities.Movie
import kotlinx.coroutines.flow.Flow

interface SearchRepository {
    fun searchMovies(query:String): Flow<PagingData<Movie>>
}