package com.example.recipebookapp.conventer;

import androidx.room.TypeConverter;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;

import java.lang.reflect.Type;
import java.util.List;

public class IngredientsConverter {
    @TypeConverter
    public static String fromIngredientsList(List<String> ingredients) {
        return new Gson().toJson(ingredients);
    }

    @TypeConverter
    public static List<String> toIngredientsList(String ingredientsString) {
        Type listType = new TypeToken<List<String>>() {}.getType();
        return new Gson().fromJson(ingredientsString, listType);
    }
}
