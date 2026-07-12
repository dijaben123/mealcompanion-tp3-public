package fr.mbds.dijaben123.mealcompanion.meals.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navDeepLink
import fr.mbds.dijaben123.mealcompanion.meals.ui.detail.MealDetailRoute
import fr.mbds.dijaben123.mealcompanion.meals.ui.favorites.FavoritesRoute
import fr.mbds.dijaben123.mealcompanion.meals.ui.list.MealListRoute

@Composable
fun MealNavHost(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Route.MealList,
        modifier = modifier
    ) {
        composable<Route.MealList> {
            MealListRoute(
                onMealClick = { id -> navController.navigate(Route.MealDetail(id)) },
                onOpenFavorites = { navController.navigate(Route.Favorites) }
            )
        }

        composable<Route.MealDetail>(
            deepLinks = listOf(navDeepLink { uriPattern = "mealapp://meal/{id}" })
        ) {
            MealDetailRoute(
                onBack = { navController.popBackStack() }
            )
        }

        composable<Route.Favorites> {
            FavoritesRoute(
                onMealClick = { id -> navController.navigate(Route.MealDetail(id)) },
                onBack = { navController.popBackStack() }
            )
        }
    }
}
