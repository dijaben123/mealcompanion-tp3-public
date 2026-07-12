package fr.mbds.dijaben123.mealcompanion.persistence.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import fr.mbds.dijaben123.mealcompanion.persistence.entity.CachedMealEntity
import kotlinx.coroutines.flow.Flow

@Dao
internal interface CachedMealDao {

    @Query("SELECT * FROM cached_meals WHERE category = :category")
    fun observeByCategory(category: String): Flow<List<CachedMealEntity>>

    @Insert
    suspend fun insertAll(items: List<CachedMealEntity>)

    @Query("DELETE FROM cached_meals WHERE category = :category")
    suspend fun deleteByCategory(category: String)

    @Transaction
    suspend fun replaceCategory(category: String, items: List<CachedMealEntity>) {
        deleteByCategory(category)
        insertAll(items)
    }
}
