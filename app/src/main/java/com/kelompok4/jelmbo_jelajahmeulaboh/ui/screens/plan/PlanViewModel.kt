package com.kelompok4.jelmbo_jelajahmeulaboh.ui.screens.plan

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kelompok4.jelmbo_jelajahmeulaboh.data.local.VisitPlanEntity
import com.kelompok4.jelmbo_jelajahmeulaboh.data.repository.DestinationRepository
import com.kelompok4.jelmbo_jelajahmeulaboh.data.repository.PlanRepository
import com.kelompok4.jelmbo_jelajahmeulaboh.domain.model.Destination
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class PlanItem(
    val entity: VisitPlanEntity,
    val destination: Destination?
)

data class PlanUiState(
    val plans: List<PlanItem> = emptyList(),
    val availableDestinations: List<Destination> = emptyList()
)

class PlanViewModel(
    private val destinationRepository: DestinationRepository,
    private val planRepository: PlanRepository
) : ViewModel() {

    val uiState: StateFlow<PlanUiState> = planRepository.getAllPlans()
        .map { planEntities ->
            val allDestinations = destinationRepository.getAllDestinations()
            val planItems = planEntities.map { entity ->
                val dest = allDestinations.find { it.id == entity.destinationId }
                PlanItem(entity = entity, destination = dest)
            }
            PlanUiState(
                plans = planItems,
                availableDestinations = allDestinations
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = PlanUiState()
        )

    fun addPlan(destinationId: String, visitDate: String, notes: String) {
        viewModelScope.launch {
            planRepository.addPlan(destinationId, visitDate, notes)
        }
    }

    fun updatePlan(id: Int, destinationId: String, visitDate: String, notes: String) {
        viewModelScope.launch {
            planRepository.updatePlan(id, destinationId, visitDate, notes)
        }
    }

    fun deletePlan(id: Int) {
        viewModelScope.launch {
            planRepository.deletePlanById(id)
        }
    }
}
