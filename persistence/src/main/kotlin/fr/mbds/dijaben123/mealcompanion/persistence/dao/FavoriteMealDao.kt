package fr.mbds.dijaben123.mealcompanion.persistence.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import fr.mbds.dijaben123.mealcompanion.persistence.entity.FavoriteMealEntity
import kotlinx.coroutines.flow.Flow

@Dao
internal interface FavoriteMealDao {

    @Query("SELECT * FROM favorite_meals ORDER BY addedAt DESC")
    fun observeAll(): Flow<List<FavoriteMealEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: FavoriteMealEntity)

    @Query("DELETE FROM favorite_meals WHERE id = :id")
    suspend fun delete(id: String)

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_meals WHERE id = :id)")
    suspend fun exists(id: String): Boolean
}
