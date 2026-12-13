package com.karimali.movieverse.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.karimali.movieverse.features.movies.data.dataSource.local.dao.MovieListDao
import com.karimali.movieverse.features.movies.data.dataSource.local.dao.MoviesDao
import com.karimali.movieverse.features.movies.data.dataSource.local.dao.RemoteKeysDao
import com.karimali.movieverse.features.movies.data.dataSource.local.entity.MovieEntity
import com.karimali.movieverse.features.movies.data.dataSource.local.entity.MovieListEntryEntity
import com.karimali.movieverse.features.movies.data.dataSource.local.entity.RemoteKeysEntity
import com.karimali.movieverse.features.movies.data.dataSource.local.MoviesTypeConverters

@Database(
    entities = [MovieEntity::class, MovieListEntryEntity::class, RemoteKeysEntity::class],
    version = 1,
    exportSchema = true
)
@TypeConverters(
    MoviesTypeConverters::class
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun moviesDao(): MoviesDao
    abstract fun movieListDao(): MovieListDao
    abstract fun remoteKeysDao(): RemoteKeysDao

    companion object{
        const val NAME = "movieverse.db"
    }
}