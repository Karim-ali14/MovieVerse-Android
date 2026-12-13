package com.karimali.movieverse.features.home.domain.repository

import com.karimali.movieverse.features.home.domain.entities.HomeData
import kotlinx.coroutines.flow.Flow

interface HomeRepository {
    fun observeHome(): Flow<HomeData>
    suspend fun refreshHome()
}