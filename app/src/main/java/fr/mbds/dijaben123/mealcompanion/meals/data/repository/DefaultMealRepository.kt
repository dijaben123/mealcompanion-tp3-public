package fr.mbds.dijaben123.mealcompanion.meals.data.repository

import fr.mbds.dijaben123.mealcompanion.core.common.retryIO
import fr.mbds.dijaben123.mealcompanion.core.common.safeCall
import fr.mbds.dijaben123.mealcompanion.meals.data.mapper.MealMapper
import fr.mbds.dijaben123.mealcompanion.meals.data.remote.api.MealApi
import fr.mbds.dijaben123.mealcompanion.meals.domain.repository.MealRepository
import javax.inject.Inject

class DefaultMealRepository @Inject constructor(
    private val api: MealApi,
    private val mapper: MealMapper
) : MealRepository {

    override suspend fun getMealsByCategory(category: String) = safeCall {
        retryIO { api.filterByCategory(category) }.meals.orEmpty().map(mapper::toDomain)
    }

    override suspend fun searchMeals(query: String) = safeCall {
        retryIO { api.searchByName(query) }.meals.orEmpty().map(mapper::toDomain)
    }

    override suspend fun getCategories() = safeCall {
        retryIO { api.getCategories() }.categories.map { it.name }
    }

    override suspend fun getMealById(id: String) = safeCall {
        val dto = retryIO { api.lookup(id) }.meals.orEmpty().first()
        mapper.toDomain(dto)
    }
}
