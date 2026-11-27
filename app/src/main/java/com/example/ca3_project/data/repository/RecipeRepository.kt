package com.example.ca3_project.data.repository

import com.example.ca3_project.data.remote.RetrofitInstance
import com.example.ca3_project.model.Recipe
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope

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
        val meals = api.getMealsByCategory(category).meals
            ?: return emptyList()

        return coroutineScope {
            meals.take(10).map { meal ->
                async {
                    api.getMealById(meal.id ?: "").meals
                        ?.firstOrNull()
                        ?.toRecipe()
                }
            }.awaitAll().filterNotNull()
        }
    }

    suspend fun getFeaturedRecipes(): List<Recipe> {
        val categories = listOf(
            "Chicken",
            "Beef",
            "Seafood",
            "Vegetarian",
            "Dessert"
        )

        return coroutineScope {
            categories.map { category ->
                async {
                    val meals = api.getMealsByCategory(category).meals
                        ?: return@async emptyList()

                    coroutineScope {
                        meals.take(3).map { meal ->
                            async {
                                val id = meal.id ?: return@async null

                                api.getMealById(id).meals
                                    ?.firstOrNull()
                                    ?.toRecipe()
                            }
                        }.awaitAll().filterNotNull()
                    }
                }
            }.awaitAll().flatten()
        }
    }
}