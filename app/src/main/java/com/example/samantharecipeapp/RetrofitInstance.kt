package com.example.samantharecipeapp

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// This object sets up Retrofit so my app can connect to the recipe API.
// object means there is only one RetrofitInstance used in my app.
object RetrofitInstance {

    // This is the main URL for TheMealDB API.
    // const val means this value stays the same and does not change.
    // private means it is only used inside this object.
    private const val BASE_URL =
        "https://www.themealdb.com/api/json/v1/1/"

    // Creates the connection to my RecipeAPI.
    val api: RecipeAPI = Retrofit.Builder()

        // Tells Retrofit the main URL to use.
        .baseUrl(BASE_URL)

        // Gson converts the JSON data from the API
        // into my Kotlin objects, like Recipe.
        .addConverterFactory(GsonConverterFactory.create())

        // Builds the Retrofit connection.
        .build()

        // Creates my RecipeAPI so I can use its functions,
        // like searchRecipes.
        .create(RecipeAPI::class.java)
}