package com.luta.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import com.luta.R;
import com.luta.adapters.AdapterAccountActivity;
import com.luta.adapters.AdapterEquivalentTreesPlanted;

public class EquivalentTreesPlanted extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_equivalent_trees_planted);

        setIds();
    }

    private void setIds(){
        ImageView backIcon = findViewById(R.id.backIcon);
        RecyclerView recyclerView = findViewById(R.id.treesPlantedRecyclerView);

        AdapterEquivalentTreesPlanted adapterEquivalentTreesPlanted = new AdapterEquivalentTreesPlanted(EquivalentTreesPlanted.this);
        final LinearLayoutManager layoutManager = new  LinearLayoutManager(EquivalentTreesPlanted.this);
        layoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapterEquivalentTreesPlanted);

        backIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}