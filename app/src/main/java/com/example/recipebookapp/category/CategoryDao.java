package com.example.recipebookapp.category;

import androidx.room.Dao;
import androidx.room.Query;

import java.util.List;

@Dao
public interface CategoryDao {
    @Query("SELECT DISTINCT category FROM recipes")
    List<String> getAllCategories();
}
