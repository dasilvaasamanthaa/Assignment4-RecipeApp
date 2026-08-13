package com.example.samantharecipeapp

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

// DAO means Data Access Object.
// how the app accesses the favorites database.
@Dao
interface FavoriteDao {

    // Insert is used to add a favorite recipe to the database.
    // IGNORE means if the recipe is already saved, it will just
    // ignore it instead of trying to add the same recipe again.
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addFavorite(recipe: FavoriteRecipe)

    // Query is used to get information from the database.
    // SELECT * means get everything from the FavoriteRecipe table.
    // suspend lets the database work run without holding up the app.
    @Query("SELECT * FROM FavoriteRecipe")
    suspend fun getFavorites(): List<FavoriteRecipe>
}