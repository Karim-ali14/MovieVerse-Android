package com.karimali.movieverse.features.movies.domain.entities

data class MoviesResponse(
    val page: Int,
    val movies: List<Movie>,
    val totalPages: Int,
    val totalResults: Int,
    val dates: Dates?
)
