package com.example.samantharecipeapp

import androidx.room.Entity
import androidx.room.PrimaryKey

// Entity tells Room to make this a database table.
@Entity

// A data class is used to store information.
// This one stores the information for a favorite recipe.
data class FavoriteRecipe(

    // Primary key gives each recipe its own unique ID.
    // This helps Room tell each recipe apart.
    @PrimaryKey
    val id: String,

    // Stores the recipe name.
    val name: String,

    // Stores the recipe category.
    val category: String,

    // Stores where the recipe is from.
    val area: String,

    // Stores the cooking instructions.
    val instructions: String,

    // Stores the recipe image link.
    val image: String
)