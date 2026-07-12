package fr.mbds.dijaben123.mealcompanion.meals.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.List
import androidx.compose.ui.graphics.vector.ImageVector

sealed interface TopLevelDestination {
    val route: Route
    val label: String
    val icon: ImageVector

    data object MealList : TopLevelDestination {
        override val route: Route = Route.MealList
        override val label: String = "Recettes"
        override val icon: ImageVector = Icons.Default.List
    }

    data object Favorites : TopLevelDestination {
        override val route: Route = Route.Favorites
        override val label: String = "Favoris"
        override val icon: ImageVector = Icons.Default.Favorite
    }

    companion object {
        val entries: List<TopLevelDestination> = listOf(MealList, Favorites)
    }
}
