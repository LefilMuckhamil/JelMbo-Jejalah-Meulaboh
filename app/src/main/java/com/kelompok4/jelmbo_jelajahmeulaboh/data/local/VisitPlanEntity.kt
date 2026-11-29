package com.kelompok4.jelmbo_jelajahmeulaboh.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "visit_plans")
data class VisitPlanEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val destinationId: String,
    val visitDate: String,
    val notes: String
)
