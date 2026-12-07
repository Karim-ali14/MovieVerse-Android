package com.karimali.movieverse.features.movies.data.dataSource.remote

import com.karimali.movieverse.core.network.AppRouter
import com.karimali.movieverse.features.movies.data.dataSource.remote.dtos.MovieResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface MoviesApiService {

    @GET(AppRouter.MOVIES_BY_CATEGORY)
    suspend fun getMovies(
        @Path("category") category: String,
        @Query("page") page: Int
    ): MovieResponseDto

    @GET(AppRouter.SEARCH_MOVIES)
    suspend fun searchMovies(
        @Query("query") query: String,
        @Query("page") page: Int
    ): MovieResponseDto
}