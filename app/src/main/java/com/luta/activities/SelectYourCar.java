package com.luta.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.luta.R;

public class SelectYourCar extends AppCompatActivity {
    String[] country = { "India", "USA", "China", "Japan", "Other"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_your_car);

        setIds();
    }

    private void setIds() {
        TextView nextButton = findViewById(R.id.nextButton);
        ImageView backIcon = findViewById(R.id.backIcon);
        Spinner carYearSpinner = findViewById(R.id.carYearSpinner);
        Spinner carMakeSpinner = findViewById(R.id.carMakeSpinner);
        Spinner carModelSpinner = findViewById(R.id.carModelSpinner);
        TextView carYearText = findViewById(R.id.carYearText);
        TextView carMakeText = findViewById(R.id.carMakeText);
        TextView carModelText = findViewById(R.id.carModelText);

        backIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SelectYourCar.this, AutomobileAudit.class);
                startActivity(intent);
            }
        });

        carYearText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                carYearSpinner.performClick();
            }
        });

        carMakeText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                carMakeSpinner.performClick();
            }
        });

        carModelText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                carYearSpinner.performClick();
            }
        });

        ArrayAdapter spinnerAdapter = new ArrayAdapter(this,R.layout.activity_spinner,country);
        spinnerAdapter.setDropDownViewResource(R.layout.activity_spinner);
        carMakeSpinner.setAdapter(spinnerAdapter);
        carYearSpinner.setAdapter(spinnerAdapter);
        carModelSpinner.setAdapter(spinnerAdapter);

        carYearSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                carYearText.setText(country[i]);
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        carMakeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                carMakeText.setText(country[i]);
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });


        carModelSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                carModelText.setText(country[i]);
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
    }
}