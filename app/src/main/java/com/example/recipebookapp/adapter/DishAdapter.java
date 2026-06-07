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

public class DishAdapter extends RecyclerView.Adapter<DishAdapter.DishViewHolder> {
    private Context context;
    private List<Recipe> dishList;
    private OnDishClickListener onDishClickListener;

    public DishAdapter(Context context, List<Recipe> dishList) {
        this.context = context;
        this.dishList = dishList;
    }

    public interface OnDishClickListener {
        void onDishClick(int position);
    }

    public void setOnDishClickListener(OnDishClickListener listener) {
        this.onDishClickListener = listener;
    }


    public void setRecipes(List<Recipe> recipes) {
        dishList = recipes;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public DishViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(context).inflate(R.layout.item_rest, parent, false);
        return new DishViewHolder(itemView);
    }


    @Override
    public void onBindViewHolder(@NonNull DishViewHolder holder, int position) {
        if (dishList != null && position < dishList.size()) {
            Recipe dish = dishList.get(position);
            holder.dishNameTextView.setText(dish.getNameMeal());
            Glide.with(context)
                    .load(dish.getImageUrl())
                    .into(holder.dishImageView);
        }
    }

    @Override
    public int getItemCount() {
        return dishList != null ? dishList.size() : 0;
    }

    public Recipe getDishAt(int position) {
        return position >= 0 && position < dishList.size() ? dishList.get(position) : null;
    }

    public class DishViewHolder extends RecyclerView.ViewHolder {
        public TextView dishNameTextView;
        public ImageView dishImageView;

        public DishViewHolder(View itemView) {
            super(itemView);
            dishNameTextView = itemView.findViewById(R.id.dishName);
            dishImageView = itemView.findViewById(R.id.img_dish);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION && onDishClickListener != null) {
                        onDishClickListener.onDishClick(position);
                    }
                }
            });
        }
    }
}
