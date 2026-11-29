package com.kelompok4.jelmbo_jelajahmeulaboh.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface VisitPlanDao {
    @Query("SELECT * FROM visit_plans ORDER BY id DESC")
    fun getAllPlans(): Flow<List<VisitPlanEntity>>

    @Query("SELECT * FROM visit_plans WHERE id = :id LIMIT 1")
    suspend fun getPlanById(id: Int): VisitPlanEntity?

    @Query("SELECT * FROM visit_plans WHERE destinationId = :destinationId")
    fun getPlansForDestination(destinationId: String): Flow<List<VisitPlanEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlan(plan: VisitPlanEntity)

    @Update
    suspend fun updatePlan(plan: VisitPlanEntity)

    @Delete
    suspend fun deletePlan(plan: VisitPlanEntity)

    @Query("DELETE FROM visit_plans WHERE id = :id")
    suspend fun deletePlanById(id: Int)
}
