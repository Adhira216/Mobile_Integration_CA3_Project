package com.example.ca3_project.model

// Represent a recipe returned by TheMealDB API
// Recipe data model

data class Recipe(
    val id: String,
    val name: String,
    val category: String?,
    val area: String?,
    val instructions: String?,
    val thumbnail: String?,
    val ingredients: List<String> = emptyList()
)