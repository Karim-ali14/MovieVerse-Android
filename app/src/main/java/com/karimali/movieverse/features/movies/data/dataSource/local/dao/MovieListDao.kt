package com.karimali.movieverse.features.movies.data.dataSource.local.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.karimali.movieverse.features.movies.data.dataSource.local.entity.MovieEntity
import com.karimali.movieverse.features.movies.data.dataSource.local.entity.MovieListEntryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MovieListDao {

    @Query(
        """
        SELECT m.* FROM movies m
        INNER JOIN movie_list_entries e ON m.id = e.movieId
        WHERE e.listKey = :listKey
        ORDER BY e.position
    """
    )
    fun pagingSource(listKey: String): PagingSource<Int, MovieEntity>

    @Query(
        """
        SELECT m.* FROM movies m
        INNER JOIN movie_list_entries e ON m.id = e.movieId
        WHERE e.listKey = :listKey
        ORDER BY e.position
        LIMIT :limit
    """
    )
    fun observeTop(listKey: String, limit: Int): Flow<List<MovieEntity>>

    @Query(
        """
    SELECT m.* FROM movies m
    INNER JOIN movie_list_entries e ON m.id = e.movieId
    WHERE e.listKey = :listKey AND m.title LIKE '%' || :query || '%' ESCAPE '\'
    ORDER BY e.position
    """
    )
    fun searchPagingSource(listKey: String, query: String): PagingSource<Int, MovieEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEntries(entries: List<MovieListEntryEntity>)

    @Query("DELETE FROM movie_list_entries WHERE listKey = :listKey")
    suspend fun clear(listKey: String)

    @Query("SELECT COALESCE(MAX(position) + 1, 0) FROM movie_list_entries WHERE listKey = :listKey")
    suspend fun nextPosition(listKey: String): Int
}