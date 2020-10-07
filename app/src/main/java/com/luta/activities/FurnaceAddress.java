package com.luta.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.luta.R;

public class FurnaceAddress extends AppCompatActivity {
    String[] country = { "India", "USA", "China", "Japan", "Other"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_furnace_address_que);

        setIds();
    }

    private void setIds(){
        TextView nextButton = findViewById(R.id.nextButton);
        ImageView backIcon = findViewById(R.id.backIcon);
        EditText provinceEditText = findViewById(R.id.provinceEditText);
        EditText cityEditText = findViewById(R.id.cityEditText);
        Spinner provinceSpinner = findViewById(R.id.provinceSpinner);

        backIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(FurnaceAddress.this,FurnaceAgeEarn.class);
                startActivity(intent);
            }
        });

        ArrayAdapter aa = new ArrayAdapter(this,R.layout.activity_spinner,country);
        aa.setDropDownViewResource(R.layout.activity_spinner);
        //Setting the ArrayAdapter data on the Spinner
        provinceSpinner.setAdapter(aa);
        provinceSpinner.setBackground(getDrawable(R.drawable.grey_box));

        provinceEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                provinceSpinner.performClick();
            }
        });


    }

}