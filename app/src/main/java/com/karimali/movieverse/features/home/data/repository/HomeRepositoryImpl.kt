package com.karimali.movieverse.features.home.data.repository

import com.karimali.movieverse.core.utils.safeApiCall
import com.karimali.movieverse.features.home.domain.entities.HomeData
import com.karimali.movieverse.features.home.domain.repository.HomeRepository
import com.karimali.movieverse.features.movies.data.dataSource.local.MoviesLocalDataSource
import com.karimali.movieverse.features.movies.data.dataSource.local.entity.MovieEntity
import com.karimali.movieverse.features.movies.data.dataSource.remote.MoviesRemoteDataSource
import com.karimali.movieverse.features.movies.data.mapper.toDomain
import com.karimali.movieverse.features.movies.data.mapper.toEntities
import com.karimali.movieverse.features.movies.data.mapper.toEntityOrNull
import com.karimali.movieverse.features.movies.domain.entities.Movie
import com.karimali.movieverse.features.movies.domain.entities.MovieCategory
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class HomeRepositoryImpl @Inject constructor(
    private val remote: MoviesRemoteDataSource,
    private val local: MoviesLocalDataSource
) : HomeRepository {

    override fun observeHome(): Flow<HomeData> = combine(
        observe(MovieCategory.NOW_PLAYING),
        observe(MovieCategory.TOP_RATED),
        observe(MovieCategory.UPCOMING),
        observe(MovieCategory.POPULAR),
    ) { nowPlaying, topRated, upcoming, popular ->
        HomeData(nowPlaying, topRated, upcoming, popular)
    }

    override suspend fun refreshHome() {
        val responses = coroutineScope {
            MovieCategory.entries
                .map { category ->
                    async { category to safeApiCall { remote.getMovies(category, FIRST_PAGE) } }
                }
                .awaitAll()
        }
        responses.forEach { (category, response) ->
            local.replaceList(
                listKey = homeKey(category),
                movies = response.results?.toEntities() ?: emptyList(),
                nextPage = null
            )
        }
    }

    private fun observe(category: MovieCategory): Flow<List<Movie>> =
        local.observeList(homeKey(category), SECTION_LIMIT).map { it.toDomain() }

    private fun homeKey(category: MovieCategory) = "home_${category.name}"

    private companion object {
        const val FIRST_PAGE = 1
        const val SECTION_LIMIT = 20
    }
}