package com.karimali.movieverse.features.movies.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.karimali.movieverse.core.utils.safeApiCall
import com.karimali.movieverse.features.movies.data.dataSource.remote.MoviesRemoteDataSource
import com.karimali.movieverse.features.movies.data.dataSource.remote.dtos.toEntity
import com.karimali.movieverse.features.movies.domain.entities.Movie
import com.karimali.movieverse.features.movies.domain.entities.MovieCategory
import com.karimali.movieverse.features.movies.domain.repository.MoviesRepository
import javax.inject.Inject

class MoviesRepositoryImpl @Inject constructor(
    private val remoteDataSource: MoviesRemoteDataSource
) : MoviesRepository {

    override suspend fun getMovies(category: MovieCategory, page: Int): List<Movie> =
        safeApiCall { remoteDataSource.getMovies(category, page).toEntity().movies }

//    override fun getMoviesPaged(category: MovieCategory): Flow<PagingData<Movie>> = Pager(
//        category = pagingConfig,
//        pagingSourceFactory = {  }
//    ).flow
//
//    override fun searchMoviesPaged(query: String): Flow<PagingData<Movie>> {
//        TODO("Not yet implemented")
//    }

//    private companion object {
//        const val PAGE_SIZE = 20
//
//        val pagingConfig = PagingConfig(
//            pageSize = PAGE_SIZE,
//            initialLoadSize = PAGE_SIZE,
//            prefetchDistance =  2,
//            enablePlaceholders = false,
//        )
//    }
}