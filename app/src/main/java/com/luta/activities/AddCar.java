package com.luta.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import com.addisonelliott.segmentedbutton.SegmentedButton;
import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.baseclass.BaseActivity;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.CarModel;
import com.luta.models.UserCarModel;
import com.luta.utils.Commons;

import static com.luta.utils.Commons.addCar;

public class AddCar extends BaseActivity implements ResponseInterface {
    String[] country = {"India", "USA", "China", "Japan", "Other"};
    private int vehicleType;
    private UserCarModel userCarModel;
    private boolean updateCar;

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

        gasolineText.setOnClickListener(view -> {
            vehicleType = 2;
        });

        electricText.setOnClickListener(view -> vehicleType = 0);
        hybridText.setOnClickListener(view -> vehicleType = 1);

        backButton.setOnClickListener(view -> finish());

        updateCar = getIntent().getBooleanExtra("updateCar", true);

        if (updateCar) {
            titleText.setText("Update Car");

            userCarModel = getIntent().getParcelableExtra("carModel");
        } else {
            titleText.setText("Add Car");
        }

        nextButton.setOnClickListener(view -> {
            if (carYearText.getText().toString().equalsIgnoreCase("")) {
                Commons.showSnackbar(AddCar.this, "Please Enter Car Year", false);
            } else if (carMakeText.getText().toString().equalsIgnoreCase("")) {
                Commons.showSnackbar(AddCar.this, "Please Enter Car Make", false);
            } else if (carModelText.getText().toString().equalsIgnoreCase("")) {
                Commons.showSnackbar(AddCar.this, "Please Enter Car Model", false);
            } else {
                CarModel carModel = new CarModel();
                carModel.car_make = carMakeText.getText().toString().trim();
                carModel.car_model = carModelText.getText().toString().trim();
                carModel.car_year = Integer.parseInt(carYearText.getText().toString().trim());
                carModel.vehicle_class = "";

                UserCarModel userCarModel = new UserCarModel();
                userCarModel.carModel = carModel;
                userCarModel.car_type = String.valueOf(vehicleType);
                if (updateCar) {
                    userCarModel.fk_car_id = this.userCarModel.fk_car_id;
                    updateUserCar(this, userCarModel.fk_car_id, userCarModel, Commons.updateCar);
                } else {
                    userCarModel.fk_car_id = 0;
                    addUserCar(this, userCarModel, addCar);
                }
            }
        });

        carYearText.setOnClickListener(view -> carYearSpinner.performClick());

        carMakeText.setOnClickListener(view -> carMakeSpinner.performClick());

        carModelText.setOnClickListener(view -> carYearSpinner.performClick());

        ArrayAdapter spinnerAdapter = new ArrayAdapter(this, R.layout.activity_spinner, country);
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

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(addCar)) {
            Commons.showSnackbar(this, "Car Added", true);
            finish();
        } else if (apiTag.equalsIgnoreCase(Commons.updateCar)) {
            Commons.showSnackbar(this, "Car Update", true);
            finish();
        }
    }
}