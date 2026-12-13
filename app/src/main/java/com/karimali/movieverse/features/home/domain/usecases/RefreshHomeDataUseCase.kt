package com.karimali.movieverse.features.home.domain.usecases

import com.karimali.movieverse.core.error.AppResult
import com.karimali.movieverse.core.error.runAppCatching
import com.karimali.movieverse.features.home.domain.repository.HomeRepository
import javax.inject.Inject

class RefreshHomeDataUseCase @Inject constructor(
    private val repository: HomeRepository
) {
    suspend operator fun invoke(): AppResult<Unit> =
        runAppCatching { repository.refreshHome() }
}