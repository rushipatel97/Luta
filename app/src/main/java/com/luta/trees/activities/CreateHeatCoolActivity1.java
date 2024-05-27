package com.luta.trees.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;

public class CreateHeatCoolActivity1 extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_heat_cool1);
        init();
    }
    private void init() {
        ImageView backIcon = findViewById(R.id.backIcon);
        TextView nextButton = findViewById(R.id.nextButton);

        backIcon.setOnClickListener(v -> {
            finish();
        });
        nextButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, CreateHeatCoolActivity2.class);
            startActivity(intent);
        });
    }
}