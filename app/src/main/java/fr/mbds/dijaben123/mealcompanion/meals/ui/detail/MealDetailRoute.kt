package fr.mbds.dijaben123.mealcompanion.meals.ui.detail

import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun MealDetailRoute(
    onBack: () -> Unit,
    viewModel: MealDetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    MealDetailScreen(
        uiState = uiState,
        onBack = onBack,
        onShare = { meal ->
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "Découvrez la recette ${meal.name} : mealapp://meal/${meal.id}")
            }
            context.startActivity(Intent.createChooser(intent, "Partager la recette"))
        },
        onFavoriteToggle = viewModel::toggleFavorite
    )
}
