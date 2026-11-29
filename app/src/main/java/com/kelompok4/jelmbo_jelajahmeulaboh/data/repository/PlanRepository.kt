package com.kelompok4.jelmbo_jelajahmeulaboh.data.repository

import com.kelompok4.jelmbo_jelajahmeulaboh.data.local.VisitPlanDao
import com.kelompok4.jelmbo_jelajahmeulaboh.data.local.VisitPlanEntity
import kotlinx.coroutines.flow.Flow

class PlanRepository(private val visitPlanDao: VisitPlanDao) {

    fun getAllPlans(): Flow<List<VisitPlanEntity>> {
        return visitPlanDao.getAllPlans()
    }

    suspend fun getPlanById(id: Int): VisitPlanEntity? {
        return visitPlanDao.getPlanById(id)
    }

    suspend fun addPlan(destinationId: String, visitDate: String, notes: String) {
        val plan = VisitPlanEntity(
            destinationId = destinationId,
            visitDate = visitDate,
            notes = notes
        )
        visitPlanDao.insertPlan(plan)
    }

    suspend fun updatePlan(id: Int, destinationId: String, visitDate: String, notes: String) {
        val plan = VisitPlanEntity(
            id = id,
            destinationId = destinationId,
            visitDate = visitDate,
            notes = notes
        )
        visitPlanDao.updatePlan(plan)
    }

    suspend fun deletePlanById(id: Int) {
        visitPlanDao.deletePlanById(id)
    }
}
