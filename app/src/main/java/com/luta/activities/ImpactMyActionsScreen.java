package com.luta.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.baseclass.BaseActivity;
import com.luta.interfaces.ResponseInterface;

public class ImpactMyActionsScreen extends BaseActivity implements ResponseInterface {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activty_impact_v1);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        TextView recommended = findViewById(R.id.recommended);
        ImageView myactions = findViewById(R.id.myactions);
        ImageView backIcon = findViewById(R.id.backIcon);

        backIcon.setOnClickListener(view -> finish());

        recyclerView.setVisibility(View.VISIBLE);
        recommended.setVisibility(View.VISIBLE);
        myactions.setVisibility(View.GONE);
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

    }
}