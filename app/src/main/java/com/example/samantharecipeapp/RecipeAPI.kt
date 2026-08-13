package com.example.samantharecipeapp

import retrofit2.http.GET
import retrofit2.http.Query

// This interface is used to connect my app to the recipe API.
interface RecipeAPI {

    // GET means I am requesting information from the API.
    // search.php is the API endpoint used to search for recipes.
    @GET("search.php")

    // suspend lets this function run using a coroutine
    // so the API request does not hold up the main screen.

    suspend fun searchRecipes(

        // Query adds the user's search to the API request.
        // "s" is the name that the API uses for the search.
        // search is the value that the user typed into my app.
        @Query("s") search: String

        // RecipeAPIResponse is what I expect the API
        // to send back after the search.
    ): RecipeAPIResponse
}