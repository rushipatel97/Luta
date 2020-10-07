package com.luta.activities;

import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.R;
import com.luta.adapters.AdapterEquivalentTreesPlanted;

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
        backIcon.setOnClickListener(view -> finish());

        AdapterEquivalentTreesPlanted adapterEquivalentTreesPlanted = new AdapterEquivalentTreesPlanted(EquivalentTreesPlanted.this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapterEquivalentTreesPlanted);
    }
}