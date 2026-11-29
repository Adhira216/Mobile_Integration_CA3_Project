package com.example.ca3_project

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ca3_project.ui.theme.CA3_ProjectTheme
import com.example.ca3_project.ui.navigation.AppNavigation
import com.example.ca3_project.viewmodel.RecipeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val recipeViewModel: RecipeViewModel = viewModel()
            val isDarkMode by recipeViewModel.isDarkMode.collectAsState()

            CA3_ProjectTheme(
                darkTheme = isDarkMode
            ) {
                AppNavigation()
            }
        }
    }
}