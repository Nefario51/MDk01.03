package com.example.pr1.services

import com.example.pr1.data.Recipe
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Path

interface RecipeInterface {

    // Запрос для получения исходного рецепта
    @GET("recipes/{id}")
    suspend fun getRecipeById(@Path("id") id: Int): Recipe

    // Запрос для обновления рецепта
    @PUT("recipes/{id}")
    suspend fun updateRecipe(@Path("id") id: Int, @Body recipe: Recipe): Recipe
}
