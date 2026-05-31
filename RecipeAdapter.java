package com.example.recipeappupdated;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class RecipeAdapter extends RecyclerView.Adapter<RecipeAdapter.ViewHolder> {
    private List<Recipe> recipeList;

    public RecipeAdapter(List<Recipe> recipes) {
        this.recipeList = recipes;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtName, txtIngredients, txtSteps;

        public ViewHolder(View itemView) {
            super(itemView);
            txtName = itemView.findViewById(R.id.txtName);
            txtIngredients = itemView.findViewById(R.id.txtIngredients);
            txtSteps = itemView.findViewById(R.id.txtSteps);
        }
    }

    @Override
    public RecipeAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.recipe_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(RecipeAdapter.ViewHolder holder, int position) {
        Recipe recipe = recipeList.get(position);
        holder.txtName.setText("Name: " + recipe.getName());
        holder.txtIngredients.setText("Ingredients: " + recipe.getIngredients());
        holder.txtSteps.setText("Steps: " + recipe.getSteps());
    }

    @Override
    public int getItemCount() {
        return recipeList.size();
    }
}
