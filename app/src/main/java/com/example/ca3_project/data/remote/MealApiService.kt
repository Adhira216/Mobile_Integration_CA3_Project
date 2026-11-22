package com.example.ca3_project.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

// Retrofit API endpoints
// How the app communicates with TheMealDB

interface MealApiService {
    @GET("search.php")
    suspend fun searchMeals(
        @Query("s") query: String
    ): MealResponse

    @GET("lookup.php")
    suspend fun getMealById(
        @Query("i") id: String
    ): MealResponse

    @GET("filter.php")
    suspend fun getMealsByCategory(
        @Query("c") category: String
    ): MealResponse
}