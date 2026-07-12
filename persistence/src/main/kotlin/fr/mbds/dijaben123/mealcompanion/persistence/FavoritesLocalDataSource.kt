package fr.mbds.dijaben123.mealcompanion.persistence

import fr.mbds.dijaben123.mealcompanion.meals.domain.model.Meal
import kotlinx.coroutines.flow.Flow

interface FavoritesLocalDataSource {
    fun observeFavorites(): Flow<List<Meal>>
    suspend fun toggleFavorite(meal: Meal)
    suspend fun isFavorite(id: String): Boolean
}
