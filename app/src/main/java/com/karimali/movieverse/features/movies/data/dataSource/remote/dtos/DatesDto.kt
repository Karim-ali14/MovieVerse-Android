package com.karimali.movieverse.features.movies.data.dataSource.remote.dtos

import com.karimali.movieverse.features.movies.domain.entities.Dates

data class DatesDto(
    val maximum: String?,
    val minimum: String?
)

fun DatesDto.toEntity(): Dates =
    Dates(
        maxDate = maximum.orEmpty(),
        minDate = minimum.orEmpty()
    )
