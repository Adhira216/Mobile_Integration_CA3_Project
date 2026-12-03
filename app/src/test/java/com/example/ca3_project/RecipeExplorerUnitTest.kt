package com.example.ca3_project

import com.example.ca3_project.model.Recipe
import com.example.ca3_project.model.PlannedMeal
import org.junit.Test

import org.junit.Assert.*

class RecipeExplorerUnitTest {
    // Checks that a recipe is created with the correct details
    @Test
    fun recipe_isCreatedCorrectly() {
        val recipe = Recipe(
            id = "52772",
            name = "Teriyaki Chicken",
            category = "Chicken",
            area = "Japanese",
            instructions = "Cook the chicken with teriyaki sauce.",
            thumbnail = "https://example.com/image.jpg",
            ingredients = listOf("Chicken", "Soy Sauce")
        )
        assertEquals("52772", recipe.id)
        assertEquals("Teriyaki Chicken", recipe.name)
        assertEquals("Chicken", recipe.category)
        assertEquals("Japanese", recipe.area)
        assertEquals(2, recipe.ingredients.size)
    }

    // Checks that a planned meal stores the correct recipe information
    @Test
    fun plannedMeal_isCreatedCorrectly() {
        val meal = PlannedMeal(
            id = 1,
            recipeId = "52772",
            recipeName = "Teriyaki Chicken",
            recipeThumbnail = "https://example.com/image.jpg",
            plannedDate = "2026-12-03"
        )
        assertEquals(1, meal.id)
        assertEquals("52772", meal.recipeId)
        assertEquals("Teriyaki Chicken", meal.recipeName)
        assertEquals("2026-12-03", meal.plannedDate)
    }

    // Checks that a recipe correctly stores its list of ingredients
    @Test
    fun recipe_storesIngredientsCorrectly() {
        val ingredients = listOf("Chicken", "Soy Sauce", "Honey")

        val recipe = Recipe(
            id = "52772",
            name = "Teriyaki Chicken",
            category = "Chicken",
            area = "Japanese",
            instructions = "Cook the chicken.",
            thumbnail = null,
            ingredients = ingredients
        )
        assertEquals(3, recipe.ingredients.size)
        assertTrue(recipe.ingredients.contains("Chicken"))
        assertTrue(recipe.ingredients.contains("Honey"))
    }

    // Checks that an empty recipe list is recognised correctly
    @Test
    fun emptyRecipeList_isEmpty() {
        val recipes = emptyList<Recipe>()
        assertTrue(recipes.isEmpty())
        assertEquals(0, recipes.size)
    }

    // Checks that a planned meal stores the correct planned date
    @Test
    fun plannedMeal_storesCorrectDate() {
        val meal = PlannedMeal(
            id = 2,
            recipeId = "52874",
            recipeName = "Chicken Curry",
            recipeThumbnail = null,
            plannedDate = "2026-12-04"
        )
        assertEquals("2026-12-04", meal.plannedDate)
    }
}