package com.luta.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import com.luta.R;
import com.luta.models.VincentricGasEvCostModel;

public class TotalCostofOwnership extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_total_costof_ownership);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        VincentricGasEvCostModel vincentricGasEvCostModel = getIntent().getParcelableExtra("vincentricGasEvCostModel");
    }
}