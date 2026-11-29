package com.kelompok4.jelmbo_jelajahmeulaboh.ui

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.kelompok4.jelmbo_jelajahmeulaboh.JelMboApplication
import com.kelompok4.jelmbo_jelajahmeulaboh.ui.screens.detail.DetailViewModel
import com.kelompok4.jelmbo_jelajahmeulaboh.ui.screens.explore.ExploreViewModel
import com.kelompok4.jelmbo_jelajahmeulaboh.ui.screens.favorite.FavoriteViewModel
import com.kelompok4.jelmbo_jelajahmeulaboh.ui.screens.home.HomeViewModel
import com.kelompok4.jelmbo_jelajahmeulaboh.ui.screens.plan.PlanViewModel
import com.kelompok4.jelmbo_jelajahmeulaboh.ui.screens.settings.SettingsViewModel

object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            HomeViewModel(
                destinationRepository = jelMboApplication().container.destinationRepository,
                favoriteRepository = jelMboApplication().container.favoriteRepository
            )
        }
        initializer {
            ExploreViewModel(
                destinationRepository = jelMboApplication().container.destinationRepository,
                favoriteRepository = jelMboApplication().container.favoriteRepository
            )
        }
        initializer {
            FavoriteViewModel(
                destinationRepository = jelMboApplication().container.destinationRepository,
                favoriteRepository = jelMboApplication().container.favoriteRepository
            )
        }
        initializer {
            PlanViewModel(
                destinationRepository = jelMboApplication().container.destinationRepository,
                planRepository = jelMboApplication().container.planRepository
            )
        }
        initializer {
            SettingsViewModel(
                themePreferences = jelMboApplication().container.themePreferences
            )
        }
        initializer {
            DetailViewModel(
                destinationRepository = jelMboApplication().container.destinationRepository,
                favoriteRepository = jelMboApplication().container.favoriteRepository,
                planRepository = jelMboApplication().container.planRepository
            )
        }
    }
}

fun CreationExtras.jelMboApplication(): JelMboApplication =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as JelMboApplication)
