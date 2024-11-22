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
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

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
        RelativeLayout quickTipsLayout = findViewById(R.id.quickTipsLayout);
        TextView headerTv = findViewById(R.id.headerTv);
        TextView quizzesTextView1 = findViewById(R.id.quizzesTextView1);
        TextView quizzesTextView2 = findViewById(R.id.quizzesTextView2);
        ImageView quizzesImageView1 = findViewById(R.id.quizzesImageView1);

        RelativeLayout homeConsultationLayout = findViewById(R.id.homeConsultationLayout);

        backIcon.setOnClickListener(v -> {
            finish();
        });

        fromWhichScreen = getIntent().getIntExtra("fromWhichScreen", 0);

        createlayout.setOnClickListener(v -> {
            if (fromWhichScreen == 0) {
                String userRecommendation = LutaPreferences.getInstance().getPref().getString(Commons.userRecommendation, "");

                if (userRecommendation.isEmpty() || userRecommendation.contains("No Data Found")) {
                    Intent intent = new Intent(this, SurveyHeatCoolActivity1.class);
                    intent.putExtra("fromWhichScreen", fromWhichScreen);
                    intent.putExtra("isFromSurvey", false);
                    startActivity(intent);
                } else {
                    Intent intent = new Intent(this, RecommendadtionListActivity.class);
                    intent.putExtra("jsonString", userRecommendation);
                    startActivity(intent);
                }

            } else if (fromWhichScreen == 1) {
                Intent intent = new Intent(this, SolarRecommendations.class);
                startActivity(intent);
            } else if (fromWhichScreen == 2) {
                Intent intent = new Intent(this, WebViewActivity.class);
                intent.putExtra("webview", 8);
                startActivity(intent);
            }

        });
        surveyLayout.setOnClickListener(v -> {
            Intent intent = new Intent(this, SurveyHeatCoolActivity1.class);
            intent.putExtra("fromWhichScreen", fromWhichScreen);
            intent.putExtra("isFromSurvey", true);
            startActivity(intent);
        });
        quickTipsLayout.setOnClickListener(v -> {
            Intent intent = new Intent(this, QuickTipsActivity.class);
            intent.putExtra("fromWhichScreen", fromWhichScreen);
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
            intent.putExtra("fromWhichScreen", fromWhichScreen);
            intent.putExtra("userModel", userModel);
            startActivity(intent);
        });

        if (fromWhichScreen == 0) {
            headerTv.setText(getResources().getString(R.string.heating_cooling));
        } else if (fromWhichScreen == 1) {
            headerTv.setText(getResources().getString(R.string.str_solar));
            //createlayout.setVisibility(View.GONE);
        } else if (fromWhichScreen == 2) {
            headerTv.setText(getResources().getString(R.string.str_electric_vehicals2));
            quizzesTextView1.setText(getResources().getString(R.string.str_find_your_ev_match));
            quizzesTextView2.setText("");
            quizzesImageView1.setImageDrawable(getResources().getDrawable(R.drawable.find_ev_match));
            // createlayout.setVisibility(View.GONE);
        }
    }
}