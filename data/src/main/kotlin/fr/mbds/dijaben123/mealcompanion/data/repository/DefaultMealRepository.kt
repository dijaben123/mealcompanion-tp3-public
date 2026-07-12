package fr.mbds.dijaben123.mealcompanion.data.repository

import fr.mbds.dijaben123.mealcompanion.core.common.NetworkResult
import fr.mbds.dijaben123.mealcompanion.meals.data.remote.datasource.MealRemoteDataSource
import fr.mbds.dijaben123.mealcompanion.meals.domain.model.Meal
import fr.mbds.dijaben123.mealcompanion.meals.domain.repository.MealRepository
import fr.mbds.dijaben123.mealcompanion.persistence.FavoritesLocalDataSource
import fr.mbds.dijaben123.mealcompanion.persistence.MealCacheLocalDataSource
import fr.mbds.dijaben123.mealcompanion.persistence.datastore.UserPreferencesDataSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.onStart
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DefaultMealRepository @Inject constructor(
    private val remote: MealRemoteDataSource,
    private val favorites: FavoritesLocalDataSource,
    private val cache: MealCacheLocalDataSource,
    private val userPrefs: UserPreferencesDataSource
) : MealRepository {

    private val _syncErrors = MutableSharedFlow<String>()
    override val syncErrors: Flow<String> = _syncErrors.asSharedFlow()

    override suspend fun searchMeals(query: String): NetworkResult<List<Meal>> =
        remote.searchMeals(query)

    override suspend fun getCategories(): NetworkResult<List<String>> =
        remote.getCategories()

    override suspend fun getMealById(id: String): NetworkResult<Meal> =
        remote.getMealById(id)

    // Single Source of Truth (Cas 3) : Room est la seule source observée par
    // l'UI ; le réseau alimente le cache en tâche de fond à chaque souscription.
    override fun observeMealsByCategory(category: String): Flow<List<Meal>> =
        flow { emitAll(cache.observeByCategory(category)) }
            .onStart { refreshCategory(category) }

    private suspend fun refreshCategory(category: String) {
        when (val result = remote.getMealsByCategory(category)) {
            is NetworkResult.Success -> cache.replaceCategory(category, result.data)
            is NetworkResult.Error -> _syncErrors.emit(result.message)
        }
    }

    override fun observeFavorites(): Flow<List<Meal>> = favorites.observeFavorites()

    override suspend fun toggleFavorite(meal: Meal) = favorites.toggleFavorite(meal)

    override suspend fun isFavorite(id: String): Boolean = favorites.isFavorite(id)

    override val lastCategory: Flow<String?> = userPrefs.lastCategory

    override suspend fun setLastCategory(category: String) = userPrefs.setLastCategory(category)
}
