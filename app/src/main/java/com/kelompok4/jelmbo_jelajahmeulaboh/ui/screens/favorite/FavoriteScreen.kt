package com.kelompok4.jelmbo_jelajahmeulaboh.ui.screens.favorite

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.kelompok4.jelmbo_jelajahmeulaboh.R
import com.kelompok4.jelmbo_jelajahmeulaboh.ui.components.DestinationCard
import com.kelompok4.jelmbo_jelajahmeulaboh.ui.components.EmptyState

@Composable
fun FavoriteScreen(
    viewModel: FavoriteViewModel,
    onNavigateToDetail: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    var selectedCategoryFilter by remember { mutableStateOf("Semua") }

    val allFavorites = uiState.favoriteDestinations

    val countAll = allFavorites.size
    val countAlam = allFavorites.count { it.category == "Wisata Alam" }
    val countSejarah = allFavorites.count { it.category == "Situs Sejarah" }
    val countKuliner = allFavorites.count { it.category == "Kuliner Khas" }

    val categoriesWithCount = listOf(
        "Semua" to countAll,
        "Wisata Alam" to countAlam,
        "Situs Sejarah" to countSejarah,
        "Kuliner Khas" to countKuliner
    )

    val filteredFavorites = allFavorites.filter { dest ->
        selectedCategoryFilter == "Semua" || dest.category.equals(selectedCategoryFilter, ignoreCase = true)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = stringResource(id = R.string.favorite_title),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = stringResource(id = R.string.favorite_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Category Filter Chips Row with Item Counts
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(categoriesWithCount) { (categoryName, count) ->
                val selected = selectedCategoryFilter == categoryName
                FilterChip(
                    selected = selected,
                    onClick = { selectedCategoryFilter = categoryName },
                    label = {
                        Text(
                            text = "$categoryName ($count)",
                            style = MaterialTheme.typography.labelMedium
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (filteredFavorites.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                EmptyState(
                    title = stringResource(id = R.string.favorite_empty_title),
                    description = stringResource(id = R.string.favorite_empty_desc),
                    icon = Icons.Outlined.FavoriteBorder
                )
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(bottom = 96.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                items(filteredFavorites, key = { it.id }) { destination ->
                    DestinationCard(
                        destination = destination,
                        isFavorite = true,
                        onFavoriteClick = { viewModel.removeFavorite(destination.id) },
                        onClick = { onNavigateToDetail(destination.id) }
                    )
                }
            }
        }
    }
}
