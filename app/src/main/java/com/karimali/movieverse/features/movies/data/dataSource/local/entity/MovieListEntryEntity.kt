package com.karimali.movieverse.features.movies.data.dataSource.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "movie_list_entries",
    primaryKeys = ["listKey", "movieId"],
    foreignKeys = [ForeignKey(
        entity = MovieEntity::class,
        parentColumns = ["id"],
        childColumns = ["movieId"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("movieId"), Index("listKey", "position")]
)
data class MovieListEntryEntity(
    val listKey: String,
    val movieId: Int,
    val position: Int
)