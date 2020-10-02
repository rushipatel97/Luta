package com.luta.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.luta.R;

public class AddCar extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_car);

        ImageView backButton = findViewById(R.id.backIcon);
        TextView titleText = findViewById(R.id.titleText);

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        boolean updateCar = getIntent().getBooleanExtra("updateCar",true);

        if (updateCar){
            titleText.setText("Update Car");
        }else {
            titleText.setText("Add Car");
        }

    }

}