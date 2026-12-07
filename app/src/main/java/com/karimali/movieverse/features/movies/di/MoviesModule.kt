package com.karimali.movieverse.features.movies.di

import com.karimali.movieverse.features.movies.data.dataSource.remote.MoviesApiService
import com.karimali.movieverse.features.movies.data.repository.MoviesRepositoryImpl
import com.karimali.movieverse.features.movies.domain.repository.MoviesRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class MoviesModule {

    @Binds
    @Singleton
    abstract fun bindMoviesRepository(impl: MoviesRepositoryImpl): MoviesRepository

    companion object {
        @Provides
        @Singleton
        fun provideMoviesApiService(retrofit: Retrofit): MoviesApiService =
            retrofit.create(MoviesApiService::class.java)
    }
}