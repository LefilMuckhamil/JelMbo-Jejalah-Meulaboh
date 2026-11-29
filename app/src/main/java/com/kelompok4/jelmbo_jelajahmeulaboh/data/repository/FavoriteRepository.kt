package com.kelompok4.jelmbo_jelajahmeulaboh.data.repository

import com.kelompok4.jelmbo_jelajahmeulaboh.data.local.FavoriteDao
import com.kelompok4.jelmbo_jelajahmeulaboh.data.local.FavoriteEntity
import kotlinx.coroutines.flow.Flow

class FavoriteRepository(private val favoriteDao: FavoriteDao) {

    fun getAllFavorites(): Flow<List<FavoriteEntity>> {
        return favoriteDao.getAllFavorites()
    }

    fun isFavorite(destinationId: String): Flow<Boolean> {
        return favoriteDao.isFavorite(destinationId)
    }

    suspend fun toggleFavorite(destinationId: String) {
        val existing = favoriteDao.getFavoriteByDestinationId(destinationId)
        if (existing != null) {
            favoriteDao.deleteFavoriteByDestinationId(destinationId)
        } else {
            favoriteDao.insertFavorite(FavoriteEntity(destinationId = destinationId))
        }
    }

    suspend fun addFavorite(destinationId: String) {
        val existing = favoriteDao.getFavoriteByDestinationId(destinationId)
        if (existing == null) {
            favoriteDao.insertFavorite(FavoriteEntity(destinationId = destinationId))
        }
    }

    suspend fun removeFavorite(destinationId: String) {
        favoriteDao.deleteFavoriteByDestinationId(destinationId)
    }
}
