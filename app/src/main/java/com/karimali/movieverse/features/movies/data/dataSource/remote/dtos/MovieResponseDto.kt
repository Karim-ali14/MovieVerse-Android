package com.karimali.movieverse.features.movies.data.dataSource.remote.dtos

import com.google.gson.annotations.SerializedName

data class MovieResponseDto(
    @SerializedName("page") val page: Int?,
    @SerializedName("results") val results: List<MovieDto>?,
    @SerializedName("total_pages") val totalPages: Int?,
    @SerializedName("total_results") val totalResults: Int?,
){
    val hasNext: Boolean
        get() = (page ?: 1) < (totalPages ?: 1)
}