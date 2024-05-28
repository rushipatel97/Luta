package com.luta.trees.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;

public class HeatingAndCoolingActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_heating_and_cooling);
        init();
    }

    private void init() {
        ImageView backIcon = findViewById(R.id.backIcon);
        RelativeLayout createlayout = findViewById(R.id.createlayout);
        RelativeLayout surveyLayout = findViewById(R.id.surveyLayout);
        RelativeLayout resourcesLayout = findViewById(R.id.resourcesLayout);
        RelativeLayout incentivesLayout = findViewById(R.id.incentivesLayout);

        backIcon.setOnClickListener(v -> {
            finish();
        });
        createlayout.setOnClickListener(v -> {
            Intent intent = new Intent(this, CreateHeatCoolActivity1.class);
            startActivity(intent);
        });
        surveyLayout.setOnClickListener(v -> {
            Intent intent = new Intent(this, SurveyHeatCoolActivity1.class);
            startActivity(intent);
        });
        resourcesLayout.setOnClickListener(v -> {
            Intent intent = new Intent(this, ResourcesHeatCoolActivity1.class);
            intent.putExtra("isFromResources", true);
            startActivity(intent);
        });
        incentivesLayout.setOnClickListener(v -> {
            Intent intent = new Intent(this, ResourcesHeatCoolActivity1.class);
            intent.putExtra("isFromResources", false);
            startActivity(intent);
        });
    }
}