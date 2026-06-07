package com.example.recipebookapp.category;

import android.annotation.SuppressLint;
import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.recipebookapp.R;
import com.example.recipebookapp.database.Recipe;
import com.example.recipebookapp.adapter.RecipeAdapter;
import com.example.recipebookapp.database.RecipeDatabase;

import java.util.List;

public class CategoryRecipesActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private RecipeAdapter recipeAdapter;
    private RecipeDatabase db;
    private TextView categoryTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_recipes);
        db = RecipeDatabase.getDatabase(getApplicationContext());

        recyclerView = findViewById(R.id.recyclerViewCategory);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recipeAdapter = new RecipeAdapter(this);
        recyclerView.setAdapter(recipeAdapter);

        categoryTitle = findViewById(R.id.category_title);

        String categoryName = getIntent().getStringExtra("CATEGORY_NAME");
        if (categoryName != null) {
            categoryTitle.setText(categoryName);
            loadRecipesByCategory(categoryName);
        } else {
            Toast.makeText(this, "Category not found", Toast.LENGTH_SHORT).show();
        }

    }

    @SuppressLint("StaticFieldLeak")
    private void loadRecipesByCategory(String category) {
        new AsyncTask<Void, Void, List<Recipe>>() {
            @Override
            protected List<Recipe> doInBackground(Void... voids) {
                return db.recipeDao().findRecipesByCategory(category);
            }

            @Override
            protected void onPostExecute(List<Recipe> recipes) {
                recipeAdapter.setRecipes(recipes);
            }
        }.execute();
    }
}

