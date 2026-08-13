package com.example.samantharecipeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

// MainActivity is where my app starts.
class MainActivity : ComponentActivity() {

    // Runs when the app starts.
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Sets up my Compose app.
        setContent {

            // Gets my Room database from RecipeDatabase.
            val database =
                RecipeDatabase.getDatabase(applicationContext)

            // Used to move between screens.
            val navController = rememberNavController()

            // Creates my ViewModel.
            val viewModel: RecipeViewModel = viewModel()

            // Connects the database to the ViewModel.
            viewModel.favoriteDao = database.favoriteDao()

            // Sets up my navigation and starts on the home screen.
            NavHost(
                navController = navController,
                startDestination = "home"
            ) {

                // Home screen.
                composable("home") {

                    HomeScreen(
                        viewModel = viewModel,

                        // Opens the recipe that was clicked.
                        onRecipeClick = { recipe: Recipe ->

                            viewModel.selectedRecipe = recipe

                            navController.navigate("details")
                        },

                        // Opens the favorites screen.
                        onFavoritesClick = {

                            viewModel.loadFavorites()

                            navController.navigate("favorites")
                        }
                    )
                }

                // Details screen.
                composable("details") {

                    DetailsScreen(
                        recipe = viewModel.selectedRecipe,
                        viewModel = viewModel,

                        // Goes back to the last screen.
                        onBackClick = {
                            navController.popBackStack()
                        }
                    )
                }

                // Favorites screen.
                composable("favorites") {

                    FavoritesScreen(
                        viewModel = viewModel,

                        // Goes back to the last screen.
                        onBackClick = {
                            navController.popBackStack()
                        }
                    )
                }
            }
        }
    }
}