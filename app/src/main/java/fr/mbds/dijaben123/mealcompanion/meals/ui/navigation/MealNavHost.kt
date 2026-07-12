package fr.mbds.dijaben123.mealcompanion.meals.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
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
    val currentDestination = navController.currentBackStackEntryAsState().value?.destination

    // La bottom bar n'apparaît que sur les destinations de premier niveau
    // (Recettes / Favoris), pas sur le détail d'une recette.
    val showBottomBar = TopLevelDestination.entries.any { destination ->
        currentDestination?.hierarchy?.any { it.hasRoute(destination.route::class) } == true
    }

    Scaffold(
        modifier = modifier,
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    TopLevelDestination.entries.forEach { destination ->
                        val selected = currentDestination?.hierarchy
                            ?.any { it.hasRoute(destination.route::class) } == true
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(destination.route) {
                                    // Cas 6 : saveState/restoreState préservent l'état de chaque
                                    // onglet (dont le scroll) quand on bascule de l'un à l'autre.
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(destination.icon, contentDescription = destination.label) },
                            label = { Text(destination.label) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Route.MealList,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable<Route.MealList> {
                MealListRoute(
                    onMealClick = { id -> navController.navigate(Route.MealDetail(id)) }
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
                    onMealClick = { id -> navController.navigate(Route.MealDetail(id)) }
                )
            }
        }
    }
}
