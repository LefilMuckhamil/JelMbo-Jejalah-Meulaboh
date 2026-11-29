package com.kelompok4.jelmbo_jelajahmeulaboh.domain.model

data class Destination(
    val id: String,
    val name: String,
    val category: String,
    val location: String,
    val address: String,
    val description: String,
    val openingHours: String,
    val latitude: Double,
    val longitude: Double,
    val imageResId: Int = 0
)
