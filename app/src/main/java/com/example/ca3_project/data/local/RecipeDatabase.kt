package com.example.ca3_project.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

// Defines the Room database and connects it to the FavouriteRecipe entity and its DAO

@Database(
    entities = [
        FavouriteRecipe::class,
        PlannedMealEntity::class
    ],
    version = 2,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class RecipeDatabase : RoomDatabase() {
    abstract fun favouriteRecipeDao(): FavouriteRecipeDao
    abstract fun plannedMealDao(): PlannedMealDao
}