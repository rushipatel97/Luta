package com.luta.carbon.calculator.activities;

import static com.luta.carbon.calculator.utils.Commons.addFlight;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.baseclass.BaseActivity;
import com.luta.carbon.calculator.interfaces.ResponseInterface;
import com.luta.carbon.calculator.models.FlightModel;
import com.luta.carbon.calculator.utils.Commons;
import com.luta.carbon.calculator.utils.LutaPreferences;
import com.luta.carbon.calculator.utils.NDSpinner;

import java.util.ArrayList;

public class FlightSelectV1 extends BaseActivity implements ResponseInterface {

    private int whichIndex = 0;
    private int flightOption = 0;
    private boolean isFirst = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.flight_details_v1);

        ImageView oneTo5TextView = findViewById(R.id.oneTo5TextView);
        ImageView sixTo10TextView = findViewById(R.id.sixTo10TextView);
        TextView nextButton = findViewById(R.id.nextButton);
        EditText provinceEditText = findViewById(R.id.provinceEditText);
        EditText kmsEditText = findViewById(R.id.kmsEditText);
        NDSpinner citySpinner = findViewById(R.id.citySpinner);

        ArrayList<String> trips = new ArrayList<>();
        trips.add(getResources().getString(R.string.business));
        trips.add(getResources().getString(R.string.firstclass));
        trips.add(getResources().getString(R.string.economy));

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, R.layout.activity_spinner, trips);
        spinnerAdapter.setDropDownViewResource(R.layout.activity_spinner);
        citySpinner.setAdapter(spinnerAdapter);

        citySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (isFirst) {
                    isFirst = false;
                    return;
                }
                flightOption = i;
                provinceEditText.setText(trips.get(i));
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        provinceEditText.setOnClickListener(view -> {
            citySpinner.performClick();
        });

        oneTo5TextView.setOnClickListener(view -> {
            whichIndex = 0;
            setView(oneTo5TextView, sixTo10TextView);
        });

        sixTo10TextView.setOnClickListener(view -> {
            whichIndex = 1;
            setView(sixTo10TextView, oneTo5TextView);
        });

        nextButton.setOnClickListener(view -> {

            String kms = kmsEditText.getText().toString().trim();
            String province = provinceEditText.getText().toString().trim();

            if (kms.equalsIgnoreCase("")) {
                showMessage(getString(R.string.enter_air_dista));
                return;
            }
            if (province.equalsIgnoreCase("")) {
                showMessage(getString(R.string.select_please_flight_option));
                return;
            }

            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

            FlightModel flightModel = new FlightModel();
            flightModel.air_distance = kms;
            flightModel.fk_user_id = userId;
            flightModel.flight_option = String.valueOf(flightOption);
            flightModel.travel_mode = String.valueOf(whichIndex);

            addFlightAudit(this, flightModel, addFlight);
        });
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(addFlight)) {
            setResult(RESULT_OK);
            finish();
        }
    }

    private void setView(ImageView imageView, ImageView unselected) {
        imageView.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        unselected.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
    }

    @Override
    public void onBackPressed() {

    }
}