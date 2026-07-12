package fr.mbds.dijaben123.mealcompanion.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import fr.mbds.dijaben123.mealcompanion.meals.data.repository.DefaultMealRepository
import fr.mbds.dijaben123.mealcompanion.meals.domain.repository.MealRepository

// @Binds et pas @Provides : DefaultMealRepository a déjà un constructeur @Inject,
// on a juste besoin de dire à Hilt "MealRepository = DefaultMealRepository".
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindMealRepository(impl: DefaultMealRepository): MealRepository
}
