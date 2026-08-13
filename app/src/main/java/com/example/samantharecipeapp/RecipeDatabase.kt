package com.example.samantharecipeapp

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// Sets up the Room database.
@Database(
    entities = [FavoriteRecipe::class],
    version = 1
)
abstract class RecipeDatabase : RoomDatabase() {

    // Gives access to the favorites DAO.
    abstract fun favoriteDao(): FavoriteDao

    companion object {

        // Creates the database.
        fun getDatabase(context: Context): RecipeDatabase {

            return Room.databaseBuilder(
                context,
                RecipeDatabase::class.java,
                "recipe_database"
            ).build()
        }
    }
}