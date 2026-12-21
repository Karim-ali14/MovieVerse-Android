package com.karimali.movieverse.features.seeall.data.di

import com.karimali.movieverse.features.seeall.data.repository.SeeAllRepositoryImpl
import com.karimali.movieverse.features.seeall.domain.repository.SeeAllRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class SeeAllModule {
    @Binds
    abstract fun bindSeeAllRepository(impl: SeeAllRepositoryImpl): SeeAllRepository
}