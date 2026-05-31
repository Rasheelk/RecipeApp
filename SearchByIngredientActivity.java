package com.example.recipeappupdated;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SearchByIngredientActivity extends AppCompatActivity {

    EditText editTextSearch;
    Button btnSearch;
    RecyclerView recyclerView;

    RecipeDatabaseHelper dbHelper;
    RecipeAdapter adapter;
    List<Recipe> searchResults;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_by_ingredient);

        editTextSearch = findViewById(R.id.editTextSearch);
        btnSearch = findViewById(R.id.btnSearch);
        recyclerView = findViewById(R.id.recipeRecyclerView);

        dbHelper = new RecipeDatabaseHelper(this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        btnSearch.setOnClickListener(v -> {
            String input = editTextSearch.getText().toString().trim();

            if (!input.isEmpty()) {
                searchResults = dbHelper.searchByIngredient(input);
                if (searchResults.isEmpty()) {
                    Toast.makeText(this, "No recipes found.", Toast.LENGTH_SHORT).show();
                }
                adapter = new RecipeAdapter(searchResults);
                recyclerView.setAdapter(adapter);
            } else {
                Toast.makeText(this, "Please enter an ingredient!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
