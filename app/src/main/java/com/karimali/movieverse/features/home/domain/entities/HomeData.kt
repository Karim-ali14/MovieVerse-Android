package com.karimali.movieverse.features.home.domain.entities

import com.karimali.movieverse.features.movies.domain.entities.Movie

data class HomeData(
    val nowPlaying: List<Movie>,
    val topRated: List<Movie>,
    val upcoming: List<Movie>,
    val popular: List<Movie>,
){
    val isEmpty: Boolean
        get() = nowPlaying.isEmpty() && topRated.isEmpty() && upcoming.isEmpty() && popular.isEmpty()

}