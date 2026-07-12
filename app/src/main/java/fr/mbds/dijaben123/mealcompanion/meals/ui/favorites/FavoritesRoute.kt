package fr.mbds.dijaben123.mealcompanion.meals.ui.favorites

import androidx.compose.runtime.Composable

// onMealClick n'est pas encore utilisé (pas de liste réelle avant le Cas 1
// de la Partie 3) mais fait déjà partie de la signature attendue par le NavHost.
@Composable
fun FavoritesRoute(
    onMealClick: (String) -> Unit,
    onBack: () -> Unit
) {
    FavoritesScreen(onBack = onBack)
}
