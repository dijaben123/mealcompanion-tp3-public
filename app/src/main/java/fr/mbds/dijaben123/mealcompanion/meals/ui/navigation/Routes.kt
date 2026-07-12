package fr.mbds.dijaben123.mealcompanion.meals.ui.navigation

import kotlinx.serialization.Serializable

// @Serializable : Compose Navigation 2.8+ sérialise les objets de route pour
// les passer dans le Bundle d'arguments du NavHost.
sealed interface Route {
    @Serializable data object MealList : Route
    @Serializable data class MealDetail(val id: String) : Route
    @Serializable data object Favorites : Route
}
