package com.example.ca3_project.data.repository

import com.example.ca3_project.data.local.PlannedMealDao
import com.example.ca3_project.data.local.PlannedMealEntity
import com.example.ca3_project.model.PlannedMeal
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Acts as the middle layer between the Room database and the ViewModel, handling the
// adding, retrieving and removing of planned meals

class PlannedMealRepository(
    private val dao: PlannedMealDao
) {

    fun getAllPlannedMeals(): Flow<List<PlannedMeal>> {
        return dao.getAllPlannedMeals().map { meals ->
            meals.map { it.toPlannedMeal() }
        }
    }

    suspend fun addPlannedMeal(meal: PlannedMeal) {
        dao.insertPlannedMeal(meal.toEntity())
    }

    suspend fun removePlannedMeal(meal: PlannedMeal) {
        dao.deletePlannedMeal(meal.toEntity())
    }

    private fun PlannedMealEntity.toPlannedMeal(): PlannedMeal {
        return PlannedMeal(
            id = id,
            recipeId = recipeId,
            recipeName = recipeName,
            recipeThumbnail = recipeThumbnail,
            plannedDate = plannedDate
        )
    }

    private fun PlannedMeal.toEntity(): PlannedMealEntity {
        return PlannedMealEntity(
            id = id,
            recipeId = recipeId,
            recipeName = recipeName,
            recipeThumbnail = recipeThumbnail,
            plannedDate = plannedDate
        )
    }
}
