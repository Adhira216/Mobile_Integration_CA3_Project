package com.example.ca3_project.model

// Defines a planned meal, linking a recipe to a specific date so users can organise their weekly meals

data class PlannedMeal(
    val id: Int = 0,
    val recipeId: String,
    val recipeName: String,
    val recipeThumbnail: String?,
    val plannedDate: String
)
