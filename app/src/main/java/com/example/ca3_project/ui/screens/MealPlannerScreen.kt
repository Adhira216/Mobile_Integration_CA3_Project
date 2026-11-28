package com.example.ca3_project.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.ca3_project.model.PlannedMeal
import com.example.ca3_project.viewmodel.RecipeViewModel
import androidx.compose.foundation.horizontalScroll
import java.util.Calendar
import java.text.SimpleDateFormat
import java.util.Locale

// Displays the weekly meal plan and allows users to add or remove planned meals

@Composable
fun MealPlannerScreen(
    recipeViewModel: RecipeViewModel
) {
    val plannedMeals by recipeViewModel.plannedMeals.collectAsState()
    val favourites by recipeViewModel.favouriteRecipes.collectAsState()

    val dates = remember {
        val calendar = Calendar.getInstance()

        (0..6).map {
            val date = calendar.time
            calendar.add(Calendar.DAY_OF_YEAR, 1)
            date
        }
    }

    var selectedDate by remember { mutableStateOf(dates.first()) }

    val dateFormatter = SimpleDateFormat("EEE, d MMM", Locale.getDefault())
    val storageFormatter = SimpleDateFormat("yyyy-MM-dd", Locale.US)

    var showAddDialog by remember { mutableStateOf(false) }
    val mealsForSelectedDate = plannedMeals.filter {
        it.plannedDate == storageFormatter.format(selectedDate)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Meal Planner",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Choose a day",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            dates.forEach { date ->
                FilterChip(
                    selected = selectedDate == date,
                    onClick = { selectedDate = date },
                    label = {
                        Text(dateFormatter.format(date))
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Planned meals",
                style = MaterialTheme.typography.titleLarge
            )

            Button(onClick = { showAddDialog = true }) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = "Add meal"
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text("Add meal")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (mealsForSelectedDate.isEmpty()) {
            Text(
                text = "No meals planned for this day yet.",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(vertical = 16.dp)
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(mealsForSelectedDate, key = { it.id }) { meal ->
                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            AsyncImage(
                                model = meal.recipeThumbnail,
                                contentDescription = meal.recipeName,
                                modifier = Modifier.size(80.dp),
                                contentScale = ContentScale.Crop
                            )

                            Spacer(modifier = Modifier.width(12.dp))

                            Text(
                                text = meal.recipeName,
                                style = MaterialTheme.typography.titleMedium,
                                modifier = Modifier.weight(1f)
                            )

                            IconButton(
                                onClick = {
                                    recipeViewModel.removePlannedMeal(meal)
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Delete,
                                    contentDescription = "Remove planned meal",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = {
                Text("Add a meal")
            },
            text = {
                if (favourites.isEmpty()) {
                    Text("Save some favourite recipes before adding them to your meal plan.")
                } else {
                    Column(
                        modifier = Modifier
                            .heightIn(max = 350.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        favourites.forEach { recipe ->
                            TextButton(
                                onClick = {
                                    recipeViewModel.addPlannedMeal(
                                        PlannedMeal(
                                            recipeId = recipe.id,
                                            recipeName = recipe.name,
                                            recipeThumbnail = recipe.thumbnail,
                                            plannedDate = storageFormatter.format(selectedDate)
                                        )
                                    )
                                    showAddDialog = false
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = recipe.name,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = { showAddDialog = false }
                ) {
                    Text("Close")
                }
            }
        )
    }
}
