package com.example.recipebookapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.recipebookapp.adapter.CategoryAdapter;
import com.example.recipebookapp.adapter.DishAdapter;
import com.example.recipebookapp.category.Category;
import com.example.recipebookapp.database.Recipe;
import com.example.recipebookapp.database.RecipeDatabase;
import com.example.recipebookapp.login.LoginActivity;
import com.google.firebase.auth.FirebaseAuth;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements CategoryAdapter.OnCategoryClickListener {

    private RecyclerView categoryRecyclerView, dishesRecyclerView;
    private RecipeDatabase db;
    private CategoryAdapter categoryAdapter;
    private DishAdapter dishAdapter;

    @SuppressLint("StaticFieldLeak")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        net.sqlcipher.database.SQLiteDatabase.loadLibs(this);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        db = RecipeDatabase.getDatabase(getApplicationContext());

        setupRecyclerViews();

        loadCategories();
        loadRandomDishes(6);

    }


    private void setupRecyclerViews() {
        categoryRecyclerView = findViewById(R.id.rv_main_category);
        categoryRecyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        categoryAdapter = new CategoryAdapter(this, new ArrayList<>(), this);
        categoryRecyclerView.setAdapter(categoryAdapter);

        dishesRecyclerView = findViewById(R.id.rv_sub_category);
        dishesRecyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        dishAdapter = new DishAdapter(this, new ArrayList<>());
        dishesRecyclerView.setAdapter(dishAdapter);

        dishAdapter.setOnDishClickListener(new DishAdapter.OnDishClickListener() {
            @Override
            public void onDishClick(int position) {
                Recipe selectedDish = dishAdapter.getDishAt(position);
                if (selectedDish != null) {
                    Intent detailIntent = new Intent(MainActivity.this, DetailActivity.class);
                    detailIntent.putExtra("RECIPE_ID", selectedDish.getIdMeal());
                    startActivity(detailIntent);
                }
            }
        });

    }



    @SuppressLint("StaticFieldLeak")
    private void loadCategories() {
        new AsyncTask<Void, Void, List<String>>() {
            @Override
            protected List<String> doInBackground(Void... voids) {
                return db.categoryDao().getAllCategories();
            }

            @Override
            protected void onPostExecute(List<String> categoryNames) {
                if (categoryNames != null && !categoryNames.isEmpty()) {
                    List<Category> categories = new ArrayList<>();
                    for (String name : categoryNames) {
                        categories.add(new Category(name));
                    }
                    categoryAdapter.setCategories(categories);
                } else {
                    Toast.makeText(MainActivity.this, "No categories found", Toast.LENGTH_SHORT).show();
                }
            }
        }.execute();
    }

    @SuppressLint("StaticFieldLeak")
    private void loadRandomDishes(final int numberOfDishes) {
        new AsyncTask<Void, Void, List<Recipe>>() {
            @Override
            protected List<Recipe> doInBackground(Void... voids) {
                List<Recipe> allRecipes = db.recipeDao().getAllRecipes();
                Log.d("MainActivity", "Total recipes in DB: " + (allRecipes != null ? allRecipes.size() : "DB Error"));

                List<Recipe> randomDishes = db.recipeDao().getRandomDishes(6);
                Log.d("MainActivity", "Random dishes fetched: " + (randomDishes != null ? randomDishes.size() : "None"));
                return randomDishes;
            }


            @Override
            protected void onPostExecute(List<Recipe> randomDishes) {
                if (randomDishes == null) {
                    Toast.makeText(MainActivity.this, "Query returned null", Toast.LENGTH_SHORT).show();
                } else if (randomDishes.isEmpty()) {
                    Toast.makeText(MainActivity.this, "No dishes found in database", Toast.LENGTH_SHORT).show();
                } else {
                    dishAdapter.setRecipes(randomDishes);
                }
            }
        }.execute();
    }


    @Override
    public void onCategoryClicked(String categoryName) {
        Intent intent = new Intent(this, RecipesListActivity.class);
        intent.putExtra("SELECTED_CATEGORY", categoryName);
        startActivity(intent);
    }



    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.bottom_nav_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        Intent intent;

        if (item.getItemId() == R.id.navigation_search_engine) {
            intent = new Intent(this, SearchActivity.class);
            startActivity(intent);
            return true;
        } else if (item.getItemId() == R.id.navigation_favorites) {
            intent = new Intent(this, FavoriteActivity.class);
            startActivity(intent);
            return true;
        } else if (item.getItemId() == R.id.navigation_converter) {
            intent = new Intent(this, ConverterActivity.class);
            startActivity(intent);
            return true;
        } else if (item.getItemId() == R.id.navigation_exit) {
            FirebaseAuth.getInstance().signOut();
            intent = new Intent(getApplicationContext(), LoginActivity.class);
            startActivity(intent);
            finish();
            return true;
        } else {
            return super.onOptionsItemSelected(item);
        }
    }
}