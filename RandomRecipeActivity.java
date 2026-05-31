package com.example.recipeappupdated;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

public class RandomRecipeActivity extends AppCompatActivity {

    Button btnGenerate;
    TextView txtTitle, txtIngredients, txtInstructions;
    final String API_KEY = "864f7a703a084359b397ead2f5d091e1"; // replace with your Spoonacular API key

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_random_recipe);

        btnGenerate = findViewById(R.id.btnGenerate);
        txtTitle = findViewById(R.id.txtTitle);
        txtIngredients = findViewById(R.id.txtIngredients);
        txtInstructions = findViewById(R.id.txtInstructions);

        btnGenerate.setOnClickListener(v -> fetchRandomRecipe());
    }

    private void fetchRandomRecipe() {
        String url = "https://api.spoonacular.com/recipes/random?apiKey=" + API_KEY + "&number=1";

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, url, null,
                response -> {
                    try {
                        JSONArray recipes = response.getJSONArray("recipes");
                        JSONObject recipe = recipes.getJSONObject(0);

                        String title = recipe.getString("title");
                        String instructions = recipe.getString("instructions");

                        JSONArray ingredientsArray = recipe.getJSONArray("extendedIngredients");
                        StringBuilder ingredients = new StringBuilder();
                        for (int i = 0; i < ingredientsArray.length(); i++) {
                            JSONObject ingredient = ingredientsArray.getJSONObject(i);
                            ingredients.append("- ").append(ingredient.getString("original")).append("\n");
                        }

                        txtTitle.setText("🍽 " + title);
                        txtIngredients.setText("🧂 Ingredients:\n" + ingredients);
                        txtInstructions.setText("📋 Instructions:\n" + instructions);

                    } catch (Exception e) {
                        Toast.makeText(this, "Error parsing recipe", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Failed to load recipe", Toast.LENGTH_SHORT).show()
        );

        Volley.newRequestQueue(this).add(request);
    }
}
