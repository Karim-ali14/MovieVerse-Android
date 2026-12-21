package com.karimali.movieverse.features.seeall.data.paging

import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import com.karimali.movieverse.core.error.DomainException
import com.karimali.movieverse.core.utils.safeApiCall
import com.karimali.movieverse.features.movies.data.constants.MoviePagingConstants.CACHE_TIMEOUT_MS
import com.karimali.movieverse.features.movies.data.constants.MoviePagingConstants.FIRST_PAGE
import com.karimali.movieverse.features.movies.data.dataSource.local.MoviesLocalDataSource
import com.karimali.movieverse.features.movies.data.dataSource.local.entity.MovieEntity
import com.karimali.movieverse.features.movies.data.dataSource.remote.MoviesRemoteDataSource
import com.karimali.movieverse.features.movies.data.mapper.toEntities
import com.karimali.movieverse.features.movies.domain.entities.MovieCategory

@OptIn(ExperimentalPagingApi::class)
class CategoryRemoteMediator(
    private val category: MovieCategory,
    private val remote: MoviesRemoteDataSource,
    private val local: MoviesLocalDataSource
) : RemoteMediator<Int, MovieEntity>() {
    private val listKey = category.name

    override suspend fun initialize(): InitializeAction {
        val lastUpdated = local.remoteKey(listKey)?.lastUpdated
        val fresh = lastUpdated != null &&
                System.currentTimeMillis() - lastUpdated < CACHE_TIMEOUT_MS
        return if (fresh) InitializeAction.SKIP_INITIAL_REFRESH else InitializeAction.LAUNCH_INITIAL_REFRESH
    }

    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, MovieEntity>
    ): MediatorResult {
        val page = when (loadType) {
            LoadType.REFRESH -> FIRST_PAGE
            LoadType.APPEND -> {
                local.remoteKey(listKey)?.nextPage ?: return MediatorResult.Success(
                    endOfPaginationReached = true
                )
            }

            LoadType.PREPEND -> return MediatorResult.Success(endOfPaginationReached = true)
        }

        return try {
            val response = safeApiCall { remote.getMovies(category,page) }
            val entities = response.results.orEmpty().toEntities()
            val nextPage = if (response.hasNext) page + 1 else null

            if (loadType == LoadType.REFRESH) local.replaceList(listKey, entities, nextPage)
            else local.appendToList(listKey, entities, nextPage)

            MediatorResult.Success(endOfPaginationReached = nextPage == null)
        }catch (e: DomainException) {
            MediatorResult.Error(e)
        }
    }

}