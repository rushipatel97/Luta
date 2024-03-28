package com.luta.trees.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;

import com.luta.trees.R;
import com.luta.trees.models.ContestModel;

public class EducationScreen extends AppCompatActivity {
    WebView webViewEducation;
    TextView nextButton;
    private ContestModel contestModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_education_screen);
        ImageView backIcon = findViewById(R.id.backIcon);
        nextButton = findViewById(R.id.nextButton);
        webViewEducation = findViewById(R.id.webViewEducation);
        backIcon.setOnClickListener(v -> {
            finish();
        });
        contestModel = getIntent().getParcelableExtra("contestModel");
        webViewEducation.getSettings().setJavaScriptEnabled(true);
        webViewEducation.loadUrl("https://www.lipsum.com/");

        nextButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, ContestQuestionScreen.class);
            intent.putExtra("contestModel", contestModel);
            startActivity(intent);
            finish();
        });
    }
}