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
    private int fromWhichScreen = 0;
    // 0 -> Heat&cool, 1 -> solar, 2 -> EV

    private TextView headerTv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_heat_cool1);
        init();
    }
    private void init() {
        ImageView backIcon = findViewById(R.id.backIcon);
        TextView nextButton = findViewById(R.id.nextButton);
        headerTv = findViewById(R.id.headerTv);
        fromWhichScreen = getIntent().getIntExtra("fromWhichScreen", 0);

        backIcon.setOnClickListener(v -> {
            finish();
        });
        nextButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, CreateHeatCoolActivity2.class);
            intent.putExtra("fromWhichScreen", fromWhichScreen);
            startActivity(intent);
        });

        if (fromWhichScreen == 0) {
            headerTv.setText(getResources().getString(R.string.heating_cooling));
        } else if (fromWhichScreen == 1) {
            headerTv.setText(getResources().getString(R.string.str_solar));
        } else if (fromWhichScreen == 2) {
            headerTv.setText(getResources().getString(R.string.str_electric_vehicals2));
        }
    }
}