package com.example.ca3_project.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

// Defines how planned meals will be stored permanently in the Room database

@Entity(tableName = "planned_meals")
data class PlannedMealEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val recipeId: String,
    val recipeName: String,
    val recipeThumbnail: String?,
    val plannedDate: String
)