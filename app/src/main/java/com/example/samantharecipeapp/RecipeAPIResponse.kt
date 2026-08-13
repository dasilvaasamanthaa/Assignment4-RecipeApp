package com.example.samantharecipeapp

// This data class stores the response that comes back from the API.
data class RecipeAPIResponse(

    // meals is the list of recipes that the API sends back.
    // List<Recipe> means it contains Recipe objects.
    // The ? means it can also be null if no recipes are found.
    val meals: List<Recipe>?
)
