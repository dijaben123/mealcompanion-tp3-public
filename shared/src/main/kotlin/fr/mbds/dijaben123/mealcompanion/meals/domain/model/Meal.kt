package fr.mbds.dijaben123.mealcompanion.meals.domain.model

// Placé dans domain/ : c'est le modèle métier, pas un DTO (data/) ni un objet
// d'affichage (ui/). Il doit rester valable même si la source de données change.
data class Meal(
    val id: String,
    val name: String,
    val area: String,     // origine géographique (ex. "Italian")
    val category: String, // ex. "Dessert"
    val thumbnailUrl: String = "",
    val instructions: String = ""
)
