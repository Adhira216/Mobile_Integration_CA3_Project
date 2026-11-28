package com.example.ca3_project.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

// Defines the database operations for adding, retrieving and removing planned meals

@Dao
interface PlannedMealDao {
    @Insert
    suspend fun insertPlannedMeal(meal: PlannedMealEntity)

    @Delete
    suspend fun deletePlannedMeal(meal: PlannedMealEntity)

    @Query("SELECT * FROM planned_meals ORDER BY plannedDate ASC")
    fun getAllPlannedMeals(): Flow<List<PlannedMealEntity>>
}
