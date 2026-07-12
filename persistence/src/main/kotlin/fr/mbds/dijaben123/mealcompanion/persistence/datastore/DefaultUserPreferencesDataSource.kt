package fr.mbds.dijaben123.mealcompanion.persistence.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

internal class DefaultUserPreferencesDataSource @Inject constructor(
    private val dataStore: DataStore<Preferences>
) : UserPreferencesDataSource {

    override val lastCategory: Flow<String?>
        get() = dataStore.data.map { it[LAST_CATEGORY_KEY] }

    override suspend fun setLastCategory(category: String) {
        dataStore.edit { it[LAST_CATEGORY_KEY] = category }
    }

    companion object {
        private val LAST_CATEGORY_KEY = stringPreferencesKey("last_category")
    }
}
