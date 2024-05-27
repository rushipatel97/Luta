package com.luta.trees.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ImageView;

import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;

public class CreateHeatCoolActivity2 extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_heat_cool2);
        init();
    }

    private void init() {
        ImageView backIcon = findViewById(R.id.backIcon);

        backIcon.setOnClickListener(v -> {
            finish();
        });
    }
}