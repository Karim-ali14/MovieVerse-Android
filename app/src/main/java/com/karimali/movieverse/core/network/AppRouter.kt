package com.karimali.movieverse.core.network

object AppRouter {
    const val BASE_URL = "https://api.themoviedb.org/3/"
    const val POSTER_BASE_URL = "https://image.tmdb.org/t/p/w500"
    const val BACKDROP_BASE_URL = "https://image.tmdb.org/t/p/w780"

    const val IMDB_TITLE_URL = "https://www.imdb.com/title/"
    const val MOVIES_BY_CATEGORY = "movie/{category}"
    const val SEARCH_MOVIES = "search/movie"
}