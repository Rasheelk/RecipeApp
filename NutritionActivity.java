package com.example.recipeappupdated;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class NutritionActivity extends AppCompatActivity {

    EditText inputFood;
    Button btnGetNutrition;
    TextView txtNutrition;

    String APP_ID = "aab70111";
    String APP_KEY = "2e146e022967162fc9811e3b1d2903e3";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nutrition);

        inputFood = findViewById(R.id.inputFood);
        btnGetNutrition = findViewById(R.id.btnGetNutrition);
        txtNutrition = findViewById(R.id.txtNutrition);

        btnGetNutrition.setOnClickListener(v -> {
            String food = inputFood.getText().toString().trim();
            if (!food.isEmpty()) {
                fetchNutritionInfo(food);
            } else {
                Toast.makeText(this, "Please enter a food item", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void fetchNutritionInfo(String food) {
        String url = "https://trackapi.nutritionix.com/v2/natural/nutrients";

        JSONObject jsonBody = new JSONObject();
        try {
            jsonBody.put("query", food);
        } catch (Exception e) {
            e.printStackTrace();
        }

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.POST, url, jsonBody,
                response -> {
                    try {
                        JSONArray foods = response.getJSONArray("foods");
                        JSONObject foodObj = foods.getJSONObject(0);

                        String name = foodObj.getString("food_name");
                        double calories = foodObj.getDouble("nf_calories");
                        double protein = foodObj.getDouble("nf_protein");
                        double fat = foodObj.getDouble("nf_total_fat");
                        double carbs = foodObj.getDouble("nf_total_carbohydrate");

                        String result = "🍎 " + name.toUpperCase() + "\n" +
                                "🔥 Calories: " + calories + " kcal\n" +
                                "💪 Protein: " + protein + " g\n" +
                                "🥑 Fat: " + fat + " g\n" +
                                "🍞 Carbs: " + carbs + " g";

                        txtNutrition.setText(result);

                    } catch (Exception e) {
                        txtNutrition.setText("Failed to parse response.");
                    }
                },
                error -> txtNutrition.setText("API error: " + error.toString())) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> headers = new HashMap<>();
                headers.put("x-app-id", APP_ID);
                headers.put("x-app-key", APP_KEY);
                headers.put("Content-Type", "application/json");
                return headers;
            }
        };

        Volley.newRequestQueue(this).add(request);
    }
}
