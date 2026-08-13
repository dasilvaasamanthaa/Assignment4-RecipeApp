package com.example.samantharecipeapp

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

// The ViewModel holds my app's data and functions.
// It keeps the main app logic separate from my screens.
class RecipeViewModel : ViewModel() {

    // Stores the recipes that come back from the API.
    // mutableStateListOf means the list can change
    // and Compose can update the screen when it changes.
    val recipes = mutableStateListOf<Recipe>()

    // Stores the recipes that were saved as favorites.
    val favorites = mutableStateListOf<FavoriteRecipe>()

    // Stores the recipe that the user clicked.
    // lateinit means I will give it a value later
    // when the user selects a recipe.
    lateinit var selectedRecipe: Recipe

    // Gives the ViewModel access to the FavoriteDao.
    // I use the DAO to save and load recipes from Room.
    lateinit var favoriteDao: FavoriteDao

    // This function searches for recipes using the API.
    fun searchRecipes(search: String) {

        // viewModelScope.launch starts a coroutine.
        // This lets the API call run without holding up the main screen.
        viewModelScope.launch {

            // try attempts to run this code.
            try {

                // Calls my API and sends it what the user searched for.
                // The result stores the response that comes back.
                val result =
                    RetrofitInstance.api.searchRecipes(search)

                // Clears the old search results.
                recipes.clear()

                // Checks that the API actually returned recipes.
                if (result.meals != null) {

                    // Adds all the recipes from the API
                    // into the recipes list.
                    recipes.addAll(result.meals)
                }

                // catch runs if something goes wrong in the try section.
            } catch (e: Exception) {

                // Prints the error so I can see what went wrong.
                println("API ERROR: " + e.message)
            }
        }
    }

    // This function saves a recipe as a favorite.
    fun saveFavorite(recipe: Recipe) {

        // Starts a coroutine for the database work.
        viewModelScope.launch {

            // Makes a FavoriteRecipe using the information
            // from the Recipe that the user selected.
            val favorite = FavoriteRecipe(
                id = recipe.idMeal,
                name = recipe.strMeal,
                category = recipe.strCategory,
                area = recipe.strArea,
                instructions = recipe.strInstructions,
                image = recipe.strMealThumb
            )

            // Uses the DAO to save it into my Room database.
            favoriteDao.addFavorite(favorite)
        }
    }

    // This function loads my saved favorites from Room.
    fun loadFavorites() {

        // Starts a coroutine for the database work.
        viewModelScope.launch {

            // Clears the current list before loading it again.
            favorites.clear()

            // Gets the favorites from Room and adds them
            // to the favorites list.
            favorites.addAll(
                favoriteDao.getFavorites()
            )
        }
    }
}