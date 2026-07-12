package fr.mbds.dijaben123.mealcompanion.meals.ui.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import fr.mbds.dijaben123.mealcompanion.core.ui.theme.MealCompanionTheme
import fr.mbds.dijaben123.mealcompanion.meals.domain.model.Meal

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MealDetailScreen(
    uiState: MealDetailUiState,
    onBack: () -> Unit,
    onShare: (Meal) -> Unit,
    onFavoriteToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text((uiState as? MealDetailUiState.Success)?.meal?.name.orEmpty()) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Retour")
                    }
                },
                actions = {
                    if (uiState is MealDetailUiState.Success) {
                        IconButton(onClick = { onShare(uiState.meal) }) {
                            Icon(Icons.Default.Share, contentDescription = "Partager")
                        }
                        IconButton(onClick = onFavoriteToggle) {
                            Icon(
                                imageVector = if (uiState.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                contentDescription = "Basculer favori"
                            )
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        when (uiState) {
            MealDetailUiState.Loading -> Box(
                Modifier.fillMaxSize().padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }

            is MealDetailUiState.Success -> MealDetailContent(
                meal = uiState.meal,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )

            is MealDetailUiState.Error -> Column(
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(uiState.message, style = MaterialTheme.typography.bodyLarge)
                Button(onClick = onBack, modifier = Modifier.padding(top = 16.dp)) {
                    Text("Retour")
                }
            }
        }
    }
}

@Composable
private fun MealDetailContent(meal: Meal, modifier: Modifier = Modifier) {
    Column(
        modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        AsyncImage(
            model = meal.thumbnailUrl,
            contentDescription = meal.name,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
        )
        Text(
            text = meal.name,
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(top = 16.dp)
        )
        Text(
            text = "${meal.category} · ${meal.area}",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 4.dp)
        )
        Text(
            text = meal.instructions,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(top = 16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewSuccess() = MealCompanionTheme {
    MealDetailScreen(
        uiState = MealDetailUiState.Success(
            Meal("52772", "Teriyaki Chicken", "Japanese", "Chicken", "", "Mix soy sauce...")
        ),
        onBack = {},
        onShare = {},
        onFavoriteToggle = {}
    )
}

@Preview(showBackground = true)
@Composable
private fun PreviewLoading() = MealCompanionTheme {
    MealDetailScreen(
        uiState = MealDetailUiState.Loading,
        onBack = {},
        onShare = {},
        onFavoriteToggle = {}
    )
}
