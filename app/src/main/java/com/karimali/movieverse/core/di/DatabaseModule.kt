package com.karimali.movieverse.core.di

import android.content.Context
import androidx.room.Room
import com.karimali.movieverse.core.database.AppDatabase
import com.karimali.movieverse.features.movies.data.dataSource.local.dao.MovieListDao
import com.karimali.movieverse.features.movies.data.dataSource.local.dao.MoviesDao
import com.karimali.movieverse.features.movies.data.dataSource.local.dao.RemoteKeysDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, AppDatabase.NAME).build()

    @Provides
    @Singleton
    fun provideMovieDao(db: AppDatabase): MoviesDao = db.moviesDao()

    @Provides
    @Singleton
    fun provideMovieListDao(db: AppDatabase): MovieListDao = db.movieListDao()

    @Provides
    @Singleton
    fun provideRemoteKeysDao(db: AppDatabase): RemoteKeysDao = db.remoteKeysDao()
}