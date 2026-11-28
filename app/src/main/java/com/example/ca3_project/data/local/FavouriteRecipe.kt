package com.example.ca3_project.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

// Defines the FavouriteRecipe database entity, specifying the recipe information that is stored for each favourited recipe

@Entity(tableName = "favourite_recipes")
data class FavouriteRecipe(
    @PrimaryKey
    val id: String,
    val name: String,
    val category: String?,
    val area: String?,
    val instructions: String?,
    val thumbnail: String?,
    val ingredients: List<String>
)