package com.example.samantharecipeapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FavoritesScreen(
    viewModel: RecipeViewModel,
    onBackClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("Favorites")

        Button(onClick = onBackClick) {
            Text("Back")
        }

        LazyColumn {

            items(viewModel.favorites) { recipe ->

                Text(
                    text = recipe.name,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
    }
}