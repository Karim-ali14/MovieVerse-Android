package com.karimali.movieverse.features.home.presentation.mapper


import com.karimali.movieverse.features.home.domain.entities.HomeData
import com.karimali.movieverse.features.home.presentation.model.HomeItem
import com.karimali.movieverse.features.movies.domain.entities.MovieCategory

fun HomeData.toHomeItems(): List<HomeItem> = listOf(
    HomeItem.Banner(nowPlaying.take(5)),
    HomeItem.Section(MovieCategory.POPULAR, popular),
    HomeItem.Section(MovieCategory.TOP_RATED, topRated),
    HomeItem.Section(MovieCategory.UPCOMING, upcoming),
)

