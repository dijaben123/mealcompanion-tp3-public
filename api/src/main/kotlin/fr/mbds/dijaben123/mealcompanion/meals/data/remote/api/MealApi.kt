package fr.mbds.dijaben123.mealcompanion.meals.data.remote.api

import fr.mbds.dijaben123.mealcompanion.meals.data.remote.dto.CategoriesResponse
import fr.mbds.dijaben123.mealcompanion.meals.data.remote.dto.MealsResponse
import retrofit2.http.GET
import retrofit2.http.Query

// internal : seul DefaultMealRemoteDataSource (dans :api) appelle Retrofit
// directement. :data et :app ne consomment que MealRemoteDataSource.
internal interface MealApi {

    @GET("categories.php")
    suspend fun getCategories(): CategoriesResponse

    @GET("filter.php")
    suspend fun filterByCategory(@Query("c") category: String): MealsResponse

    @GET("search.php")
    suspend fun searchByName(@Query("s") query: String): MealsResponse

    @GET("lookup.php")
    suspend fun lookup(@Query("i") id: String): MealsResponse
}
