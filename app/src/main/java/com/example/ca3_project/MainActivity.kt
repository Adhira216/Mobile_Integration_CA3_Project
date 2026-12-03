package com.example.ca3_project

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import com.example.ca3_project.ui.theme.CA3_ProjectTheme
import com.example.ca3_project.ui.navigation.AppNavigation
import com.example.ca3_project.viewmodel.RecipeViewModel
import android.util.Log

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
            val windowSizeClass = calculateWindowSizeClass(this@MainActivity)
            Log.d("ScreenSize", "Width class: ${windowSizeClass.widthSizeClass}")
            val recipeViewModel: RecipeViewModel = viewModel()
            val isDarkMode by recipeViewModel.isDarkMode.collectAsState()

            CA3_ProjectTheme(
                darkTheme = isDarkMode
            ) {
                AppNavigation(
                    windowSizeClass = windowSizeClass
                )
            }
        }
    }
}