package fr.mbds.dijaben123.mealcompanion.persistence.datastore

import kotlinx.coroutines.flow.Flow

interface UserPreferencesDataSource {
    val lastCategory: Flow<String?>
    suspend fun setLastCategory(category: String)
}
