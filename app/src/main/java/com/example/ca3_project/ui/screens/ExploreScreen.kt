package com.example.ca3_project.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.ca3_project.viewmodel.RecipeViewModel
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState

//Displays a recipe browsing screen with category filters, a mixed selection of featured recipes, and recipe cards showing images, names, categories and cuisines
@Composable
fun ExploreScreen(
    onRecipeClick: (String) -> Unit,
    recipeViewModel: RecipeViewModel = viewModel()
) {
    val recipes by recipeViewModel.recipes.collectAsState()
    val categories = listOf(
        "All",
        "Beef",
        "Chicken",
        "Dessert",
        "Lamb",
        "Pasta",
        "Seafood",
        "Vegan",
        "Vegetarian"
    )

    var selectedCategory by remember {
        mutableStateOf("All")
    }

    LaunchedEffect(selectedCategory) {
        if (selectedCategory == "All") {
            recipeViewModel.loadFeaturedRecipes()
        } else {
            recipeViewModel.loadRecipesByCategory(selectedCategory)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Explore Recipes",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Browse by Category",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            categories.forEach { category ->
                FilterChip(
                    selected = selectedCategory == category,
                    onClick = { selectedCategory = category },
                    label = { Text(category) }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(recipes) { recipe ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { onRecipeClick(recipe.id) }
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        AsyncImage(
                            model = recipe.thumbnail,
                            contentDescription = recipe.name,
                            modifier = Modifier.size(100.dp)
                        )

                        Column {
                            Text(
                                text = recipe.name,
                                style = MaterialTheme.typography.titleMedium
                            )

                            Text(
                                text = recipe.category ?: "Uncategorised"
                            )

                            Text(
                                text = recipe.area ?: "Cuisine unknown"
                            )
                        }
                    }
                }
            }
        }
    }
}