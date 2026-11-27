package com.example.ca3_project.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ca3_project.data.repository.RecipeRepository
import com.example.ca3_project.model.Recipe
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

// Manages recipe data, API requests, loading states and errors, providing the information that our app's screens need

class RecipeViewModel : ViewModel() {
    private val repository = RecipeRepository()
    private val _recipes = MutableStateFlow<List<Recipe>>(emptyList())
    val recipes: StateFlow<List<Recipe>> = _recipes
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error
    private val _selectedRecipe = MutableStateFlow<Recipe?>(null)
    val selectedRecipe: StateFlow<Recipe?> = _selectedRecipe

    fun searchRecipes(query: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                _recipes.value = repository.searchRecipes(query)
            } catch (e: Exception) {
                _error.value = "Unable to load recipes. Please try again."
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun loadFeaturedRecipes() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                _recipes.value = repository.getFeaturedRecipes()
            } catch (e: Exception) {
                _error.value = "Unable to load recipes. Please try again."
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun loadRecipesByCategory(category: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                _recipes.value = repository.getRecipesByCategory(category)
            } catch (e: Exception) {
                _error.value = "Unable to load recipes. Please try again."
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun loadRecipeById(id: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                _selectedRecipe.value = repository.getRecipeById(id)
            } catch (e: Exception) {
                _error.value = "Unable to load recipe details. Please try again."
            } finally {
                _isLoading.value = false
            }
        }
    }
}