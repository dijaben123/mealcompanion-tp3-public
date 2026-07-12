package fr.mbds.dijaben123.mealcompanion.persistence.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

// internal : une Entity Room ne doit être visible que dans :persistence.
@Entity(tableName = "favorite_meals")
internal data class FavoriteMealEntity(
    @PrimaryKey val id: String,
    val name: String,
    val thumbUrl: String,
    val area: String,
    val category: String,
    val addedAt: Long
)
