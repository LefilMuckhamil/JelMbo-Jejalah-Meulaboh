package com.kelompok4.jelmbo_jelajahmeulaboh.ui.screens.favorite

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kelompok4.jelmbo_jelajahmeulaboh.data.repository.DestinationRepository
import com.kelompok4.jelmbo_jelajahmeulaboh.data.repository.FavoriteRepository
import com.kelompok4.jelmbo_jelajahmeulaboh.domain.model.Destination
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class FavoriteUiState(
    val favoriteDestinations: List<Destination> = emptyList()
)

class FavoriteViewModel(
    private val destinationRepository: DestinationRepository,
    private val favoriteRepository: FavoriteRepository
) : ViewModel() {

    val uiState: StateFlow<FavoriteUiState> = favoriteRepository.getAllFavorites()
        .map { favoriteEntities ->
            val favIds = favoriteEntities.map { it.destinationId }.toSet()
            val destinations = destinationRepository.getAllDestinations()
                .filter { favIds.contains(it.id) }
            FavoriteUiState(favoriteDestinations = destinations)
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = FavoriteUiState()
        )

    fun removeFavorite(destinationId: String) {
        viewModelScope.launch {
            favoriteRepository.removeFavorite(destinationId)
        }
    }
}
