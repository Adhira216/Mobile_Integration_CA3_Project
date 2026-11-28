package com.example.ca3_project.data.repository

import com.example.ca3_project.data.local.FavouriteRecipe
import com.example.ca3_project.data.local.FavouriteRecipeDao
import com.example.ca3_project.model.Recipe
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Acts as the middle layer between the database and the ViewModel,
// handling the saving, removing and retrieving of favourite recipes

class FavouriteRepository(
    private val dao: FavouriteRecipeDao
) {

    fun getAllFavourites(): Flow<List<Recipe>> {
        return dao.getAllFavourites().map { favourites ->
            favourites.map { it.toRecipe() }
        }
    }

    fun isFavourite(recipeId: String): Flow<Boolean> {
        return dao.isFavourite(recipeId)
    }

    suspend fun addFavourite(recipe: Recipe) {
        dao.insertFavourite(recipe.toFavouriteRecipe())
    }

    suspend fun removeFavourite(recipeId: String) {
        dao.removeFavourite(recipeId)
    }

    private fun FavouriteRecipe.toRecipe(): Recipe {
        return Recipe(
            id = id,
            name = name,
            category = category,
            area = area,
            instructions = instructions,
            thumbnail = thumbnail,
            ingredients = ingredients
        )
    }

    private fun Recipe.toFavouriteRecipe(): FavouriteRecipe {
        return FavouriteRecipe(
            id = id,
            name = name,
            category = category,
            area = area,
            instructions = instructions,
            thumbnail = thumbnail,
            ingredients = ingredients
        )
    }
}