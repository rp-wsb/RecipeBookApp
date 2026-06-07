package com.example.recipebookapp.database.favorite;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;

import com.example.recipebookapp.database.Recipe;

@Entity(tableName = "favorites",
        foreignKeys = @ForeignKey(entity = Recipe.class,
                parentColumns = "idMeal",
                childColumns = "idMeal",
                onDelete = ForeignKey.CASCADE),
        primaryKeys = {"idMeal", "userId"},
        indices = {@Index(value = {"userId", "idMeal"}, unique = true)})
public class Favorite {

    @NonNull
    @ColumnInfo(name = "userId")
    private String userId;

    @NonNull
    @ColumnInfo(name = "idMeal")
    private int idMeal;

    public Favorite(String userId, int idMeal) {
        this.userId = userId;
        this.idMeal = idMeal;
    }

    @NonNull
    public String getUserId() {
        return userId;
    }

    public void setUserId(@NonNull String userId) {
        this.userId = userId;
    }

    @NonNull
    public int getIdMeal() {
        return idMeal;
    }

    public void setIdMeal(@NonNull int idMeal) {
        this.idMeal = idMeal;
    }

}
