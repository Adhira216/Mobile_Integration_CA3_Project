package com.example.ca3_project.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.ca3_project.model.Recipe
import com.example.ca3_project.viewmodel.RecipeViewModel
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.ui.graphics.graphicsLayer

// Displays an individual recipe's image, name, category, cuisine, ingredients and cooking instructions in a scrollable layout

@Composable
fun RecipeDetailsScreen(
    recipe: Recipe,
    viewModel: RecipeViewModel
) {
    val isFavourite by viewModel.isFavourite(recipe.id)
        .collectAsState(initial = false)

    val heartScale by animateFloatAsState(
        targetValue = if (isFavourite) 1.3f else 1f,
        animationSpec = spring(),
        label = "heartScale"
    )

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

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = recipe.name,
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.weight(1f)
            )

            IconButton(
                onClick = {
                    if (isFavourite) {
                        viewModel.removeFavourite(recipe.id)
                    } else {
                        viewModel.addFavourite(recipe)
                    }
                }
            ) {
                Icon(
                    imageVector = if (isFavourite) {
                        Icons.Filled.Favorite
                    } else {
                        Icons.Filled.FavoriteBorder
                    },
                    contentDescription = if (isFavourite) {
                        "Remove from favourites"
                    } else {
                        "Add to favourites"
                    },
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.graphicsLayer {
                        scaleX = heartScale
                        scaleY = heartScale
                    }
                )
            }
        }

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
