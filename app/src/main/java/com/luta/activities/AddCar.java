package com.luta.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import com.addisonelliott.segmentedbutton.SegmentedButton;
import com.luta.R;
import com.luta.baseclass.BaseActivity;
import com.luta.models.CarModel;
import com.luta.utils.Commons;

public class AddCar extends BaseActivity {
    String[] country = { "India", "USA", "China", "Japan", "Other"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_car);

        ImageView backButton = findViewById(R.id.backIcon);
        TextView titleText = findViewById(R.id.titleText);
        TextView carYearText = findViewById(R.id.carYearText);
        TextView carMakeText = findViewById(R.id.carMakeText);
        TextView carModelText = findViewById(R.id.carModelText);
        TextView nextButton = findViewById(R.id.nextButton);
        SegmentedButton gasolineText = findViewById(R.id.gasolineText);
        SegmentedButton hybridText = findViewById(R.id.hybridText);
        SegmentedButton electricText = findViewById(R.id.electricText);
        Spinner carYearSpinner = findViewById(R.id.carYearSpinner);
        Spinner carMakeSpinner = findViewById(R.id.carMakeSpinner);
        Spinner carModelSpinner = findViewById(R.id.carModelSpinner);

        backButton.setOnClickListener(view -> finish());

        boolean updateCar = getIntent().getBooleanExtra("updateCar",true);

        if (updateCar){
            titleText.setText("Update Car");
        }else {
            titleText.setText("Add Car");
        }

        nextButton.setOnClickListener(view -> {
            if (carYearText.getText().equals("")){
                Commons.showSnackbar(AddCar.this,"Please Enter Car Year",false);
            }else if (carMakeText.getText().equals("")){
                Commons.showSnackbar(AddCar.this,"Please Enter Car Make",false);
            }else if (carModelText.getText().equals("")){
                Commons.showSnackbar(AddCar.this,"Please Enter Car Model",false);
            }else {
                CarModel carModel = new CarModel();
                addUserCar(AddCar.this, carModel,"addCar");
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