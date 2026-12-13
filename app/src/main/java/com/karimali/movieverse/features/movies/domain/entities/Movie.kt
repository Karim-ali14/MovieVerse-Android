package com.karimali.movieverse.features.movies.domain.entities

data class Movie(
    val id: Int ,
    val title: String,
    val posterUrl: String? = null,
    val backdropUrl: String? = null,
    val releaseDate: String? = null,
    val rating: Double? = 0.0,
){
    val formattedRating: String
        get() = "%.1f".format(rating ?: 0.0)
}