package fr.mbds.dijaben123.mealcompanion.meals.ui.favorites

import fr.mbds.dijaben123.mealcompanion.meals.domain.model.Meal

sealed interface FavoritesUiState {
    data object Loading : FavoritesUiState
    data class Success(val meals: List<Meal>) : FavoritesUiState
}
