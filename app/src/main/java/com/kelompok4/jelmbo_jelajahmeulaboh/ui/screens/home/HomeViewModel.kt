package com.kelompok4.jelmbo_jelajahmeulaboh.ui.screens.home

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

data class HomeUiState(
    val searchQuery: String = "",
    val selectedCategory: String = "Semua",
    val categories: List<String> = emptyList(),
    val popularDestinations: List<Destination> = emptyList(),
    val filteredDestinations: List<Destination> = emptyList(),
    val favoriteDestinationIds: Set<String> = emptySet()
)

class HomeViewModel(
    private val destinationRepository: DestinationRepository,
    private val favoriteRepository: FavoriteRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    private val _selectedCategory = MutableStateFlow("Semua")

    private fun getDiversePopularDestinations(): List<Destination> {
        val all = destinationRepository.getAllDestinations()
        val alam = all.filter { it.category == "Wisata Alam" }.take(2)
        val sejarah = all.filter { it.category == "Situs Sejarah" }.take(2)
        val kuliner = all.filter { it.category == "Kuliner Khas" }.take(2)
        return listOf(alam, sejarah, kuliner).flatten()
    }

    val uiState: StateFlow<HomeUiState> = combine(
        _searchQuery,
        _selectedCategory,
        favoriteRepository.getAllFavorites()
    ) { query, category, favorites ->
        val favoriteIds = favorites.map { it.destinationId }.toSet()
        val filtered = destinationRepository.searchDestinations(query, category)
        val categories = destinationRepository.getCategories()
        val popular = getDiversePopularDestinations()

        HomeUiState(
            searchQuery = query,
            selectedCategory = category,
            categories = categories,
            popularDestinations = popular,
            filteredDestinations = filtered,
            favoriteDestinationIds = favoriteIds
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Eagerly,
        initialValue = HomeUiState(
            categories = destinationRepository.getCategories(),
            popularDestinations = getDiversePopularDestinations(),
            filteredDestinations = destinationRepository.getAllDestinations()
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
