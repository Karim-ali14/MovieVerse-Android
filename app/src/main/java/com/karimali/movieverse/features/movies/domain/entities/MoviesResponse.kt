package com.karimali.movieverse.features.home.domain.entities

data class MoviesResponse(
    val page: Int,
    val movies: List<Movie>,
    val totalPages: Int,
    val totalResults: Int,
    val dates: Dates?
)
