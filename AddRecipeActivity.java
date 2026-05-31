package com.example.recipeappupdated;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AddRecipeActivity extends AppCompatActivity {

    EditText editName, editIngredients, editSteps;
    Button btnSave;
    RecyclerView recyclerView;
    RecipeDatabaseHelper dbHelper;
    RecipeAdapter adapter;
    List<Recipe> recipeList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_recipe);

        editName = findViewById(R.id.editName);
        editIngredients = findViewById(R.id.editIngredients);
        editSteps = findViewById(R.id.editSteps);
        btnSave = findViewById(R.id.btnSaveRecipe);
        recyclerView = findViewById(R.id.recyclerViewRecipes);

        dbHelper = new RecipeDatabaseHelper(this);
        recipeList = dbHelper.getAllRecipes();

        adapter = new RecipeAdapter(recipeList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = editName.getText().toString();
                String ingredients = editIngredients.getText().toString();
                String steps = editSteps.getText().toString();

                if (!name.isEmpty() && !ingredients.isEmpty() && !steps.isEmpty()) {
                    dbHelper.insertRecipe(name, ingredients, steps);
                    Toast.makeText(AddRecipeActivity.this, "Recipe Saved!", Toast.LENGTH_SHORT).show();

                    editName.setText("");
                    editIngredients.setText("");
                    editSteps.setText("");

                    recipeList.clear();
                    recipeList.addAll(dbHelper.getAllRecipes());
                    adapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(AddRecipeActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
