package fr.mbds.dijaben123.mealcompanion.meals.domain.repository

import fr.mbds.dijaben123.mealcompanion.core.common.NetworkResult
import fr.mbds.dijaben123.mealcompanion.meals.domain.model.Meal

// Contrat métier : le domain ne connaît que cette interface, jamais son
// implémentation concrète (fake pour les previews/tests, réseau en prod).
interface MealRepository {
    suspend fun getMealsByCategory(category: String): NetworkResult<List<Meal>>
    suspend fun searchMeals(query: String): NetworkResult<List<Meal>>
    suspend fun getCategories(): NetworkResult<List<String>>
    suspend fun getMealById(id: String): NetworkResult<Meal>
}
