package com.example.ca3_project.data.local

import android.content.Context
import androidx.room.Room
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

// Creates and manages a single instance of the Room database so the app can access stored favourite recipes

object RecipeDatabaseProvider {
    private val MIGRATION_1_2 = object : Migration(1, 2) {
        override fun migrate(database: SupportSQLiteDatabase) {
            database.execSQL(
                """
                CREATE TABLE IF NOT EXISTS `planned_meals` (
                    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                    `recipeId` TEXT NOT NULL,
                    `recipeName` TEXT NOT NULL,
                    `recipeThumbnail` TEXT,
                    `plannedDate` TEXT NOT NULL
                )
                """
            )
        }
    }

    @Volatile
    private var INSTANCE: RecipeDatabase? = null

    fun getDatabase(context: Context): RecipeDatabase {
        return INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                RecipeDatabase::class.java,
                "recipe_database"
            )
                .addMigrations(MIGRATION_1_2)
                .build()

            INSTANCE = instance
            instance
        }
    }
}