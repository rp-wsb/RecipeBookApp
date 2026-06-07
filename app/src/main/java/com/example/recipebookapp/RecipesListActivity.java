package com.example.recipebookapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.recipebookapp.database.Recipe;
import com.example.recipebookapp.adapter.RecipeAdapter;
import com.example.recipebookapp.database.RecipeDatabase;

import java.util.List;

public class RecipesListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private RecipeAdapter recipeAdapter;
    private RecipeDatabase db;
    private String selectedCategory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_recipes);

        recyclerView = findViewById(R.id.recyclerViewCategory);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        recipeAdapter = new RecipeAdapter(this);
        recyclerView.setAdapter(recipeAdapter);

        db = RecipeDatabase.getDatabase(getApplicationContext());

        if (getIntent().hasExtra("SELECTED_CATEGORY")) {
            selectedCategory = getIntent().getStringExtra("SELECTED_CATEGORY");
            loadRecipes();
        }

        recipeAdapter.setOnItemClickListener(new RecipeAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                Recipe recipe = recipeAdapter.getRecipe(position);
                if (recipe != null) {
                    Intent detailIntent = new Intent(RecipesListActivity.this, DetailActivity.class);
                    detailIntent.putExtra("RECIPE_ID", recipe.getIdMeal());
                    startActivity(detailIntent);
                }
            }
        });

    }

    private void loadRecipes() {
        new Thread(() -> {
            List<Recipe> recipes = db.recipeDao().findRecipesByCategory(selectedCategory);
            runOnUiThread(() -> {
                recipeAdapter.setRecipes(recipes);
            });
        }).start();
    }
}
