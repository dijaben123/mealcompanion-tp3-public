package fr.mbds.dijaben123.mealcompanion.meals.data.mapper

import fr.mbds.dijaben123.mealcompanion.meals.data.remote.dto.MealDto
import fr.mbds.dijaben123.mealcompanion.meals.domain.model.Meal
import javax.inject.Inject

// Règle d'or : aucun composable, aucun ViewModel ne doit voir un MealDto.
// La frontière DTO -> Domain passe par ce Mapper, point. internal car MealDto
// (son type d'entrée) est internal à :api.
internal class MealMapper @Inject constructor() {
    fun toDomain(dto: MealDto): Meal = Meal(
        id = dto.id,
        name = dto.name,
        area = dto.area.orEmpty(),
        category = dto.category.orEmpty(),
        thumbnailUrl = dto.thumb.orEmpty(),
        instructions = dto.instructions.orEmpty()
    )
}
