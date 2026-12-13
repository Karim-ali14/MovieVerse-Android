package com.karimali.movieverse.features.home.data.di

import com.karimali.movieverse.features.home.data.repository.HomeRepositoryImpl
import com.karimali.movieverse.features.home.domain.repository.HomeRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class HomeModule {
    @Binds
    abstract fun bindHomeRepository(impl: HomeRepositoryImpl): HomeRepository
}