package com.example.recipebookapp.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.recipebookapp.R;
import com.example.recipebookapp.database.Recipe;

import java.util.List;

public class FavoriteAdapter extends RecyclerView.Adapter<FavoriteAdapter.FavoriteViewHolder> {

    private List<Recipe> favoriteList;
    private Context context;
    private OnFavoriteClickListener listener;
    public FavoriteAdapter(Context context, List<Recipe> favoriteList, OnFavoriteClickListener listener) {
        this.context = context;
        this.favoriteList = favoriteList;
        this.listener = listener;
    }

    public interface OnFavoriteClickListener {
        void onFavoriteClick(Recipe recipe);
    }

    @NonNull
    @Override
    public FavoriteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(context).inflate(R.layout.item_favorite, parent, false);
        return new FavoriteViewHolder(itemView);
    }


    @Override
    public void onBindViewHolder(@NonNull FavoriteViewHolder holder, int position) {
        Recipe recipe = favoriteList.get(position);
        holder.nameTextView.setText(recipe.getNameMeal());
        holder.categoryTextView.setText(recipe.getCategory());
        Glide.with(context).load(recipe.getImageUrl()).into(holder.imageView);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onFavoriteClick(recipe);
                }
            }
        });
    }


    @Override
    public int getItemCount() {
        return favoriteList != null ? favoriteList.size() : 0;
    }

    public void setFavorites(List<Recipe> favorites) {
        this.favoriteList = favorites;
        notifyDataSetChanged();
    }

    public static class FavoriteViewHolder extends RecyclerView.ViewHolder {
        public TextView nameTextView;
        public TextView categoryTextView;
        public ImageView imageView;

        public FavoriteViewHolder(View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(R.id.nameMeal);
            categoryTextView = itemView.findViewById(R.id.categoryFavorite);
            imageView = itemView.findViewById(R.id.imageFavorite);
        }
    }
}
