package com.example.recipebookapp.database;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import com.example.recipebookapp.conventer.IngredientsConverter;

import java.util.List;

@Entity(tableName = "recipes")
public class Recipe {

    @PrimaryKey(autoGenerate = true)
    @NonNull
    @ColumnInfo(name = "idMeal")
    public int idMeal;

    @ColumnInfo(name = "category")
    private String category;

    @ColumnInfo(name = "nameMeal")
    private String nameMeal;

    @TypeConverters(IngredientsConverter.class)
    @ColumnInfo(name = "ingredients")
    private List<String> ingredients;

    @ColumnInfo(name = "instruction")
    private String instruction;

    @NonNull
    @ColumnInfo(name = "timeToPrepare")
    private int timeToPrepare;

    @ColumnInfo(name = "level")
    private String level;

    @NonNull
    @ColumnInfo(name = "kcal")
    private int kcal;

    @NonNull
    @ColumnInfo(name = "difficulty")
    private int difficulty;

    @ColumnInfo(name = "imageUrl")
    private String imageUrl;

    public Recipe() {
    }

    @Ignore
    public Recipe(String category, String nameMeal, List<String> ingredients,
                  String instruction, int timeToPrepare, String level,
                  int kcal, int difficulty, String imageUrl) {
        this.category = category;
        this.nameMeal = nameMeal;
        this.ingredients = ingredients;
        this.instruction = instruction;
        this.timeToPrepare = timeToPrepare;
        this.level = level;
        this.kcal = kcal;
        this.difficulty = difficulty;
        this.imageUrl = imageUrl;
    }

    public int getIdMeal() {
        return idMeal;
    }

    public void setIdMeal(int idMeal) {
        this.idMeal = idMeal;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getNameMeal() {
        return nameMeal;
    }

    public void setNameMeal(String nameMeal) {
        this.nameMeal = nameMeal;
    }

    public List<String> getIngredients() {
        return ingredients;
    }

    public void setIngredients(List<String> ingredients) {
        this.ingredients = ingredients;
    }

    public String getInstruction() {
        return instruction;
    }

    public void setInstruction(String instruction) {
        this.instruction = instruction;
    }

    public int getTimeToPrepare() {
        return timeToPrepare;
    }

    public void setTimeToPrepare(int timeToPrepare) {
        this.timeToPrepare = timeToPrepare;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public int getKcal() {
        return kcal;
    }

    public void setKcal(int kcal) {
        this.kcal = kcal;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(int difficulty) {
        this.difficulty = difficulty;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }


}
