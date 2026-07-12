package fr.mbds.dijaben123.mealcompanion.persistence.mapper

import fr.mbds.dijaben123.mealcompanion.meals.domain.model.Meal
import fr.mbds.dijaben123.mealcompanion.persistence.entity.CachedMealEntity

internal fun CachedMealEntity.toDomain(): Meal = Meal(
    id = id,
    name = name,
    area = area,
    category = category,
    thumbnailUrl = thumbUrl,
    instructions = instructions
)

internal fun Meal.toCachedEntity(category: String, cachedAt: Long = System.currentTimeMillis()): CachedMealEntity =
    CachedMealEntity(
        id = id,
        category = category,
        name = name,
        thumbUrl = thumbnailUrl,
        area = area,
        instructions = instructions,
        cachedAt = cachedAt
    )
