package com.karimali.movieverse.features.seeall.data.repository

import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.karimali.movieverse.features.movies.data.dataSource.local.MoviesLocalDataSource
import com.karimali.movieverse.features.movies.data.dataSource.remote.MoviesRemoteDataSource
import com.karimali.movieverse.features.movies.data.mapper.toDomainList
import com.karimali.movieverse.features.movies.domain.entities.Movie
import com.karimali.movieverse.features.movies.domain.entities.MovieCategory
import com.karimali.movieverse.features.seeall.data.paging.CategoryRemoteMediator
import com.karimali.movieverse.features.seeall.domain.repository.SeeAllRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class SeeAllRepositoryImpl @Inject constructor(
    private val remote: MoviesRemoteDataSource,
    private val local: MoviesLocalDataSource
) : SeeAllRepository {

    @OptIn(ExperimentalPagingApi::class)
    override fun getMovies(category: MovieCategory, query: String): Flow<PagingData<Movie>> {
        val isSearching = query.isNotEmpty()
        return Pager(
            config = pagingConfig,
            remoteMediator = if (isSearching) null
            else CategoryRemoteMediator(category, remote, local),
            pagingSourceFactory = {
                if (isSearching) local.searchPagingSource(category.name, query)
                else local.pagingSource(category.name)
            }
        ).flow.map { pagingData -> pagingData.map { entity -> entity.toDomainList() } }
    }

    private companion object {
        const val PAGE_SIZE = 20
        const val PREFETCH_DISTANCE = 5

        val pagingConfig = PagingConfig(
            pageSize = PAGE_SIZE,
            initialLoadSize = PAGE_SIZE,
            prefetchDistance =  PREFETCH_DISTANCE,
            enablePlaceholders = false,
        )
    }
}