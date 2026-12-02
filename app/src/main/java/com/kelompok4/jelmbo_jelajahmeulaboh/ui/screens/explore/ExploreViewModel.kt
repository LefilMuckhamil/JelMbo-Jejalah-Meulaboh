package com.kelompok4.jelmbo_jelajahmeulaboh.ui.screens.explore

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kelompok4.jelmbo_jelajahmeulaboh.data.repository.DestinationRepository
import com.kelompok4.jelmbo_jelajahmeulaboh.data.repository.FavoriteRepository
import com.kelompok4.jelmbo_jelajahmeulaboh.domain.model.Destination
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class ExploreUiState(
    val searchQuery: String = "",
    val selectedCategory: String = "Semua",
    val categories: List<String> = emptyList(),
    val destinations: List<Destination> = emptyList(),
    val favoriteDestinationIds: Set<String> = emptySet()
)

class ExploreViewModel(
    private val destinationRepository: DestinationRepository,
    private val favoriteRepository: FavoriteRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    private val _selectedCategory = MutableStateFlow("Semua")

    val uiState: StateFlow<ExploreUiState> = combine(
        _searchQuery,
        _selectedCategory,
        favoriteRepository.getAllFavorites()
    ) { query, category, favorites ->
        val favoriteIds = favorites.map { it.destinationId }.toSet()
        val filtered = destinationRepository.searchDestinations(query, category)
        val categories = destinationRepository.getCategories()

        ExploreUiState(
            searchQuery = query,
            selectedCategory = category,
            categories = categories,
            destinations = filtered,
            favoriteDestinationIds = favoriteIds
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Eagerly,
        initialValue = ExploreUiState(
            categories = destinationRepository.getCategories(),
            destinations = destinationRepository.getAllDestinations()
        )
    )

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun onCategorySelect(category: String) {
        _selectedCategory.value = category
    }

    fun toggleFavorite(destinationId: String) {
        viewModelScope.launch {
            favoriteRepository.toggleFavorite(destinationId)
        }
    }
}
