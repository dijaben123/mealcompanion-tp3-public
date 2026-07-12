package fr.mbds.dijaben123.mealcompanion.persistence.entity

import androidx.room.Entity

// Clé composite (id, category) : une même recette peut apparaître dans le
// cache de plusieurs catégories consultées (Single Source of Truth, Cas 3).
@Entity(tableName = "cached_meals", primaryKeys = ["id", "category"])
internal data class CachedMealEntity(
    val id: String,
    val category: String,
    val name: String,
    val thumbUrl: String,
    val area: String,
    val instructions: String,
    val cachedAt: Long
)
