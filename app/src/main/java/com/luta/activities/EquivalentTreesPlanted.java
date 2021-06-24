package com.luta.activities;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.R;
import com.luta.adapters.AdapterEquivalentTreesPlanted;

import java.util.ArrayList;

public class EquivalentTreesPlanted extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_equivalent_trees_planted);

        setIds();
    }

    private void setIds() {
        ImageView backIcon = findViewById(R.id.backIcon);
        RecyclerView recyclerView = findViewById(R.id.treesPlantedRecyclerView);
        TextView numOfTreesText = findViewById(R.id.numOfTreesText);
        backIcon.setOnClickListener(view -> finish());

        ArrayList<Integer> strings = getIntent().getIntegerArrayListExtra("strings");
        ArrayList<String> stringsNames = getIntent().getStringArrayListExtra("stringsNames");
        AdapterEquivalentTreesPlanted adapterEquivalentTreesPlanted = new AdapterEquivalentTreesPlanted(this, strings, stringsNames);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapterEquivalentTreesPlanted);

        int count = 0;
        if (strings != null) {
            for (int i = 0; i < strings.size(); i++) {
                count = count + strings.get(i);
            }
        }

        numOfTreesText.setText(String.valueOf(count) + getString(R.string.trees));
    }
}