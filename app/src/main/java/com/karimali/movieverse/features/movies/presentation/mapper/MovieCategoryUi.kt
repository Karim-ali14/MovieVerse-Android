package com.karimali.movieverse.features.movies.presentation.mapper

import androidx.annotation.StringRes
import com.karimali.movieverse.R
import com.karimali.movieverse.features.movies.domain.entities.MovieCategory

@StringRes
fun MovieCategory.titleRes(): Int = when (this) {
    MovieCategory.NOW_PLAYING -> R.string.home_now_playing
    MovieCategory.POPULAR -> R.string.home_popular
    MovieCategory.TOP_RATED -> R.string.home_top_rated
    MovieCategory.UPCOMING -> R.string.home_upcoming
}