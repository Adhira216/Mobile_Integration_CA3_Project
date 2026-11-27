package com.example.ca3_project.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ca3_project.ui.screens.HomeScreen
import com.example.ca3_project.ui.screens.RecipeDetailsScreen
import com.example.ca3_project.viewmodel.RecipeViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val recipeViewModel: RecipeViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(
                recipeViewModel = recipeViewModel,
                onRecipeClick = { recipeId ->
                    navController.navigate("recipe/$recipeId")
                }
            )
        }

        composable(
            route = "recipe/{recipeId}",
            arguments = listOf(
                navArgument("recipeId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val recipeId = backStackEntry.arguments?.getString("recipeId")
            val selectedRecipe by recipeViewModel.selectedRecipe.collectAsState()
            val isLoading by recipeViewModel.isLoading.collectAsState()
            val error by recipeViewModel.error.collectAsState()

            LaunchedEffect(recipeId) {
                recipeId?.let {
                    recipeViewModel.loadRecipeById(it)
                }
            }

            when {
                isLoading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                error != null -> {
                    Text(error ?: "Unable to load recipe.")
                }

                selectedRecipe != null -> {
                    RecipeDetailsScreen(recipe = selectedRecipe!!)
                }

                else -> {
                    Text("Recipe not found.")
                }
            }
        }
    }
}
