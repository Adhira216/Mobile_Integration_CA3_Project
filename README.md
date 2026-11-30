# Recipe Explorer

## Overview
Recipe Explorer is an Android recipe application developed using **Kotlin** and **Jetpack Compose**. It allows users to discover recipes, explore different food categories, view recipe instructions, save favourites and organise meals using a weekly meal planner.

## Main Features
### Home Screen and Recipe Search
- Displays a selection of featured recipes.  
- Allows users to search for recipes by name.  
- Retrieves recipe information from TheMealDB API.  
### Explore Recipes
- Allows users to browse recipes by food category.
- Displays recipe images and information.  
- Provides access to individual recipe details.  
### Recipe Details
- Displays recipe names, images, categories, areas and cooking instructions.  
- Shows ingredient information.  
- Includes an animated favourite button.  
### Favourites
- Allows users to save their favourite recipes.  
- Displays saved recipes in a dedicated screen.  
- Allows users to remove recipes from their favourites.  
### Weekly Meal Planner
- Allows users to plan meals across the next seven days.  
- Enables users to add favourite recipes to selected dates.  
- Displays planned meals and allows them to be removed.  
### Dark Mode
- Provides a dark mode setting.  
- Saves the user's preference so it remains active when the application is reopened.  

## Technologies and Concepts Used

|     Technology                 |     Purpose                                                               |
|--------------------------------|---------------------------------------------------------------------------|
|     Kotlin                     |     Main programming language                                             |
|     Jetpack Compose            |     Declarative user interface development                                |
|     Material Design 3          |     UI components and styling                                             |
|     Retrofit                   |     Communication with TheMealDB API                                      |
|     Coil                       |     Loading recipe images from   URLs                                     |
|     Room Database              |     Local storage of favourite recipes and   planned meals                |
|     DataStore                  |     Persistent storage of user   preferences                              |
|     ViewModel and StateFlow    |     Managing and observing application UI   state                         |
|     Navigation Compose         |     Navigation between   application screens                              |
|     Coroutines                 |     Handling asynchronous operations                                      |
|     Logging                    |     Android Logcat used to   monitor application operations and errors    |
|     Compose Animation          |     Animated favourite button interaction                                 |

## Testing
### Android Emulators
- The application was tested using **Pixel 7** and **Pixel 4** Android emulators to check functionality and screen size compatibility.  
- Recipe searching, category browsing, favourites, meal planning and dark mode persistence were tested successfully.  

## External API
### TheMealDB API 
- The application uses to retrieve recipe information, ingredients, instructions and images.
- **Source:** https://www.themealdb.com/api.php
