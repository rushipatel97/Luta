package com.luta.trees.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.models.UserModel;

public class HeatingAndCoolingActivity extends BaseActivity {
    private int fromWhichScreen = 0;

    // 0 -> Heat&cool, 1 -> solar, 2 -> EV
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_heating_and_cooling);
        init();
    }

    private void init() {
        ImageView backIcon = findViewById(R.id.backIcon);
        LinearLayout createlayout = findViewById(R.id.createlayout);
        RelativeLayout surveyLayout = findViewById(R.id.surveyLayout);
        RelativeLayout resourcesLayout = findViewById(R.id.resourcesLayout);
        RelativeLayout incentivesLayout = findViewById(R.id.incentivesLayout);
        TextView headerTv = findViewById(R.id.headerTv);
        RelativeLayout homeConsultationLayout = findViewById(R.id.homeConsultationLayout);

        backIcon.setOnClickListener(v -> {
            finish();
        });

        fromWhichScreen = getIntent().getIntExtra("fromWhichScreen", 0);

        createlayout.setOnClickListener(v -> {
            Intent intent = new Intent(this, SurveyHeatCoolActivity1.class);
            intent.putExtra("fromWhichScreen", fromWhichScreen);
            intent.putExtra("isFromSurvey", false);
            startActivity(intent);
        });
        surveyLayout.setOnClickListener(v -> {
            Intent intent = new Intent(this, SurveyHeatCoolActivity1.class);
            intent.putExtra("fromWhichScreen", fromWhichScreen);
            intent.putExtra("isFromSurvey", true);
            startActivity(intent);
        });
        resourcesLayout.setOnClickListener(v -> {
            Intent intent = new Intent(this, ResourcesHeatCoolActivity1.class);
            intent.putExtra("fromWhichScreen", fromWhichScreen);
            intent.putExtra("isFromResources", true);
            startActivity(intent);
        });
        incentivesLayout.setOnClickListener(v -> {
            Intent intent = new Intent(this, ResourcesHeatCoolActivity1.class);
            intent.putExtra("fromWhichScreen", fromWhichScreen);
            intent.putExtra("isFromResources", false);
            startActivity(intent);
        });

        homeConsultationLayout.setOnClickListener(view -> {
            UserModel userModel = getIntent().getParcelableExtra("userModel");
            Intent intent = new Intent(this, HomeConsultationEcoShiftActivity.class);
            intent.putExtra("userModel", userModel);
            startActivity(intent);
        });

        if (fromWhichScreen == 0) {
            headerTv.setText(getResources().getString(R.string.heating_cooling));
        } else if (fromWhichScreen == 1) {
            headerTv.setText(getResources().getString(R.string.str_solar));
            createlayout.setVisibility(View.GONE);
        } else if (fromWhichScreen == 2) {
            headerTv.setText(getResources().getString(R.string.str_electric_vehicals2));
            createlayout.setVisibility(View.GONE);
        }
    }
}