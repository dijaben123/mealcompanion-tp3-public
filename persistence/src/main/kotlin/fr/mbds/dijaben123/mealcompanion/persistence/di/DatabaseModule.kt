package fr.mbds.dijaben123.mealcompanion.persistence.di

import android.content.Context
import androidx.room.Room
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import fr.mbds.dijaben123.mealcompanion.persistence.DefaultFavoritesLocalDataSource
import fr.mbds.dijaben123.mealcompanion.persistence.DefaultMealCacheLocalDataSource
import fr.mbds.dijaben123.mealcompanion.persistence.FavoritesLocalDataSource
import fr.mbds.dijaben123.mealcompanion.persistence.MealCacheLocalDataSource
import fr.mbds.dijaben123.mealcompanion.persistence.dao.CachedMealDao
import fr.mbds.dijaben123.mealcompanion.persistence.dao.FavoriteMealDao
import fr.mbds.dijaben123.mealcompanion.persistence.db.MealDb
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object DatabaseModule {

    @Provides
    @Singleton
    fun provideMealDb(@ApplicationContext context: Context): MealDb =
        Room.databaseBuilder(context, MealDb::class.java, "meal_companion.db").build()

    @Provides
    fun provideFavoriteMealDao(db: MealDb): FavoriteMealDao = db.favoriteMealDao()

    @Provides
    fun provideCachedMealDao(db: MealDb): CachedMealDao = db.cachedMealDao()
}

@Module
@InstallIn(SingletonComponent::class)
internal abstract class LocalDataSourceModule {

    @Binds
    abstract fun bindFavoritesLocalDataSource(impl: DefaultFavoritesLocalDataSource): FavoritesLocalDataSource

    @Binds
    abstract fun bindMealCacheLocalDataSource(impl: DefaultMealCacheLocalDataSource): MealCacheLocalDataSource
}
