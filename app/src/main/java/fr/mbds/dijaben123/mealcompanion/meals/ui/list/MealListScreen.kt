package fr.mbds.dijaben123.mealcompanion.meals.ui.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import fr.mbds.dijaben123.mealcompanion.core.ui.theme.MealCompanionTheme
import fr.mbds.dijaben123.mealcompanion.meals.domain.model.Meal
import kotlinx.coroutines.launch

// Stateless : se rend sans Hilt, sans ViewModel, sans réseau (voir les previews
// ci-dessous). Tout l'état vient de MealListRoute via state hoisting.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MealListScreen(
    uiState: MealListUiState,
    query: String,
    onQueryChange: (String) -> Unit,
    onCategorySelected: (String) -> Unit,
    onRetry: () -> Unit,
    onMealClick: (String) -> Unit,
    onOpenFavorites: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("Recettes") },
            actions = {
                IconButton(onClick = onOpenFavorites) {
                    Icon(Icons.Default.Favorite, contentDescription = "Favoris")
                }
            }
        )
        when (uiState) {
            MealListUiState.Loading -> Box(
                Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }

            is MealListUiState.Success -> MealListContent(
                state = uiState,
                query = query,
                onQueryChange = onQueryChange,
                onCategorySelected = onCategorySelected,
                onMealClick = onMealClick,
                modifier = Modifier.fillMaxSize()
            )

            is MealListUiState.Error -> Column(
                Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(uiState.message, style = MaterialTheme.typography.bodyLarge)
                uiState.cause?.let { cause ->
                    Text(
                        text = cause,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
                Button(onClick = onRetry, modifier = Modifier.padding(top = 16.dp)) {
                    Text("Réessayer")
                }
            }
        }
    }
}

@Composable
private fun MealListContent(
    state: MealListUiState.Success,
    query: String,
    onQueryChange: (String) -> Unit,
    onCategorySelected: (String) -> Unit,
    onMealClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    // derivedStateOf : sans lui, ce composable recomposerait à chaque pixel de
    // scroll (firstVisibleItemIndex change en continu). Avec lui, il ne
    // recompose que quand la valeur dérivée (le booléen) change réellement.
    val showScrollTopButton by remember {
        derivedStateOf { listState.firstVisibleItemIndex > 5 }
    }
    val isSearching = query.length >= 2

    Box(modifier = modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            OutlinedTextField(
                value = query,
                onValueChange = onQueryChange,
                label = { Text("Rechercher une recette") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )

            // La sélection de catégorie est mise en pause pendant une recherche :
            // on masque la rangée de chips plutôt que de la laisser active mais
            // sans effet, ce qui communique plus clairement que la recherche a
            // pris le dessus sur le parcours par catégorie.
            if (!isSearching) {
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(state.categories, key = { it }) { category ->
                        FilterChip(
                            selected = category == state.selectedCategory,
                            onClick = { onCategorySelected(category) },
                            label = { Text(category) }
                        )
                    }
                }
            }

            if (state.isRefreshing) {
                LinearProgressIndicator(Modifier.fillMaxWidth())
            }

            if (state.meals.isEmpty()) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Aucune recette trouvée")
                }
            } else {
                LazyColumn(state = listState, modifier = Modifier.fillMaxSize()) {
                    items(state.meals, key = { it.id }) { meal ->
                        MealRow(meal, onClick = { onMealClick(meal.id) })
                    }
                }
            }
        }

        if (showScrollTopButton) {
            FloatingActionButton(
                onClick = { scope.launch { listState.animateScrollToItem(0) } },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp)
            ) {
                Icon(Icons.Default.KeyboardArrowUp, contentDescription = "Remonter en haut")
            }
        }
    }
}

@Composable
private fun MealRow(meal: Meal, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Text(
            text = meal.name,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = meal.area,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewLoading() = MealCompanionTheme {
    MealListScreen(
        uiState = MealListUiState.Loading,
        query = "",
        onQueryChange = {},
        onCategorySelected = {},
        onRetry = {},
        onMealClick = {},
        onOpenFavorites = {}
    )
}

@Preview(showBackground = true)
@Composable
private fun PreviewSuccess() = MealCompanionTheme {
    MealListScreen(
        uiState = MealListUiState.Success(
            meals = listOf(
                Meal("1", "Salmon Pasta", "Italian", "Seafood", ""),
                Meal("2", "Sushi", "Japanese", "Seafood", "")
            ),
            categories = listOf("Seafood", "Dessert", "Vegetarian"),
            selectedCategory = "Seafood"
        ),
        query = "",
        onQueryChange = {},
        onCategorySelected = {},
        onRetry = {},
        onMealClick = {},
        onOpenFavorites = {}
    )
}

@Preview(showBackground = true)
@Composable
private fun PreviewError() = MealCompanionTheme {
    MealListScreen(
        uiState = MealListUiState.Error("Pas de connexion", "java.io.IOException"),
        query = "",
        onQueryChange = {},
        onCategorySelected = {},
        onRetry = {},
        onMealClick = {},
        onOpenFavorites = {}
    )
}
