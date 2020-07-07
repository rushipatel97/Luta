package com.luta.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import com.luta.R;

public class FurnaceAgeEarn extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_furnace_age_earn);
    }

    private void setIds(){
        ImageView oneTo5TextView = findViewById(R.id.oneTo5TextView);
        ImageView sixTo10TextView = findViewById(R.id.sixTo10TextView);
        ImageView elevenTo15TextView = findViewById(R.id.elevenTo15TextView);
        ImageView fifteenPlusText = findViewById(R.id.fifteenPlusText);

        oneTo5TextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                
            }
        });
    }
}