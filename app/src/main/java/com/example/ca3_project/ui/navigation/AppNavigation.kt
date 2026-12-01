package com.example.ca3_project.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.PermanentDrawerSheet
import androidx.compose.material3.PermanentNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import com.example.ca3_project.ui.screens.ExploreScreen
import com.example.ca3_project.ui.screens.FavouritesScreen
import com.example.ca3_project.ui.screens.HomeScreen
import com.example.ca3_project.ui.screens.MealPlannerScreen
import com.example.ca3_project.ui.screens.RecipeDetailsScreen
import com.example.ca3_project.viewmodel.RecipeViewModel

private data class NavigationItem(
    val route: String,
    val label: String,
    val icon: ImageVector
)

private val navigationItems = listOf(
    NavigationItem("home", "Home", Icons.Filled.Home),
    NavigationItem("explore", "Explore", Icons.Filled.Explore),
    NavigationItem("favourites", "Favourites", Icons.Filled.Favorite),
    NavigationItem("planner", "Planner", Icons.Filled.CalendarMonth)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(windowSizeClass: WindowSizeClass) {
    val navController = rememberNavController()
    val recipeViewModel: RecipeViewModel = viewModel()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    when (windowSizeClass.widthSizeClass) {
        WindowWidthSizeClass.Compact -> {
            Scaffold(
                bottomBar = {
                    NavigationBar {
                        navigationItems.forEach { item ->
                            NavigationBarItem(
                                selected = currentRoute == item.route,
                                onClick = {
                                    navController.navigate(item.route) {
                                        launchSingleTop = true
                                    }
                                },
                                icon = {
                                    Icon(
                                        item.icon,
                                        contentDescription = item.label
                                    )
                                },
                                label = { Text(item.label) }
                            )
                        }
                    }
                }
            ) { innerPadding ->
                AppNavHost(
                    navController,
                    recipeViewModel,
                    Modifier.padding(innerPadding)
                )
            }
        }

        WindowWidthSizeClass.Medium -> {
            Row(modifier = Modifier.fillMaxSize()) {
                NavigationRail {
                    navigationItems.forEach { item ->
                        NavigationRailItem(
                            selected = currentRoute == item.route,
                            onClick = {
                                navController.navigate(item.route) {
                                    launchSingleTop = true
                                }
                            },
                            icon = {
                                Icon(
                                    item.icon,
                                    contentDescription = item.label
                                )
                            },
                            label = { Text(item.label) }
                        )
                    }
                }

                Scaffold(
                    modifier = Modifier.weight(1f)
                ) { innerPadding ->
                    AppNavHost(
                        navController,
                        recipeViewModel,
                        Modifier.padding(innerPadding)
                    )
                }
            }
        }

        WindowWidthSizeClass.Expanded -> {
            PermanentNavigationDrawer(
                drawerContent = {
                    PermanentDrawerSheet {
                        Column(
                            modifier = Modifier
                                .width(240.dp)
                                .padding(12.dp)
                        ) {
                            navigationItems.forEach { item ->
                                NavigationDrawerItem(
                                    selected = currentRoute == item.route,
                                    onClick = {
                                        navController.navigate(item.route) {
                                            launchSingleTop = true
                                        }
                                    },
                                    icon = {
                                        Icon(
                                            item.icon,
                                            contentDescription = item.label
                                        )
                                    },
                                    label = { Text(item.label) }
                                )
                            }
                        }
                    }
                }
            ) {
                Scaffold { innerPadding ->
                    AppNavHost(
                        navController,
                        recipeViewModel,
                        Modifier.padding(innerPadding)
                    )
                }
            }
        }

        else -> {
            Scaffold(
                bottomBar = {
                    NavigationBar {
                        navigationItems.forEach { item ->
                            NavigationBarItem(
                                selected = currentRoute == item.route,
                                onClick = {
                                    navController.navigate(item.route) {
                                        launchSingleTop = true
                                    }
                                },
                                icon = {
                                    Icon(
                                        item.icon,
                                        contentDescription = item.label
                                    )
                                },
                                label = { Text(item.label) }
                            )
                        }
                    }
                }
            ) { innerPadding ->
                AppNavHost(
                    navController,
                    recipeViewModel,
                    Modifier.padding(innerPadding)
                )
            }
        }
    }
}

@Composable
private fun AppNavHost(
    navController: NavHostController,
    recipeViewModel: RecipeViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = modifier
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
