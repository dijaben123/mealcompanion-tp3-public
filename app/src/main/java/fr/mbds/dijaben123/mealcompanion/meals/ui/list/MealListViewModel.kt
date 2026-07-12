package fr.mbds.dijaben123.mealcompanion.meals.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import fr.mbds.dijaben123.mealcompanion.core.common.NetworkResult
import fr.mbds.dijaben123.mealcompanion.meals.domain.model.Meal
import fr.mbds.dijaben123.mealcompanion.meals.domain.repository.MealRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.transformLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(kotlinx.coroutines.FlowPreview::class, kotlinx.coroutines.ExperimentalCoroutinesApi::class)
@HiltViewModel
class MealListViewModel @Inject constructor(
    private val repository: MealRepository
) : ViewModel() {

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    private val _selectedCategory = MutableStateFlow(DEFAULT_CATEGORY)
    private val _categories = MutableStateFlow<List<String>>(emptyList())
    private val _retryTrigger = MutableStateFlow(0)

    // Cas D : un SharedFlow et pas un StateFlow. Un StateFlow rejoue toujours sa
    // dernière valeur à chaque nouveau collecteur (recomposition, retour d'écran) :
    // un message d'erreur réapparaîtrait en Snackbar sans nouvelle erreur. Un
    // SharedFlow(replay = 0) est transitoire : il n'est reçu que par qui écoute
    // au moment de l'émission, exactement ce qu'il faut pour un événement ponctuel.
    private val _errorEvents = MutableSharedFlow<String>()
    val errorEvents: SharedFlow<String> = _errorEvents.asSharedFlow()

    private var lastMeals: List<Meal>? = null

    init {
        // Chargées une fois au démarrage, en parallèle de la première liste de recettes.
        viewModelScope.launch {
            val result = repository.getCategories()
            if (result is NetworkResult.Success) {
                _categories.value = result.data
            }
        }
    }

    val uiState: StateFlow<MealListUiState> = combine(
        _query.debounce(300),
        _selectedCategory,
        _categories,
        _retryTrigger
    ) { query, category, categories, _ -> Triple(query, category, categories) }
        .transformLatest { (query, category, categories) ->
            val previous = lastMeals
            if (previous != null) {
                emit(MealListUiState.Success(previous, categories, category, isRefreshing = true))
            } else {
                emit(MealListUiState.Loading)
            }

            // On ne filtre pas la requête avec `filter { it.length >= 2 }` comme le
            // ferait une recherche seule (Cas B), car un `filter` sortirait les
            // requêtes courtes du Flow et empêcherait tout retour au parcours par
            // catégorie (Cas A) quand l'utilisateur vide le champ. Le `if` ci-dessous
            // joue le même rôle de garde tout en gérant les deux modes.
            val result = if (query.length >= 2) {
                repository.searchMeals(query)
            } else {
                repository.getMealsByCategory(category)
            }

            when (result) {
                is NetworkResult.Success -> {
                    lastMeals = result.data
                    emit(MealListUiState.Success(result.data, categories, category))
                }
                is NetworkResult.Error -> {
                    if (previous != null) {
                        _errorEvents.emit(result.message)
                        emit(MealListUiState.Success(previous, categories, category))
                    } else {
                        emit(MealListUiState.Error(result.message, result.cause?.message))
                    }
                }
            }
        }
        // transformLatest (comme mapLatest) annule le traitement précédent dès qu'une
        // nouvelle valeur arrive en amont : si l'utilisateur tape vite, chaque frappe
        // annule la recherche réseau encore en vol pour la précédente. Avec un simple
        // `map`, les réponses pourraient arriver dans le désordre et un résultat
        // périmé pourrait s'afficher après le plus récent.
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), MealListUiState.Loading)

    fun onCategorySelected(category: String) {
        _query.value = ""
        _selectedCategory.value = category
    }

    fun onQueryChange(query: String) {
        _query.value = query
    }

    fun onRetry() {
        _retryTrigger.value += 1
    }

    companion object {
        private const val DEFAULT_CATEGORY = "Seafood"
    }
}
