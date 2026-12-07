package com.karimali.movieverse.features.home.presentation.model

import com.karimali.movieverse.features.movies.domain.entities.Movie
import com.karimali.movieverse.features.movies.domain.entities.MovieCategory

sealed interface HomeItem {
    val id: String

    data class Banner(val movies: List<Movie>) : HomeItem {
        override val id: String = "banner"
    }

    data class Section(
        val category: MovieCategory,
        val movies: List<Movie>
    ) : HomeItem {
        override val id: String get() = category.name
    }
}