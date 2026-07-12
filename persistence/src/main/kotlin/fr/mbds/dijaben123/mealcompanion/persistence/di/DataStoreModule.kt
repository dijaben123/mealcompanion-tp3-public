package fr.mbds.dijaben123.mealcompanion.persistence.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import fr.mbds.dijaben123.mealcompanion.persistence.datastore.DefaultUserPreferencesDataSource
import fr.mbds.dijaben123.mealcompanion.persistence.datastore.UserPreferencesDataSource
import javax.inject.Singleton

private val Context.userPrefsDataStore: DataStore<Preferences> by preferencesDataStore(name = "user_prefs")

@Module
@InstallIn(SingletonComponent::class)
internal object DataStoreModule {

    @Provides
    @Singleton
    fun provideUserPrefsDataStore(@ApplicationContext context: Context): DataStore<Preferences> =
        context.userPrefsDataStore
}

@Module
@InstallIn(SingletonComponent::class)
internal abstract class UserPreferencesModule {

    @Binds
    abstract fun bindUserPreferencesDataSource(impl: DefaultUserPreferencesDataSource): UserPreferencesDataSource
}
