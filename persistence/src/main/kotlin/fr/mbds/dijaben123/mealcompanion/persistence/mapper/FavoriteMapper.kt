package fr.mbds.dijaben123.mealcompanion.persistence.mapper

import fr.mbds.dijaben123.mealcompanion.meals.domain.model.Meal
import fr.mbds.dijaben123.mealcompanion.persistence.entity.FavoriteMealEntity

internal fun FavoriteMealEntity.toDomain(): Meal = Meal(
    id = id,
    name = name,
    area = area,
    category = category,
    thumbnailUrl = thumbUrl
)

internal fun Meal.toFavoriteEntity(addedAt: Long = System.currentTimeMillis()): FavoriteMealEntity =
    FavoriteMealEntity(
        id = id,
        name = name,
        thumbUrl = thumbnailUrl,
        area = area,
        category = category,
        addedAt = addedAt
    )
