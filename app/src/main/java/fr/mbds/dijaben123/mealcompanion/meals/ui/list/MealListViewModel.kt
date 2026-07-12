package fr.mbds.dijaben123.mealcompanion.meals.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import fr.mbds.dijaben123.mealcompanion.core.common.NetworkResult
import fr.mbds.dijaben123.mealcompanion.meals.domain.repository.MealRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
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

    init {
        // Chargées une fois au démarrage, en parallèle de la première liste de recettes.
        viewModelScope.launch {
            val result = repository.getCategories()
            if (result is NetworkResult.Success) {
                _categories.value = result.data
            }
        }

        // Cas 2 (DataStore) : au démarrage, on reprend la dernière catégorie
        // consultée si elle existe déjà (sinon on garde DEFAULT_CATEGORY).
        viewModelScope.launch {
            repository.lastCategory.first()?.let { _selectedCategory.value = it }
        }

        // Cas 3 (SSOT) : le refresh réseau qui alimente le cache Room tourne en
        // tâche de fond (onStart de observeMealsByCategory) ; s'il échoue (ex.
        // mode avion), la dernière liste connue reste affichée, on prévient juste.
        viewModelScope.launch {
            repository.syncErrors.collect { _errorEvents.emit("Affichage hors-ligne") }
        }
    }

    val uiState: StateFlow<MealListUiState> = combine(
        _query.debounce(300),
        _selectedCategory,
        _categories,
        _retryTrigger
    ) { query, category, categories, _ -> Triple(query, category, categories) }
        .flatMapLatest { (query, category, categories) ->
            if (query.length >= 2) {
                searchFlow(query, category, categories)
            } else {
                // Single Source of Truth (Cas 3) : Room est observé en continu,
                // le réseau ne fait que rafraîchir le cache en arrière-plan.
                repository.observeMealsByCategory(category)
                    .map { meals -> MealListUiState.Success(meals, categories, category) as MealListUiState }
                    .onStart { emit(MealListUiState.Loading) }
            }
        }
        // flatMapLatest annule la collecte précédente dès qu'une nouvelle valeur
        // arrive en amont : si l'utilisateur tape vite, chaque frappe annule la
        // recherche encore en vol pour la précédente.
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), MealListUiState.Loading)

    private fun searchFlow(query: String, category: String, categories: List<String>) = flow {
        emit(MealListUiState.Loading)
        when (val result = repository.searchMeals(query)) {
            is NetworkResult.Success -> emit(MealListUiState.Success(result.data, categories, category))
            is NetworkResult.Error -> emit(MealListUiState.Error(result.message, result.cause?.message))
        }
    }

    fun onCategorySelected(category: String) {
        _query.value = ""
        _selectedCategory.value = category
        viewModelScope.launch { repository.setLastCategory(category) }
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
