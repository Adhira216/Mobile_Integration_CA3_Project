package com.example.ca3_project.data.remote

// MealDB API response model
// When we request recipes from TheMealDB, the response contains a list of meals
// This class allows Gson to convert that response into Kotlin objects

data class MealResponse(
    val meals: List<MealDto>?
)