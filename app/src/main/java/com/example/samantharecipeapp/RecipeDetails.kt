package com.example.samantharecipeapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DetailsScreen(
    recipe: Recipe,
    viewModel: RecipeViewModel,
    onBackClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // Shows the recipe information.
        Text(recipe.strMeal)
        Text("Category: " + recipe.strCategory)
        Text("Area: " + recipe.strArea)

        Spacer(modifier = Modifier.height(10.dp))

        Text("Instructions:")
        Text(recipe.strInstructions)

        Spacer(modifier = Modifier.height(10.dp))

        // Saves the recipe to Room.
        Button(
            onClick = {
                viewModel.saveFavorite(recipe)
            }
        ) {
            Text("Save Favorite")
        }

        // Goes back.
        Button(onClick = onBackClick) {
            Text("Back")
        }
    }
}