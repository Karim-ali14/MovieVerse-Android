package com.karimali.movieverse.features.movies.data.dataSource.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "remote_keys")
data class RemoteKeysEntity(
    @PrimaryKey val listKey: String,
    val nextPage: Int?,
    val lastUpdated: Long
)