package fr.mbds.dijaben123.mealcompanion.meals.domain.repository

import fr.mbds.dijaben123.mealcompanion.core.common.NetworkResult
import fr.mbds.dijaben123.mealcompanion.meals.domain.model.Meal
import kotlinx.coroutines.flow.Flow

// Contrat métier : le domain ne connaît que cette interface, jamais son
// implémentation concrète (fake pour les previews/tests, réseau + Room en prod).
interface MealRepository {
    suspend fun searchMeals(query: String): NetworkResult<List<Meal>>
    suspend fun getCategories(): NetworkResult<List<String>>
    suspend fun getMealById(id: String): NetworkResult<Meal>

    // Cas 3 (Single Source of Truth) : Room est la seule source observée par
    // l'UI, le réseau ne fait qu'alimenter le cache en tâche de fond.
    fun observeMealsByCategory(category: String): Flow<List<Meal>>

    // Émis quand un refresh réseau en tâche de fond échoue (ex. mode avion) :
    // l'UI garde la dernière liste connue et affiche juste un avertissement.
    val syncErrors: Flow<String>

    // Cas 1 (Favoris)
    fun observeFavorites(): Flow<List<Meal>>
    suspend fun toggleFavorite(meal: Meal)
    suspend fun isFavorite(id: String): Boolean

    // Cas 2 (DataStore : dernière catégorie consultée)
    val lastCategory: Flow<String?>
    suspend fun setLastCategory(category: String)
}
