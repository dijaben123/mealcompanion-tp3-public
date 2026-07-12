package fr.mbds.dijaben123.mealcompanion.meals.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// Champs nullables avec valeur par défaut : kotlinx.serialization ne doit pas
// planter si TheMealDB ajoute ou retire un champ.
// internal : ce DTO ne doit être visible que dans :api, jamais depuis :data ou :app.
@Serializable
internal data class MealDto(
    @SerialName("idMeal") val id: String,
    @SerialName("strMeal") val name: String,
    @SerialName("strMealThumb") val thumb: String? = null,
    @SerialName("strCategory") val category: String? = null,
    @SerialName("strArea") val area: String? = null,
    @SerialName("strInstructions") val instructions: String? = null
)

@Serializable
internal data class MealsResponse(
    val meals: List<MealDto>? = null
)
