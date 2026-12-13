package com.karimali.movieverse.features.movies.data.dataSource.local.dao

import androidx.room.Dao
import androidx.room.Upsert
import com.karimali.movieverse.features.movies.data.dataSource.local.entity.MovieEntity

@Dao
interface MoviesDao {
    @Upsert
    suspend fun upsert(movies: List<MovieEntity>)
}