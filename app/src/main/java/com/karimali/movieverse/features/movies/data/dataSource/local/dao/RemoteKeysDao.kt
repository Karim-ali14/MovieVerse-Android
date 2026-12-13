package com.karimali.movieverse.features.movies.data.dataSource.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.karimali.movieverse.features.movies.data.dataSource.local.entity.RemoteKeysEntity

@Dao
interface RemoteKeysDao {
    @Query("SELECT * FROM remote_keys WHERE listKey = :listKey")
    suspend fun get(listKey: String): RemoteKeysEntity?

    @Upsert
    suspend fun upsert(key: RemoteKeysEntity)

    @Query("DELETE FROM remote_keys WHERE listKey = :listKey")
    suspend fun clear(listKey: String)
}