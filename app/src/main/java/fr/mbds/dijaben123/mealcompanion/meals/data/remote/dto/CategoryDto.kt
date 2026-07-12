package fr.mbds.dijaben123.mealcompanion.meals.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CategoryDto(
    @SerialName("idCategory") val id: String,
    @SerialName("strCategory") val name: String,
    @SerialName("strCategoryThumb") val thumb: String? = null
)

@Serializable
data class CategoriesResponse(
    val categories: List<CategoryDto> = emptyList()
)
