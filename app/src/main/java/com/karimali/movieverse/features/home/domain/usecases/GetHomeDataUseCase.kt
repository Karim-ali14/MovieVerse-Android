package com.karimali.movieverse.features.home.domain.usecases

import com.karimali.movieverse.core.error.AppResult
import com.karimali.movieverse.core.error.runAppCatching
import com.karimali.movieverse.features.home.domain.entities.HomeData
import com.karimali.movieverse.features.movies.domain.entities.MovieCategory
import com.karimali.movieverse.features.movies.domain.repository.MoviesRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import javax.inject.Inject

class GetHomeDataUseCase @Inject constructor(
    private val repository: MoviesRepository
) {
    suspend operator fun invoke(): AppResult<HomeData> = runAppCatching {
        coroutineScope {
            val nowPlaying = async { repository.getMovies(MovieCategory.NOW_PLAYING, FIRST_PAGE) }
            val topRated = async { repository.getMovies(MovieCategory.TOP_RATED, FIRST_PAGE) }
            val upcoming = async { repository.getMovies(MovieCategory.UPCOMING, FIRST_PAGE) }
            val popular = async { repository.getMovies(MovieCategory.POPULAR, FIRST_PAGE) }

            HomeData(
                nowPlaying = nowPlaying.await(),
                topRated = topRated.await(),
                upcoming = upcoming.await(),
                popular = popular.await(),
            )
        }
    }

    private companion object {
        const val FIRST_PAGE = 1
    }
}