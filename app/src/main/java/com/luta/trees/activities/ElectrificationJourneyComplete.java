package com.luta.trees.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ImageView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.skydoves.progressview.ProgressView;

public class ElectrificationJourneyComplete extends BaseActivity implements ResponseInterface {
    private ProgressView eJourneyProgressView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_electrification_journey_complete);
        init();

    }

    private void init() {
        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(v -> {
            finish();
        });
        eJourneyProgressView = findViewById(R.id.eJourneyProgressView);
        eJourneyProgressView.setProgress(50);
        eJourneyProgressView.setLabelText("50%");

    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

    }
}