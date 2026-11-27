package com.example.ca3_project.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.ca3_project.model.Recipe

// Displays an individual recipe's image, name, category, cuisine, ingredients and cooking instructions in a scrollable layout

@Composable
fun RecipeDetailsScreen(recipe: Recipe) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        AsyncImage(
            model = recipe.thumbnail,
            contentDescription = recipe.name,
            modifier = Modifier
                .fillMaxWidth()
                .height(240.dp),
            contentScale = ContentScale.Crop
        )

        Text(
            text = recipe.name,
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Category: ${recipe.category ?: "Unknown"}",
            style = MaterialTheme.typography.bodyLarge
        )

        Text(
            text = "Cuisine: ${recipe.area ?: "Unknown"}",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Ingredients",
            style = MaterialTheme.typography.titleLarge
        )

        if (recipe.ingredients.isEmpty()) {
            Text("No ingredients available.")
        } else {
            recipe.ingredients.forEach { ingredient ->
                Text("• $ingredient")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Cooking Instructions",
            style = MaterialTheme.typography.titleLarge
        )

        Text(
            text = recipe.instructions ?: "No instructions available.",
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
