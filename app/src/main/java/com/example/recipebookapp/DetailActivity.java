package com.example.recipebookapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.recipebookapp.database.Recipe;
import com.example.recipebookapp.database.RecipeDatabase;
import com.example.recipebookapp.database.favorite.Favorite;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class DetailActivity extends AppCompatActivity {
    private TextView category;
    private Recipe currentRecipe;
    private String userId;
    private TextView instruction;
    private TextView timeToPrepare;
    private TextView nameMeal;
    private TextView ingredients;
    private TextView difficulty;
    private TextView kcal;
    private ImageView detailRecipeImage;
    private ToggleButton favoriteButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        initializeViews();

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user != null) {
            userId = user.getUid();
        }


        Intent intent = getIntent();
        int idMeal = intent.getIntExtra("RECIPE_ID", -1);

        if (idMeal != -1) {
            try {
                new FetchRecipeTask().execute(idMeal);
                checkIfFavorite(idMeal);
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(DetailActivity.this, "Error loading recipe details", Toast.LENGTH_LONG).show();
            }
        } else {
            Toast.makeText(DetailActivity.this, "No recipe ID found", Toast.LENGTH_LONG).show();
        }

        favoriteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    toggleFavorite();
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(DetailActivity.this, "Error toggling favorite", Toast.LENGTH_LONG).show();
                }
            }
        });

    }

    private void toggleFavorite() {
        Log.d("DetailActivity", "toggleFavorite called");
        if (currentRecipe != null && userId != null) {
            Log.d("DetailActivity", "Executing ToggleFavoriteTask");
            new ToggleFavoriteTask().execute(currentRecipe.getIdMeal());
        } else {
            if (currentRecipe == null) {
                Log.d("FavoriteButton", "currentRecipe is null");
            }
            if (userId == null) {
                Log.d("FavoriteButton", "userId is null");
            }
        }
    }



    @SuppressLint("StaticFieldLeak")
    private void checkIfFavorite(int idMeal) {
        new AsyncTask<Integer, Void, Boolean>() {
            @Override
            protected Boolean doInBackground(Integer... integers) {
                RecipeDatabase db = RecipeDatabase.getDatabase(getApplicationContext());
                Favorite favorite = db.favoriteDao().getFavorite(userId, idMeal);
                return favorite != null;
            }

            @Override
            protected void onPostExecute(Boolean isFavorite) {
                favoriteButton.setChecked(isFavorite);
            }
        }.execute(idMeal);
    }

    @SuppressLint("StaticFieldLeak")
    private class ToggleFavoriteTask extends AsyncTask<Integer, Void, Boolean> {
        private boolean isAdding;

        @Override
        protected Boolean doInBackground(Integer... integers) {
            Log.d("ToggleFavoriteTask", "TEstowanie do in ");
            try {
                RecipeDatabase db = RecipeDatabase.getDatabase(getApplicationContext());
                int idMeal = integers[0];
                Favorite favorite = db.favoriteDao().getFavorite(userId, idMeal);
                if (favorite == null) {
                    Log.d("ToggleFavoriteTask", "Adding to favorites");
                    db.favoriteDao().insertFavorite(new Favorite(userId, idMeal));
                    isAdding = true;
                    return true;
                } else {
                    Log.d("ToggleFavoriteTask", "Removing from favorites");
                    db.favoriteDao().deleteFavorite(userId, idMeal);
                    isAdding = false;
                    return false;
                }
            } catch (Exception e) {
                Log.e("ToggleFavoriteTask", "Error: " + e.getMessage(), e);
                return null;
            }
        }

        @Override
        protected void onPostExecute(Boolean isNowFavorite) {
            if (isNowFavorite != null) {
                favoriteButton.setChecked(isNowFavorite);
                String message = isAdding ? "Added to favorites" : "Removed from favorites";
                runOnUiThread(() -> Toast.makeText(DetailActivity.this, message, Toast.LENGTH_SHORT).show());
            } else {
                runOnUiThread(() -> Toast.makeText(DetailActivity.this, "Error in processing favorite", Toast.LENGTH_SHORT).show());
            }
        }
    }

    @SuppressLint("StaticFieldLeak")
    private class FetchRecipeTask extends AsyncTask<Integer, Void, Recipe> {
        @Override
        protected Recipe doInBackground(Integer... integers) {
            try {
                RecipeDatabase db = RecipeDatabase.getDatabase(getApplicationContext());
                return db.recipeDao().getRecipeById(integers[0]);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        @Override
        protected void onPostExecute(Recipe recipe) {
            super.onPostExecute(recipe);
            if (recipe != null) {
                currentRecipe = recipe;
                displayRecipeDetails(recipe);
            } else {
                Toast.makeText(DetailActivity.this, "Recipe not found", Toast.LENGTH_LONG).show();
            }
        }
    }


    private void displayRecipeDetails(Recipe recipe) {
        if (recipe.getCategory() != null) {
            category.setText(recipe.getCategory());
        }

        if (recipe.getNameMeal() != null) {
            nameMeal.setText(recipe.getNameMeal());
        }

        timeToPrepare.setText(String.valueOf(recipe.getTimeToPrepare()));

        if (recipe.getIngredients() != null) {
            ingredients.setText(String.join(", ", recipe.getIngredients()));
        }

        kcal.setText(String.valueOf(recipe.getKcal()));
        difficulty.setText(String.valueOf(recipe.getDifficulty()));


        if (recipe.getInstruction() != null) {
            instruction.setText(recipe.getInstruction());
        }

        if (recipe.getImageUrl() != null) {
            displayImage(recipe.getImageUrl());
        }
    }


    private void displayImage(String imageUrl) {
        Glide.with(this)
                .load(imageUrl)
                .into(detailRecipeImage);
    }

    private void initializeViews() {
        category = findViewById(R.id.category);
        instruction = findViewById(R.id.instruction);
        timeToPrepare = findViewById(R.id.timeToPrepare);
        nameMeal = findViewById(R.id.nameMeal);
        ingredients = findViewById(R.id.ingredients);
        difficulty = findViewById(R.id.difficultyLevel);
        kcal = findViewById(R.id.kcal);
        detailRecipeImage = findViewById(R.id.imgItem);
        favoriteButton = findViewById(R.id.favoriteButton);
    }
}

