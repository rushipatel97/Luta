package com.luta.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.R;
import com.luta.adapters.AdapterAskLutaCommunity;

public class AskLutaCommunity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ask_luta_community);

        RecyclerView recyclerView = findViewById(R.id.queRecyclerView);

       /* AdapterAskLutaCommunity adapterAskLutaCommunity = new AdapterAskLutaCommunity(AskLutaCommunity.this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapterAskLutaCommunity);*/
    }
}
