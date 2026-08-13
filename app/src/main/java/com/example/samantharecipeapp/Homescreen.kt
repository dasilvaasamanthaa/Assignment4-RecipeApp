package com.example.samantharecipeapp

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource

@Composable
fun HomeScreen(
    viewModel: RecipeViewModel,
    onRecipeClick: (Recipe) -> Unit,
    onFavoritesClick: () -> Unit
) {

    var search by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // Shows the recipe logo.
        Image(
            painter = painterResource(id = R.drawable.recipelogo),
            contentDescription = "Recipe Logo",
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
        )

        Text("Recipe App")

        // Search box.
        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            label = { Text("Search Recipe") }
        )

        // Search button.
        Button(
            onClick = {
                viewModel.searchRecipes(search)
            }
        ) {
            Text("Search")
        }

        // Opens saved favorites.
        Button(
            onClick = onFavoritesClick
        ) {
            Text("Favorites")
        }

        // Shows the recipes from the API.
        LazyColumn {

            items(viewModel.recipes) { recipe ->

                Text(
                    text = recipe.strMeal,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            onRecipeClick(recipe)
                        }
                        .padding(15.dp)
                )
            }
        }
    }
}