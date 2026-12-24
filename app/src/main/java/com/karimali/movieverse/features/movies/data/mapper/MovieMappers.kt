package com.karimali.movieverse.features.movies.data.mapper

import com.karimali.movieverse.core.network.AppRouter
import com.karimali.movieverse.features.movies.data.dataSource.remote.dtos.MovieDto
import com.karimali.movieverse.features.movies.domain.entities.Movie
import com.karimali.movieverse.features.movies.data.dataSource.local.entity.MovieEntity

fun MovieDto.toEntityOrNull(): MovieEntity? {
    val movieId = id ?: return null
    val movieTitle = title?.takeIf { it.isNotBlank() } ?: return null
    return MovieEntity(
        id = movieId,
        title = movieTitle,
        overview = this.overview,
        posterPath = this.posterPath,
        backdropPath = this.backdropPath,
        releaseDate = this.releaseDate,
        voteAverage = this.voteAverage,
        voteCount = this.voteCount,
        genreIds = this.genreIds
    )
}

fun MovieEntity.toDomainList(): Movie {
    return Movie(
        id = this.id,
        title = this.title ?: "Unknown Title",
        posterUrl = this.posterPath?.let { "${AppRouter.POSTER_BASE_URL}$it" },
        releaseDate = this.releaseDate ?: "",
        backdropUrl = backdropPath?.let { AppRouter.BACKDROP_BASE_URL + it },
        rating = voteAverage,
    )
}

fun MovieDto.toDomainOrNull(): Movie? {
    val movieId = id ?: return null
    val movieTitle = title?.takeIf { it.isNotBlank() } ?: return null
    return Movie(
        id = movieId,
        title = movieTitle,
        posterUrl = posterPath?.let { AppRouter.POSTER_BASE_URL + it },
        backdropUrl = backdropPath?.let { AppRouter.BACKDROP_BASE_URL + it },
        releaseDate = releaseDate?.takeIf { it.isNotBlank() },
        rating = voteAverage,
    )
}

fun List<MovieDto>.toEntities(): List<MovieEntity> = mapNotNull { it.toEntityOrNull() }
fun List<MovieDto>.toDomainList(): List<Movie> = mapNotNull { it.toDomainOrNull() }
fun List<MovieEntity>.toDomain(): List<Movie> = map { it.toDomainList() }