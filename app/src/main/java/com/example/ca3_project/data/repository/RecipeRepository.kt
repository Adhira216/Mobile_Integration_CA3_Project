package com.example.ca3_project.data.repository

import com.example.ca3_project.data.remote.RetrofitInstance
import com.example.ca3_project.model.Recipe
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import android.util.Log

// Recipe data repository
// The middle layer between the API and the rest of the app

class RecipeRepository {
    private val api = RetrofitInstance.api
    private val TAG = "RecipeRepository"

    suspend fun searchRecipes(query: String): List<Recipe> {
        return try {
            Log.d(TAG, "Searching recipes for: $query")

            val recipes = api.searchMeals(query).meals
                ?.map { it.toRecipe() }
                ?: emptyList()

            Log.d(TAG, "Found ${recipes.size} recipes")
            recipes
        } catch (e: Exception) {
            Log.e(TAG, "Error searching recipes", e)
            emptyList()
        }
    }

    suspend fun getRecipeById(id: String): Recipe? {
        return try {
            Log.d(TAG, "Loading recipe with ID: $id")

            val recipe = api.getMealById(id).meals
                ?.firstOrNull()
                ?.toRecipe()

            if (recipe != null) {
                Log.d(TAG, "Recipe loaded: ${recipe.name}")
            } else {
                Log.w(TAG, "No recipe found with ID: $id")
            }

            recipe
        } catch (e: Exception) {
            Log.e(TAG, "Error loading recipe with ID: $id", e)
            null
        }
    }

    suspend fun getRecipesByCategory(category: String): List<Recipe> {
        return try {
            Log.d(TAG, "Loading recipes for category: $category")

            val meals = api.getMealsByCategory(category).meals
                ?: return emptyList()

            val recipes = coroutineScope {
                meals.take(10).map { meal ->
                    async {
                        api.getMealById(meal.id ?: "").meals
                            ?.firstOrNull()
                            ?.toRecipe()
                    }
                }.awaitAll().filterNotNull()
            }

            Log.d(TAG, "Loaded ${recipes.size} recipes for $category")
            recipes
        } catch (e: Exception) {
            Log.e(TAG, "Error loading category: $category", e)
            emptyList()
        }
    }

    suspend fun getFeaturedRecipes(): List<Recipe> {
        return try {
            Log.d(TAG, "Loading featured recipes")

            val categories = listOf(
                "Chicken",
                "Beef",
                "Seafood",
                "Vegetarian",
                "Dessert"
            )

            val recipes = coroutineScope {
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

            Log.d(TAG, "Loaded ${recipes.size} featured recipes")
            recipes
        } catch (e: Exception) {
            Log.e(TAG, "Error loading featured recipes", e)
            emptyList()
        }
    }
}