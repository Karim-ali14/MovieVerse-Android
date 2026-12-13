package com.karimali.movieverse.features.home.domain.usecases

import com.karimali.movieverse.features.home.domain.entities.HomeData
import com.karimali.movieverse.features.home.domain.repository.HomeRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveHomeDataUseCase @Inject constructor(
    private val repository: HomeRepository
) {
    operator fun invoke(): Flow<HomeData> = repository.observeHome()
}