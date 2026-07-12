package fr.mbds.dijaben123.mealcompanion.meals.ui.list

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun MealListRoute(
    onMealClick: (String) -> Unit,
    onOpenFavorites: () -> Unit,
    viewModel: MealListViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val query by viewModel.query.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    // Cas D : le SharedFlow d'erreur est observé ici (pas dans le ViewModel) car
    // afficher un Snackbar a besoin d'un SnackbarHostState, un objet Compose.
    LaunchedEffect(Unit) {
        viewModel.errorEvents.collect { message ->
            snackbarHostState.showSnackbar(message)
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        MealListScreen(
            uiState = uiState,
            query = query,
            onQueryChange = viewModel::onQueryChange,
            onCategorySelected = viewModel::onCategorySelected,
            onRetry = viewModel::onRetry,
            onMealClick = onMealClick,
            onOpenFavorites = onOpenFavorites,
            modifier = Modifier.padding(innerPadding)
        )
    }
}
