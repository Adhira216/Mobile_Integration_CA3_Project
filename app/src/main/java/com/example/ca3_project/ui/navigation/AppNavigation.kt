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
import com.example.ca3_project.ui.screens.ExploreScreen
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.foundation.layout.padding
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.compose.material3.Icon
import com.example.ca3_project.ui.screens.FavouritesScreen
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.CalendarMonth
import com.example.ca3_project.ui.screens.MealPlannerScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val recipeViewModel: RecipeViewModel = viewModel()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = currentRoute == "home",
                    onClick = { navController.navigate("home") },
                    icon = { Icon(Icons.Filled.Home, contentDescription = "Home") },
                    label = { Text("Home") }
                )

                NavigationBarItem(
                    selected = currentRoute == "explore",
                    onClick = { navController.navigate("explore") },
                    icon = { Icon(Icons.Filled.Explore, contentDescription = "Explore") },
                    label = { Text("Explore") }
                )

                NavigationBarItem(
                    selected = currentRoute == "favourites",
                    onClick = {
                        navController.navigate("favourites") {
                            launchSingleTop = true
                        }
                    },
                    icon = {
                        Icon(
                            Icons.Filled.Favorite,
                            contentDescription = "Favourites"
                        )
                    },
                    label = {
                        Text("Favourites")
                    }
                )

                NavigationBarItem(
                    selected = currentRoute == "planner",
                    onClick = {
                        navController.navigate("planner") {
                            launchSingleTop = true
                        }
                    },
                    icon = {
                        Icon(
                            Icons.Filled.CalendarMonth,
                            contentDescription = "Meal Planner"
                        )
                    },
                    label = {
                        Text("Planner")
                    }
                )
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("home") {
                HomeScreen(
                    recipeViewModel = recipeViewModel,
                    onRecipeClick = { recipeId ->
                        navController.navigate("recipe/$recipeId")
                    }
                )
            }

            composable("explore") {
                ExploreScreen(
                    recipeViewModel = recipeViewModel,
                    onRecipeClick = { recipeId ->
                        navController.navigate("recipe/$recipeId")
                    }
                )
            }

            composable("favourites") {
                FavouritesScreen(
                    recipeViewModel = recipeViewModel,
                    onRecipeClick = { recipeId ->
                        navController.navigate("recipe/$recipeId")
                    }
                )
            }

            composable("planner") {
                MealPlannerScreen(
                    recipeViewModel = recipeViewModel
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
                        RecipeDetailsScreen(
                            recipe = selectedRecipe!!,
                            viewModel = recipeViewModel
                        )
                    }

                    else -> {
                        Text("Recipe not found.")
                    }
                }
            }
        }
    }
}
