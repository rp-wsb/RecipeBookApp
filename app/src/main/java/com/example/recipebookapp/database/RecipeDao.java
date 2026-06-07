package com.example.recipebookapp.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface RecipeDao {

    // Insert a single recipe
    @Insert
    long insertRecipe(Recipe recipe);

    // Insert multiple recipes
    @Insert
    void insertRecipes(List<Recipe> recipes);

    // Delete a recipe
    @Delete
    void deleteRecipe(Recipe recipe);

    // Get all recipes
    @Query("SELECT * FROM recipes")
    List<Recipe> getAllRecipes();

    // Get a single recipe by its ID
    @Query("SELECT * FROM recipes WHERE idMeal = :id")
    Recipe getRecipeById(int id);

    // Example of a query to find recipes by category
    @Query("SELECT * FROM recipes WHERE category LIKE :category")
    List<Recipe> findRecipesByCategory(String category);

    @Query("SELECT * FROM recipes WHERE ingredients IN (:ingredients)")
    List<Recipe> findRecipesWithExactIngredients(List<String> ingredients);

    @Query("SELECT * FROM recipes WHERE nameMeal LIKE :name " +
            "AND (category LIKE :category OR :category = '%') " +
            "AND kcal BETWEEN :minCalories AND :maxCalories " +
            "AND timeToPrepare BETWEEN :minPrepTime AND :maxPrepTime " +
            "AND (ingredients LIKE :ingredients)")
    List<Recipe> searchRecipes(String name, String category, int minCalories, int maxCalories,
                               int minPrepTime, int maxPrepTime, String ingredients);

    @Query("SELECT * FROM recipes ORDER BY RANDOM() LIMIT :limit")
    List<Recipe> getRandomDishes(int limit);

    @Update
    void update(Recipe recipe);
}
