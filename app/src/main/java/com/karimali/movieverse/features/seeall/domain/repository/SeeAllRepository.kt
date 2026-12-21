package com.karimali.movieverse.features.seeall.domain.repository

import androidx.paging.PagingData
import com.karimali.movieverse.features.movies.domain.entities.Movie
import com.karimali.movieverse.features.movies.domain.entities.MovieCategory
import kotlinx.coroutines.flow.Flow

interface SeeAllRepository {
    fun getMovies(category: MovieCategory,query: String) : Flow<PagingData<Movie>>
}