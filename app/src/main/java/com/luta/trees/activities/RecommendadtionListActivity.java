package com.luta.trees.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;

public class RecommendadtionListActivity extends BaseActivity {
    private ImageView backIcon;
    private TextView itemTv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recommendadtion_list);
        backIcon = findViewById(R.id.backIcon);
        itemTv = findViewById(R.id.itemTv);

        backIcon.setOnClickListener(v -> {
            finish();
        });

        Intent intent = getIntent();
        String jsonString = intent.getStringExtra("jsonString");
        JsonArray jsonArray = JsonParser.parseString(jsonString).getAsJsonArray();

        // Create a StringBuilder to construct the formatted string
        if (jsonArray.isEmpty()) {
            return;
        }

        StringBuilder formattedString = new StringBuilder();
        String title = jsonArray.get(0).getAsString();

        // Add the first line
        formattedString.append("1. " + title + "\n");
        if (jsonArray.size() > 0) {
            // Iterate through the JSON array and format each element
            for (int i = 1; i < jsonArray.size(); i++) {
                JsonElement element = jsonArray.get(i);
                formattedString.append("  ")
                        .append((char) ('a' + i - 1))
                        .append(". ")
                        .append(element.getAsString())
                        .append("\n");
            }
        }

        itemTv.setText(formattedString);


    }
}