package fr.mbds.dijaben123.mealcompanion.meals.data.repository

import fr.mbds.dijaben123.mealcompanion.core.common.NetworkResult
import fr.mbds.dijaben123.mealcompanion.meals.domain.model.Meal
import fr.mbds.dijaben123.mealcompanion.meals.domain.repository.MealRepository
import javax.inject.Inject

// Plus utilisée en production depuis le passage au réseau (DefaultMealRepository),
// mais conservée pour les @Preview et les tests unitaires qui n'ont pas besoin
// d'un vrai appel HTTP.
class FakeMealRepository @Inject constructor() : MealRepository {

    private val meals = listOf(
        Meal(id = "1", name = "Margherita Pizza", area = "Italian", category = "Vegetarian"),
        Meal(id = "2", name = "Spaghetti Carbonara", area = "Italian", category = "Pasta"),
        Meal(id = "3", name = "Chicken Tikka Masala", area = "Indian", category = "Main Course"),
        Meal(id = "4", name = "Sushi Rolls", area = "Japanese", category = "Seafood"),
        Meal(id = "5", name = "Tacos al Pastor", area = "Mexican", category = "Street Food"),
        Meal(id = "6", name = "Tiramisu", area = "Italian", category = "Dessert"),
        Meal(id = "7", name = "Couscous Royal", area = "Moroccan", category = "Main Course"),
        Meal(id = "8", name = "Baklava", area = "Turkish", category = "Dessert")
    )

    override suspend fun getMealsByCategory(category: String): NetworkResult<List<Meal>> =
        NetworkResult.Success(meals.filter { it.category == category })

    override suspend fun searchMeals(query: String): NetworkResult<List<Meal>> =
        NetworkResult.Success(meals.filter { it.name.contains(query, ignoreCase = true) })

    override suspend fun getCategories(): NetworkResult<List<String>> =
        NetworkResult.Success(meals.map { it.category }.distinct())

    override suspend fun getMealById(id: String): NetworkResult<Meal> =
        meals.find { it.id == id }
            ?.let { NetworkResult.Success(it) }
            ?: NetworkResult.Error("Recette introuvable")
}
