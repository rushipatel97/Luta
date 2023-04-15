package com.luta.trees.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;

public class InterviewPreviewScreen extends BaseActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.interview_preview_screens);

        TextView skipTextView = findViewById(R.id.skipTextView);

        skipTextView.setOnClickListener(view -> {
            Intent intent = new Intent(InterviewPreviewScreen.this, UserInformationScreen.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

    }
}