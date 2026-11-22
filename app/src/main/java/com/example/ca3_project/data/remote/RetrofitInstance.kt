package com.example.ca3_project.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// Retrofit API client
// Responsible for setting up the connection between the app and TheMealDB

object RetrofitInstance {
    private const val BASE_URL = "https://www.themealdb.com/api/json/v1/1/"

    val api: MealApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(MealApiService::class.java)
    }
}