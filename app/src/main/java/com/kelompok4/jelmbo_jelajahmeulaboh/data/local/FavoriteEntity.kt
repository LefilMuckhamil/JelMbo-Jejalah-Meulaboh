package com.kelompok4.jelmbo_jelajahmeulaboh.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class FavoriteEntity(
    @PrimaryKey
    val destinationId: String,
    val addedAt: Long = System.currentTimeMillis()
)
