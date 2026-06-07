package com.example.recipebookapp.database.favorite;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.RewriteQueriesToDropUnusedColumns;
import androidx.room.RoomWarnings;

import com.example.recipebookapp.database.Recipe;

import java.util.List;

@Dao
public interface FavoriteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertFavorite(Favorite favorite);

    @Query("DELETE FROM favorites WHERE userId = :userId AND idMeal = :idMeal")
    void deleteFavorite(String userId, int idMeal);

    @Query("SELECT * FROM favorites WHERE userId = :userId AND idMeal = :idMeal")
    Favorite getFavorite(String userId, int idMeal);


    @SuppressWarnings(RoomWarnings.CURSOR_MISMATCH)
    @RewriteQueriesToDropUnusedColumns
    @Query("SELECT * FROM recipes INNER JOIN favorites ON recipes.idMeal = favorites.idMeal WHERE favorites.userId = :userId")
    LiveData<List<Recipe>> getUserFavorites(String userId);
}
