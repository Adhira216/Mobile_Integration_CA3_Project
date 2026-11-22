package com.example.ca3_project.data.repository

import com.example.ca3_project.data.remote.RetrofitInstance
import com.example.ca3_project.model.Recipe

// Recipe data repository
// The middle layer between the API and the rest of the app

class RecipeRepository {
    private val api = RetrofitInstance.api

    suspend fun searchRecipes(query: String): List<Recipe> {
        return api.searchMeals(query).meals
            ?.map { it.toRecipe() }
            ?: emptyList()
    }

    suspend fun getRecipeById(id: String): Recipe? {
        return api.getMealById(id).meals
            ?.firstOrNull()
            ?.toRecipe()
    }

    suspend fun getRecipesByCategory(category: String): List<Recipe> {
        return api.getMealsByCategory(category).meals
            ?.map { it.toRecipe() }
            ?: emptyList()
    }
}