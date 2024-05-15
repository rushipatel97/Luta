package com.luta.trees.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;

public class OnBoardingIntroActivity extends BaseActivity {
    private TextView startNowButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_on_boarding_intro);
        startNowButton = findViewById(R.id.startNowButton);

        startNowButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, OnBoardingQuestionsScreen.class);
            startActivity(intent);
            finish();
        });

    }
}