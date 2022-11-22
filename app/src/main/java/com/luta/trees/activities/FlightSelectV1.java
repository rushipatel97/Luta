package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.addFlight;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.FlightModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.luta.trees.utils.NDSpinner;

import java.util.ArrayList;

public class FlightSelectV1 extends BaseActivity implements ResponseInterface {

    private int whichIndex = 0;
    private int flightOption = 0;
    private boolean isFirst = true;
    private FlightModel model;
    private boolean inAppEdit;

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

        boolean isEdit = getIntent().getBooleanExtra("isEdit", false);
        inAppEdit = getIntent().getBooleanExtra("inAppEdit", false);

        ImageView backIcon = findViewById(R.id.backIcon);

        if (inAppEdit) {
            backIcon.setVisibility(View.VISIBLE);
        } else {
            backIcon.setVisibility(View.GONE);
        }

        backIcon.setOnClickListener(view -> finish());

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

        if (isEdit) {
            model = getIntent().getParcelableExtra("model");

            kmsEditText.setText(model.air_distance);

            if (model.flight_option.equalsIgnoreCase("0")) {
                provinceEditText.setText(getResources().getString(R.string.business));
            } else if (model.flight_option.equalsIgnoreCase("1")) {
                provinceEditText.setText(getResources().getString(R.string.firstclass));
            } else if (model.flight_option.equalsIgnoreCase("2")) {
                provinceEditText.setText(getResources().getString(R.string.economy));
            }

            flightOption = Integer.parseInt(model.flight_option);

            whichIndex = Integer.parseInt(model.travel_mode);

            if (whichIndex == 0) {
                oneTo5TextView.performClick();
            } else {
                sixTo10TextView.performClick();
            }
        }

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

            if (isEdit) {
                flightModel.id = model.id;
                updateFlightAudit(this, flightModel, addFlight);
            } else {
                addFlightAudit(this, flightModel, addFlight);
            }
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
        if (inAppEdit) {
            super.onBackPressed();
        }
    }
}