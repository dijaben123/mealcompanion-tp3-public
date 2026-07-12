package fr.mbds.dijaben123.mealcompanion.persistence

import fr.mbds.dijaben123.mealcompanion.meals.domain.model.Meal
import kotlinx.coroutines.flow.Flow

// Cas 3 (Single Source of Truth) : le cache Room des recettes par catégorie.
interface MealCacheLocalDataSource {
    fun observeByCategory(category: String): Flow<List<Meal>>
    suspend fun replaceCategory(category: String, meals: List<Meal>)
}
