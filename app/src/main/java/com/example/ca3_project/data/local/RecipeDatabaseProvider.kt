package com.example.ca3_project.data.local

import android.content.Context
import androidx.room.Room

// Creates and manages a single instance of the Room database so the app can access stored favourite recipes

object RecipeDatabaseProvider {
    @Volatile
    private var INSTANCE: RecipeDatabase? = null

    fun getDatabase(context: Context): RecipeDatabase {
        return INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                RecipeDatabase::class.java,
                "recipe_database"
            ).build()

            INSTANCE = instance
            instance
        }
    }
}