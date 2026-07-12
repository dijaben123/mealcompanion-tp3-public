package fr.mbds.dijaben123.mealcompanion.meals.ui.detail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun MealDetailRoute(
    onBack: () -> Unit,
    viewModel: MealDetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    MealDetailScreen(
        uiState = uiState,
        onBack = onBack,
        onShare = {},
        onFavoriteToggle = viewModel::toggleFavorite
    )
}
