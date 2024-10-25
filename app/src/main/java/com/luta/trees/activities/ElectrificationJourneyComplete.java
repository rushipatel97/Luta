package com.luta.trees.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.skydoves.progressview.ProgressView;

import org.json.JSONObject;

public class ElectrificationJourneyComplete extends BaseActivity implements ResponseInterface {
    private ProgressView eJourneyProgressView;
    private TextView headerTitleTv;
    private RelativeLayout berometerLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_electrification_journey_complete);
        init();
        getElectrificationJourneyScore(this, "getElectrificationJourneyScore");

    }

    private void init() {
        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(v -> {
            finish();
        });
        eJourneyProgressView = findViewById(R.id.eJourneyProgressView);
        headerTitleTv = findViewById(R.id.headerTitleTv);
        berometerLayout = findViewById(R.id.berometerLayout);
        eJourneyProgressView.setProgress(50);
        eJourneyProgressView.setLabelText("50%");

    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equals("getElectrificationJourneyScore")) {
            try {
                headerTitleTv.setVisibility(View.VISIBLE);
                berometerLayout.setVisibility(View.VISIBLE);
                JSONObject jsonObject = new JSONObject(jsonElement.toString());

                int totalQuestions = jsonObject.getInt("totalQuestions");
                int totalAnswers = jsonObject.getInt("totalAnswers");
                int totalCorrectAnswers = jsonObject.getInt("totalCorrectAnswers");

                int remainStep = totalQuestions - totalCorrectAnswers;
                int progress = (totalCorrectAnswers * 100) / totalQuestions;

                eJourneyProgressView.setProgress(progress);
                eJourneyProgressView.setLabelText(progress + "%");

                if (remainStep > 0) {
                    headerTitleTv.setText("You are " + remainStep + " step(s) away from completing your full electrification journey on the app.");
                }else {
                    headerTitleTv.setText("Congratulations! You have completed your full electrification journey on the app.");
                }

            } catch (Exception e) {

            }


        }
    }
}