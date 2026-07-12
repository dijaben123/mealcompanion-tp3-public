package fr.mbds.dijaben123.mealcompanion.meals.ui.detail

import fr.mbds.dijaben123.mealcompanion.meals.domain.model.Meal

sealed interface MealDetailUiState {

    data object Loading : MealDetailUiState

    data class Success(
        val meal: Meal,
        val isFavorite: Boolean = false
    ) : MealDetailUiState

    data class Error(val message: String) : MealDetailUiState
}
