package com.kelompok4.jelmbo_jelajahmeulaboh.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {
    @Query("SELECT * FROM favorites ORDER BY addedAt DESC")
    fun getAllFavorites(): Flow<List<FavoriteEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE destinationId = :destinationId)")
    fun isFavorite(destinationId: String): Flow<Boolean>

    @Query("SELECT * FROM favorites WHERE destinationId = :destinationId LIMIT 1")
    suspend fun getFavoriteByDestinationId(destinationId: String): FavoriteEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(favorite: FavoriteEntity)

    @Query("DELETE FROM favorites WHERE destinationId = :destinationId")
    suspend fun deleteFavoriteByDestinationId(destinationId: String)
}
