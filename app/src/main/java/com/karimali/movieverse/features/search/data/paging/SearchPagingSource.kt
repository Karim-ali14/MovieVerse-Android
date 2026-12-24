package com.karimali.movieverse.features.search.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.karimali.movieverse.core.error.DomainException
import com.karimali.movieverse.core.utils.safeApiCall
import com.karimali.movieverse.features.movies.data.constants.MoviePagingConstants.FIRST_PAGE
import com.karimali.movieverse.features.movies.data.dataSource.remote.MoviesRemoteDataSource
import com.karimali.movieverse.features.movies.data.mapper.toDomainList
import com.karimali.movieverse.features.movies.domain.entities.Movie

class SearchPagingSource(
    private val query: String,
    private val remoteDataSource: MoviesRemoteDataSource
) : PagingSource<Int, Movie>() {
    override fun getRefreshKey(state: PagingState<Int, Movie>): Int? =
        state.anchorPosition?.let { position ->
            state.closestPageToPosition(position)?.let {
                it.prevKey?.plus(1) ?: it.nextKey?.minus(1)
            }
        }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Movie> {
        val page = params.key ?: FIRST_PAGE
        return try {
            val response =
                safeApiCall { remoteDataSource.searchMoviesPaged(query = query, page = page) }
            val movies = response.results?.toDomainList().orEmpty()
            LoadResult.Page(
                data = movies,
                prevKey = if (page == FIRST_PAGE) null else page - 1,
                nextKey = if (response.hasNext) page + 1 else null,
            )
        } catch (e: DomainException) {
            LoadResult.Error(e)
        }
    }

}