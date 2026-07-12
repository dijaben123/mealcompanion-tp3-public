package fr.mbds.dijaben123.mealcompanion.meals.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import fr.mbds.dijaben123.mealcompanion.core.common.NetworkResult
import fr.mbds.dijaben123.mealcompanion.meals.domain.repository.MealRepository
import fr.mbds.dijaben123.mealcompanion.meals.ui.navigation.Route
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MealDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: MealRepository
) : ViewModel() {

    private val args: Route.MealDetail = savedStateHandle.toRoute()

    private val _uiState = MutableStateFlow<MealDetailUiState>(MealDetailUiState.Loading)
    val uiState: StateFlow<MealDetailUiState> = _uiState.asStateFlow()

    init {
        load()
    }

    private fun load() = viewModelScope.launch {
        _uiState.value = MealDetailUiState.Loading
        _uiState.value = when (val r = repository.getMealById(args.id)) {
            is NetworkResult.Success -> MealDetailUiState.Success(r.data)
            is NetworkResult.Error -> MealDetailUiState.Error(r.message)
        }
    }
}
