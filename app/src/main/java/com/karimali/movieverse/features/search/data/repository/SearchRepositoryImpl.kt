package com.karimali.movieverse.features.search.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.karimali.movieverse.features.movies.data.dataSource.remote.MoviesRemoteDataSource
import com.karimali.movieverse.features.movies.domain.entities.Movie
import com.karimali.movieverse.features.search.data.paging.SearchPagingSource
import com.karimali.movieverse.features.search.domain.repository.SearchRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SearchRepositoryImpl @Inject constructor(
    private val remote: MoviesRemoteDataSource
) : SearchRepository {
    override fun searchMovies(query: String): Flow<PagingData<Movie>> = Pager(
        config = pagingConfig,
        pagingSourceFactory = {
            SearchPagingSource(
                query = query,
                remoteDataSource = remote
            )
        }
    ).flow

    private companion object {
        const val PAGE_SIZE = 20
        const val PREFETCH_DISTANCE = 5

        val pagingConfig = PagingConfig(
            pageSize = PAGE_SIZE,
            initialLoadSize = PAGE_SIZE,
            prefetchDistance = PREFETCH_DISTANCE,
            enablePlaceholders = false,
        )
    }
}