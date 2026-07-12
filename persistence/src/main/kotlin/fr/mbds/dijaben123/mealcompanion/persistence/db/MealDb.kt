package fr.mbds.dijaben123.mealcompanion.persistence.db

import androidx.room.Database
import androidx.room.RoomDatabase
import fr.mbds.dijaben123.mealcompanion.persistence.dao.CachedMealDao
import fr.mbds.dijaben123.mealcompanion.persistence.dao.FavoriteMealDao
import fr.mbds.dijaben123.mealcompanion.persistence.entity.CachedMealEntity
import fr.mbds.dijaben123.mealcompanion.persistence.entity.FavoriteMealEntity

@Database(
    entities = [FavoriteMealEntity::class, CachedMealEntity::class],
    version = 1,
    exportSchema = false
)
internal abstract class MealDb : RoomDatabase() {
    abstract fun favoriteMealDao(): FavoriteMealDao
    abstract fun cachedMealDao(): CachedMealDao
}
