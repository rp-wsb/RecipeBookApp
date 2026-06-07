package com.example.recipebookapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.recipebookapp.adapter.FavoriteAdapter;
import com.example.recipebookapp.database.Recipe;
import com.example.recipebookapp.database.RecipeDatabase;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.util.ArrayList;
import java.util.List;

public class FavoriteActivity extends AppCompatActivity {
    private RecyclerView recyclerViewFavorite;
    private FavoriteAdapter favoriteAdapter;
    private RecipeDatabase db;
    private String userId;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorite);

        recyclerViewFavorite = findViewById(R.id.recyclerViewFavorite);
        recyclerViewFavorite.setLayoutManager(new LinearLayoutManager(this));

        favoriteAdapter = new FavoriteAdapter(this, new ArrayList<>(), new FavoriteAdapter.OnFavoriteClickListener() {
            @Override
            public void onFavoriteClick(Recipe recipe) {
                Intent detailIntent = new Intent(FavoriteActivity.this, DetailActivity.class);
                detailIntent.putExtra("RECIPE_ID", recipe.getIdMeal());
                startActivity(detailIntent);
            }
        });

        recyclerViewFavorite.setAdapter(favoriteAdapter);

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user != null) {
            userId = user.getUid();
            db = RecipeDatabase.getDatabase(getApplicationContext());
            loadFavoriteRecipes();
        } else {
            Toast.makeText(this, "User not signed in", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadFavoriteRecipes() {
        db.favoriteDao().getUserFavorites(userId).observe(this, new Observer<List<Recipe>>() {
            @Override
            public void onChanged(@Nullable List<Recipe> favoriteRecipes) {
                if (favoriteRecipes != null) {
                    favoriteAdapter.setFavorites(favoriteRecipes);
                }
            }
        });
    }
}