package com.example.ca3_project.data.remote

import com.example.ca3_project.model.Recipe
import com.google.gson.annotations.SerializedName

// Data structure that understands the JSON returned by TheMealDB
// MealDB recipe data transfer object

data class MealDto(
    @SerializedName("idMeal")
    val id: String?,

    @SerializedName("strMeal")
    val name: String?,

    @SerializedName("strCategory")
    val category: String?,

    @SerializedName("strArea")
    val area: String?,

    @SerializedName("strInstructions")
    val instructions: String?,

    @SerializedName("strMealThumb")
    val thumbnail: String?,

    @SerializedName("strIngredient1")
    val ingredient1: String?,

    @SerializedName("strIngredient2")
    val ingredient2: String?,

    @SerializedName("strIngredient3")
    val ingredient3: String?,

    @SerializedName("strIngredient4")
    val ingredient4: String?,

    @SerializedName("strIngredient5")
    val ingredient5: String?
) {
    fun toRecipe(): Recipe {
        val ingredients = listOfNotNull(
            ingredient1,
            ingredient2,
            ingredient3,
            ingredient4,
            ingredient5
        ).filter { it.isNotBlank() }

        return Recipe(
            id = id ?: "",
            name = name ?: "Unknown recipe",
            category = category,
            area = area,
            instructions = instructions,
            thumbnail = thumbnail,
            ingredients = ingredients
        )
    }
}