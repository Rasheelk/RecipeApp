package com.example.recipeappupdated;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnAdd, btnRandom, btnSearch, btnNutrition;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnAddRecipe = findViewById(R.id.btnAddRecipe);
        btnAddRecipe.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AddRecipeActivity.class));
        });

        Button btnRandomRecipe = findViewById(R.id.btnRandomRecipe);
        btnRandomRecipe.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, RandomRecipeActivity.class));
        });

        Button btnSearchByIngredient = findViewById(R.id.btnSearchIngredients);
        btnSearchByIngredient.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, SearchByIngredientActivity.class));
        });

        Button btnNutrition = findViewById(R.id.btnNutrition);
        btnNutrition.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, NutritionActivity.class));
        });

        btnAdd = findViewById(R.id.btnAddRecipe);
        btnRandom = findViewById(R.id.btnRandomRecipe);
        btnSearch = findViewById(R.id.btnSearchIngredients);
        btnNutrition = findViewById(R.id.btnNutrition);

        btnAdd.setOnClickListener(v -> startActivity(new Intent(this, AddRecipeActivity.class)));
        btnRandom.setOnClickListener(v -> startActivity(new Intent(this, RandomRecipeActivity.class)));
        btnSearch.setOnClickListener(v -> startActivity(new Intent(this, SearchByIngredientActivity.class)));
        btnNutrition.setOnClickListener(v -> startActivity(new Intent(this, NutritionActivity.class)));
    }
}