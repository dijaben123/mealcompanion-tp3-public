package fr.mbds.dijaben123.mealcompanion.persistence

import fr.mbds.dijaben123.mealcompanion.meals.domain.model.Meal
import fr.mbds.dijaben123.mealcompanion.persistence.dao.CachedMealDao
import fr.mbds.dijaben123.mealcompanion.persistence.mapper.toCachedEntity
import fr.mbds.dijaben123.mealcompanion.persistence.mapper.toDomain
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

internal class DefaultMealCacheLocalDataSource @Inject constructor(
    private val dao: CachedMealDao
) : MealCacheLocalDataSource {

    override fun observeByCategory(category: String): Flow<List<Meal>> =
        dao.observeByCategory(category).map { entities -> entities.map { it.toDomain() } }

    override suspend fun replaceCategory(category: String, meals: List<Meal>) {
        dao.replaceCategory(category, meals.map { it.toCachedEntity(category) })
    }
}
