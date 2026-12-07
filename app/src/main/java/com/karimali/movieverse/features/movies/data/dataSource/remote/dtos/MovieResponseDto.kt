package com.karimali.movieverse.features.movies.data.dataSource.remote.dtos

import com.karimali.movieverse.features.movies.domain.entities.MoviesResponse

data class MovieResponseDto(
    val dates: DatesDto?,
    val page: Int?,
    val results: List<MovieDto>?,
    val total_pages: Int?,
    val total_results: Int?
)

fun MovieResponseDto.toEntity(): MoviesResponse =
    MoviesResponse(
        page = page ?: 1,
        totalPages = total_pages ?: 1,
        totalResults = total_results ?: 0,
        dates = dates?.toEntity(),
        movies = results?.map { it.toEntity() }.orEmpty()
    )
