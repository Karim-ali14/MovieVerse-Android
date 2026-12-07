package com.karimali.movieverse.features.home.presentation.mapper

import androidx.annotation.StringRes
import com.karimali.movieverse.R
import com.karimali.movieverse.features.home.domain.entities.HomeData
import com.karimali.movieverse.features.home.presentation.model.HomeItem
import com.karimali.movieverse.features.movies.domain.entities.MovieCategory

fun HomeData.toHomeItems(): List<HomeItem> = listOf(
    HomeItem.Banner(nowPlaying.take(5)),
    HomeItem.Section(MovieCategory.POPULAR, popular),
    HomeItem.Section(MovieCategory.TOP_RATED, topRated),
    HomeItem.Section(MovieCategory.UPCOMING, upcoming),
)

@StringRes
fun MovieCategory.titleRes(): Int = when (this) {
    MovieCategory.NOW_PLAYING -> R.string.home_now_playing
    MovieCategory.POPULAR -> R.string.home_popular
    MovieCategory.TOP_RATED -> R.string.home_top_rated
    MovieCategory.UPCOMING -> R.string.home_upcoming
}