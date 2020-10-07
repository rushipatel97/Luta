package com.luta.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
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
        Spinner citySpinner = findViewById(R.id.citySpinner);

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

        ArrayAdapter spinnerAdapter = new ArrayAdapter(this,R.layout.activity_spinner,country);
        spinnerAdapter.setDropDownViewResource(R.layout.activity_spinner);
        provinceSpinner.setAdapter(spinnerAdapter);

        provinceEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                provinceSpinner.performClick();
            }
        });

        cityEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                citySpinner.performClick();
            }
        });

        provinceSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                provinceEditText.setText(country[i]);
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        citySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                provinceEditText.setText(country[i]);
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });


    }

}