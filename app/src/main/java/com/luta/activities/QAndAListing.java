package com.luta.activities;


import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.R;
import com.luta.adapters.AdapterQAndA;

public class QAndAListing extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_q_a);

        RecyclerView recyclerView = findViewById(R.id.qAndARecyclerView);

        AdapterQAndA adapterQAndA = new AdapterQAndA(QAndAListing.this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapterQAndA);

    }
}