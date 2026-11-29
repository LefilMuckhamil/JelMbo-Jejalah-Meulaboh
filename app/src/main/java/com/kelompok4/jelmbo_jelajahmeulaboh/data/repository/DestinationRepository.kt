package com.kelompok4.jelmbo_jelajahmeulaboh.data.repository

import com.kelompok4.jelmbo_jelajahmeulaboh.data.local.DestinationCatalog
import com.kelompok4.jelmbo_jelajahmeulaboh.domain.model.Destination

class DestinationRepository {

    fun getAllDestinations(): List<Destination> {
        return DestinationCatalog.destinations
    }

    fun getDestinationById(id: String): Destination? {
        return DestinationCatalog.destinations.find { it.id == id }
    }

    fun getCategories(): List<String> {
        return listOf("Semua", "Wisata Alam", "Situs Sejarah", "Kuliner Khas")
    }

    fun searchDestinations(query: String, category: String): List<Destination> {
        return DestinationCatalog.destinations.filter { destination ->
            val matchesQuery = query.isBlank() ||
                    destination.name.contains(query, ignoreCase = true) ||
                    destination.location.contains(query, ignoreCase = true) ||
                    destination.description.contains(query, ignoreCase = true)

            val matchesCategory = category.equals("Semua", ignoreCase = true) ||
                    destination.category.equals(category, ignoreCase = true)

            matchesQuery && matchesCategory
        }
    }
}
