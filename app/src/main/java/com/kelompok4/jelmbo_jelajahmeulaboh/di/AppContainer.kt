package com.kelompok4.jelmbo_jelajahmeulaboh.di

import android.content.Context
import com.kelompok4.jelmbo_jelajahmeulaboh.data.local.AppDatabase
import com.kelompok4.jelmbo_jelajahmeulaboh.data.preferences.ThemePreferences
import com.kelompok4.jelmbo_jelajahmeulaboh.data.repository.DestinationRepository
import com.kelompok4.jelmbo_jelajahmeulaboh.data.repository.FavoriteRepository
import com.kelompok4.jelmbo_jelajahmeulaboh.data.repository.PlanRepository

interface AppContainer {
    val destinationRepository: DestinationRepository
    val favoriteRepository: FavoriteRepository
    val planRepository: PlanRepository
    val themePreferences: ThemePreferences
}

class DefaultAppContainer(private val context: Context) : AppContainer {

    private val database: AppDatabase by lazy {
        AppDatabase.getDatabase(context)
    }

    override val destinationRepository: DestinationRepository by lazy {
        DestinationRepository()
    }

    override val favoriteRepository: FavoriteRepository by lazy {
        FavoriteRepository(database.favoriteDao())
    }

    override val planRepository: PlanRepository by lazy {
        PlanRepository(database.visitPlanDao())
    }

    override val themePreferences: ThemePreferences by lazy {
        ThemePreferences(context)
    }
}
