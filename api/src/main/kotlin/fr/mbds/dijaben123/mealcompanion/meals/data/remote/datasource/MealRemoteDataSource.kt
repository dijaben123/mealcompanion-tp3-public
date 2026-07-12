package fr.mbds.dijaben123.mealcompanion.meals.data.remote.datasource

import fr.mbds.dijaben123.mealcompanion.core.common.NetworkResult
import fr.mbds.dijaben123.mealcompanion.meals.domain.model.Meal

// Façade publique de :api : elle retourne du domaine (Meal), jamais un DTO.
// :data injecte ce type sans savoir que Retrofit existe derrière.
interface MealRemoteDataSource {
    suspend fun getMealsByCategory(category: String): NetworkResult<List<Meal>>
    suspend fun getMealById(id: String): NetworkResult<Meal>
    suspend fun searchMeals(query: String): NetworkResult<List<Meal>>
    suspend fun getCategories(): NetworkResult<List<String>>
}
