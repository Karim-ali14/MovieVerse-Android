package com.karimali.movieverse.features.movies.data.dataSource.local

import androidx.paging.PagingSource
import androidx.room.withTransaction
import com.karimali.movieverse.core.database.AppDatabase
import com.karimali.movieverse.features.movies.data.dataSource.local.dao.MovieListDao
import com.karimali.movieverse.features.movies.data.dataSource.local.dao.MoviesDao
import com.karimali.movieverse.features.movies.data.dataSource.local.dao.RemoteKeysDao
import com.karimali.movieverse.features.movies.data.dataSource.local.entity.MovieEntity
import com.karimali.movieverse.features.movies.data.dataSource.local.entity.MovieListEntryEntity
import com.karimali.movieverse.features.movies.data.dataSource.local.entity.RemoteKeysEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class MoviesLocalDataSource @Inject constructor(
    private val db: AppDatabase,
    private val moviesDao: MoviesDao,
    private val listDao: MovieListDao,
    private val keysDao: RemoteKeysDao
) {

    fun observeList(listKey: String, limit: Int): Flow<List<MovieEntity>> =
        listDao.observeTop(listKey, limit)

    fun pagingSource(listKey: String): PagingSource<Int, MovieEntity> =
        listDao.pagingSource(listKey)

    suspend fun remoteKey(listKey: String): RemoteKeysEntity? = keysDao.get(listKey)

    /** يستبدل القايمة بالكامل (refresh). الأفلام نفسها ما بتتمسحش. */
    suspend fun replaceList(listKey: String, movies: List<MovieEntity>, nextPage: Int?) =
        db.withTransaction {
            listDao.clear(listKey)
            keysDao.clear(listKey)
            insert(listKey, movies, nextPage, startPosition = 0)
        }

    /** يضيف صفحة جديدة في آخر القايمة. */
    suspend fun appendToList(listKey: String, movies: List<MovieEntity>, nextPage: Int?) =
        db.withTransaction {
            insert(listKey, movies, nextPage, startPosition = listDao.nextPosition(listKey))
        }

    private suspend fun insert(
        listKey: String, movies: List<MovieEntity>, nextPage: Int?, startPosition: Int
    ) {
        moviesDao.upsert(movies)
        listDao.insertEntries(
            movies.mapIndexed { i, m -> MovieListEntryEntity(listKey, m.id, startPosition + i) }
        )
        keysDao.upsert(RemoteKeysEntity(listKey, nextPage, System.currentTimeMillis()))
    }

    fun searchPagingSource(listKey: String, query: String): PagingSource<Int, MovieEntity> =
        listDao.searchPagingSource(listKey, query.escapeLike())

    // % و _ و \ ليهم معنى خاص في LIKE، فلازم نعطّلهم
    private fun String.escapeLike() = this
        .replace("\\", "\\\\")
        .replace("%", "\\%")
        .replace("_", "\\_")
}