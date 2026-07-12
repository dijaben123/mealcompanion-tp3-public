package fr.mbds.dijaben123.mealcompanion.persistence

import fr.mbds.dijaben123.mealcompanion.meals.domain.model.Meal
import fr.mbds.dijaben123.mealcompanion.persistence.dao.FavoriteMealDao
import fr.mbds.dijaben123.mealcompanion.persistence.mapper.toDomain
import fr.mbds.dijaben123.mealcompanion.persistence.mapper.toFavoriteEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

internal class DefaultFavoritesLocalDataSource @Inject constructor(
    private val dao: FavoriteMealDao
) : FavoritesLocalDataSource {

    override fun observeFavorites(): Flow<List<Meal>> =
        dao.observeAll().map { entities -> entities.map { it.toDomain() } }

    override suspend fun toggleFavorite(meal: Meal) {
        if (dao.exists(meal.id)) {
            dao.delete(meal.id)
        } else {
            dao.upsert(meal.toFavoriteEntity())
        }
    }

    override suspend fun isFavorite(id: String): Boolean = dao.exists(id)
}
