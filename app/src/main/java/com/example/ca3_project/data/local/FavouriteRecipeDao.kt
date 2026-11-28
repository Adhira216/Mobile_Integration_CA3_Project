package com.example.ca3_project.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

// Provides database operations for inserting, removing, retrieving and checking whether a recipe is saved as a favourite

@Dao
interface FavouriteRecipeDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavourite(recipe: FavouriteRecipe)

    @Query("DELETE FROM favourite_recipes WHERE id = :recipeId")
    suspend fun removeFavourite(recipeId: String): Int

    @Query("SELECT * FROM favourite_recipes ORDER BY name ASC")
    fun getAllFavourites(): Flow<List<FavouriteRecipe>>

    @Query("SELECT EXISTS(SELECT 1 FROM favourite_recipes WHERE id = :recipeId)")
    fun isFavourite(recipeId: String): Flow<Boolean>
}