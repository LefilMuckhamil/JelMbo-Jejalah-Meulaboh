package com.kelompok4.jelmbo_jelajahmeulaboh.ui.screens.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kelompok4.jelmbo_jelajahmeulaboh.data.repository.DestinationRepository
import com.kelompok4.jelmbo_jelajahmeulaboh.data.repository.FavoriteRepository
import com.kelompok4.jelmbo_jelajahmeulaboh.data.repository.PlanRepository
import com.kelompok4.jelmbo_jelajahmeulaboh.domain.model.Destination
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class DetailUiState(
    val destination: Destination? = null,
    val isFavorite: Boolean = false,
    val availableDestinations: List<Destination> = emptyList()
)

class DetailViewModel(
    private val destinationRepository: DestinationRepository,
    private val favoriteRepository: FavoriteRepository,
    private val planRepository: PlanRepository
) : ViewModel() {

    private val _destinationId = MutableStateFlow("")

    val uiState: StateFlow<DetailUiState> = combine(
        _destinationId,
        favoriteRepository.getAllFavorites()
    ) { destId, favorites ->
        val dest = destinationRepository.getDestinationById(destId)
        val isFav = favorites.any { it.destinationId == destId }
        val all = destinationRepository.getAllDestinations()
        DetailUiState(
            destination = dest,
            isFavorite = isFav,
            availableDestinations = all
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = DetailUiState()
    )

    fun setDestinationId(id: String) {
        _destinationId.value = id
    }

    fun toggleFavorite() {
        val currentId = _destinationId.value
        if (currentId.isNotEmpty()) {
            viewModelScope.launch {
                favoriteRepository.toggleFavorite(currentId)
            }
        }
    }

    fun addPlan(visitDate: String, notes: String) {
        val currentId = _destinationId.value
        if (currentId.isNotEmpty()) {
            viewModelScope.launch {
                planRepository.addPlan(currentId, visitDate, notes)
            }
        }
    }
}
