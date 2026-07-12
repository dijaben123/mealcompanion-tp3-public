package fr.mbds.dijaben123.mealcompanion.meals.ui.list

import fr.mbds.dijaben123.mealcompanion.meals.domain.model.Meal

// sealed interface plutôt qu'un enum ou un data class à flags : chaque cas
// porte des données différentes (message en Error, liste en Success), et le
// `when` exhaustif est vérifié à la compilation.
sealed interface MealListUiState {

    data object Loading : MealListUiState

    data class Success(
        val meals: List<Meal>,
        val categories: List<String>,
        val selectedCategory: String,
        // Cas A (indice bonus) : plutôt qu'un état Refreshing séparé qui dupliquerait
        // l'affichage de la liste + des chips, on garde Success et on ajoute ce flag.
        // La rangée de chips et la dernière liste connue restent visibles pendant le
        // rechargement, seul un indicateur discret apparaît.
        val isRefreshing: Boolean = false
    ) : MealListUiState

    data class Error(val message: String, val cause: String? = null) : MealListUiState
}
