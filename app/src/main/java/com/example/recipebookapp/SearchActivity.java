package com.example.recipebookapp;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.recipebookapp.database.Recipe;
import com.example.recipebookapp.adapter.RecipeAdapter;
import com.example.recipebookapp.database.RecipeDatabase;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SearchActivity extends AppCompatActivity {
    private EditText searchRecipeName;
    private Spinner searchRecipeCategory;
    private EditText searchMinCalories;
    private EditText searchMaxCalories;
    private EditText searchMinPrepTime;
    private EditText searchMaxPrepTime;
    private EditText searchIngredients;
    private RadioGroup ingredientOptionGroup;
    private Button searchButton;
    private RecyclerView recyclerView;
    private RecipeAdapter recipeAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        initializeViews();
        configureSearchButton();
        configureRecyclerView();
        loadCategoriesIntoSpinner();
    }

    private void loadCategoriesIntoSpinner() {
        RecipeDatabase db = RecipeDatabase.getDatabase(getApplicationContext());
        new AsyncTask<Void, Void, List<String>>() {
            @Override
            protected List<String> doInBackground(Void... voids) {
                return db.categoryDao().getAllCategories();
            }

            @Override
            protected void onPostExecute(List<String> categories) {
                categories.add(0, "Any Category");

                ArrayAdapter<String> adapter = new ArrayAdapter<>(SearchActivity.this, android.R.layout.simple_spinner_item, categories);
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                searchRecipeCategory.setAdapter(adapter);
            }
        }.execute();
    }

    private void initializeViews() {
        searchRecipeName = findViewById(R.id.search_recipe_name);
        searchRecipeCategory = findViewById(R.id.search_recipe_category);
        searchMinCalories = findViewById(R.id.search_min_calories);
        searchMaxCalories = findViewById(R.id.search_max_calories);
        searchMinPrepTime = findViewById(R.id.search_min_prep_time);
        searchMaxPrepTime = findViewById(R.id.search_max_prep_time);
        searchIngredients = findViewById(R.id.search_ingredients);
        ingredientOptionGroup = findViewById(R.id.ingredient_option_group);
        searchButton = findViewById(R.id.search_button);
        recyclerView = findViewById(R.id.search_results_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
    }


    private void configureRecyclerView() {
        recyclerView = findViewById(R.id.search_results_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        recipeAdapter = new RecipeAdapter(this);
        recyclerView.setAdapter(recipeAdapter);

        recipeAdapter.setOnItemClickListener(new RecipeAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                Recipe selectedRecipe = recipeAdapter.getRecipe(position);

                Intent intent = new Intent(SearchActivity.this, DetailActivity.class);
                intent.putExtra("RECIPE_ID", selectedRecipe.getIdMeal());
                startActivity(intent);
            }
        });
    }

    private void configureSearchButton() {
        searchButton.setOnClickListener(v -> performSearch());
    }

    private void performSearch() {
        String recipeName = searchRecipeName != null && searchRecipeName.getText() != null ? searchRecipeName.getText().toString() : "%";
        String selectedCategory = searchRecipeCategory != null && searchRecipeCategory.getSelectedItem() != null ? searchRecipeCategory.getSelectedItem().toString() : "%";
        int minCalories = parseToInt(searchMinCalories != null && searchMinCalories.getText() != null ? searchMinCalories.getText().toString() : "");
        int maxCalories = parseToInt(searchMaxCalories != null && searchMaxCalories.getText() != null ? searchMaxCalories.getText().toString() : "");
        int minPrepTime = parseToInt(searchMinPrepTime != null && searchMinPrepTime.getText() != null ? searchMinPrepTime.getText().toString() : "");
        int maxPrepTime = parseToInt(searchMaxPrepTime != null && searchMaxPrepTime.getText() != null ? searchMaxPrepTime.getText().toString() : "");
        List<String> ingredients = searchIngredients != null && searchIngredients.getText() != null ?
                Arrays.asList(searchIngredients.getText().toString().split(",")) : new ArrayList<>();
        boolean onlyTheseIngredients = ingredientOptionGroup != null && ingredientOptionGroup.getCheckedRadioButtonId() == R.id.only_these_ingredients;

        String category = selectedCategory.equals("Any Category") ? "%" : selectedCategory;
        if (category.isEmpty()) category = "%";


        if (recipeName.isEmpty()) recipeName = "%";
        if (category.equals("%")) category = "%";
        if (minCalories == 0) minCalories = Integer.MIN_VALUE;
        if (maxCalories == 0) maxCalories = Integer.MAX_VALUE;
        if (minPrepTime == 0) minPrepTime = Integer.MIN_VALUE;
        if (maxPrepTime == 0) maxPrepTime = Integer.MAX_VALUE;
        if (ingredients.isEmpty() || ingredients.get(0).isEmpty()) {
            ingredients = Arrays.asList("%");
        }

        queryAndFilterRecipes(recipeName, category, minCalories, maxCalories, minPrepTime, maxPrepTime, ingredients, onlyTheseIngredients);
    }


    private int parseToInt(String numberString) {
        try {
            return Integer.parseInt(numberString);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private void queryAndFilterRecipes(String name, String category, int minCalories, int maxCalories,
                                       int minPrepTime, int maxPrepTime, List<String> selectedIngredients,
                                       boolean onlyTheseIngredients) {

        String ingredientQuery = "%" + String.join("%", selectedIngredients) + "%";
        RecipeDatabase db = RecipeDatabase.getDatabase(getApplicationContext());

        new AsyncTask<Void, Void, List<Recipe>>() {
            @Override
            protected List<Recipe> doInBackground(Void... voids) {
                List<Recipe> recipes = db.recipeDao().searchRecipes(
                        "%" + name + "%",
                        category,
                        minCalories,
                        maxCalories,
                        minPrepTime,
                        maxPrepTime,
                        ingredientQuery
                );

                if (onlyTheseIngredients) {
                    return filterRecipesWithExactIngredients(recipes, selectedIngredients);
                } else {
                    return recipes;
                }
            }

            @Override
            protected void onPostExecute(List<Recipe> recipes) {
                if (recipes.isEmpty()) {
                    Toast.makeText(SearchActivity.this, "No recipes found", Toast.LENGTH_LONG).show();
                } else {
                    recipeAdapter.setRecipes(recipes);
                }
            }
        }.execute();
    }

    private List<Recipe> filterRecipesWithExactIngredients(List<Recipe> recipes, List<String> selectedIngredients) {
        List<Recipe> filteredRecipes = new ArrayList<>();

        for (Recipe recipe : recipes) {
            List<String> recipeIngredients = recipe.getIngredients();
            recipeIngredients = recipeIngredients.stream().map(String::trim).map(String::toLowerCase).collect(Collectors.toList());
            List<String> normalizedSelectedIngredients = selectedIngredients.stream().map(String::trim).map(String::toLowerCase).collect(Collectors.toList());

            if (recipeIngredients.containsAll(normalizedSelectedIngredients) && normalizedSelectedIngredients.containsAll(recipeIngredients)) {
                filteredRecipes.add(recipe);
            }
        }

        return filteredRecipes;
    }
}
