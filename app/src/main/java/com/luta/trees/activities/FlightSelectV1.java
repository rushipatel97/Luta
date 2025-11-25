package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.addFlight;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.R;
import com.luta.trees.adapters.AutoSuggestAdapter;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.AirportModel;
import com.luta.trees.models.FlightModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.luta.trees.utils.NDSpinner;

import java.util.ArrayList;

public class FlightSelectV1 extends BaseActivity implements ResponseInterface {

    private int businessTrip = 0;
    private int whichIndex = 0;
    private int flightOption = 0;
    private boolean isFirst = true;
    private FlightModel model;
    private boolean inAppEdit;
    private static final int TRIGGER_AUTO_COMPLETE = 100;
    private static final int TRIGGER_AUTO_COMPLETE_TO = 101;
    private static final long AUTO_COMPLETE_DELAY = 300;
    private Handler handler;
    private AutoSuggestAdapter autoSuggestAdapter;
    private Handler handlerTo;
    private AutoSuggestAdapter autoSuggestAdapterTo;
    private ArrayList<AirportModel> airportModelsTo = new ArrayList<>();
    private ArrayList<AirportModel> airportModelsFrom = new ArrayList<>();

    private int toAirportId = 0;
    private int fromAirportId = 0;
    private double kms = 0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.flight_details_v1);

        ImageView oneTo5TextView = findViewById(R.id.oneTo5TextView);
        ImageView sixTo10TextView = findViewById(R.id.sixTo10TextView);
        ImageView noTextView = findViewById(R.id.noTextView);
        ImageView yesTextView = findViewById(R.id.yesTextView);
        TextView nextButton = findViewById(R.id.nextButton);
        EditText provinceEditText = findViewById(R.id.provinceEditText);
        AppCompatAutoCompleteTextView fromStationEditText = findViewById(R.id.fromStationEditText);
        AppCompatAutoCompleteTextView toStationEditText = findViewById(R.id.toStationEditText);
        //EditText kmsEditText = findViewById(R.id.kmsEditText);
        NDSpinner citySpinner = findViewById(R.id.citySpinner);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                nextButton.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
            }
        }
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

        noTextView.setOnClickListener(view -> {
            businessTrip = 0;
            setView(noTextView, yesTextView);
        });

        yesTextView.setOnClickListener(view -> {
            businessTrip = 1;
            setView(yesTextView, noTextView);
        });

        if (isEdit) {
            model = getIntent().getParcelableExtra("model");

            //kmsEditText.setText(model.air_distance);

            if (model.flight_option.equalsIgnoreCase("0")) {
                provinceEditText.setText(getResources().getString(R.string.business));
            } else if (model.flight_option.equalsIgnoreCase("1")) {
                provinceEditText.setText(getResources().getString(R.string.firstclass));
            } else if (model.flight_option.equalsIgnoreCase("2")) {
                provinceEditText.setText(getResources().getString(R.string.economy));
            }

            fromStationEditText.setText(model.departure_airport);
            toStationEditText.setText(model.arrival_airport);
            kms = Double.parseDouble(model.air_distance);

            fromAirportId = model.fk_departure_airport_id;
            toAirportId = model.fk_arrival_airport_id;

            flightOption = Integer.parseInt(model.flight_option);

            whichIndex = Integer.parseInt(model.travel_mode);

            if (whichIndex == 0) {
                oneTo5TextView.performClick();
            } else {
                sixTo10TextView.performClick();
            }
        }

        nextButton.setOnClickListener(view -> {

            //String kms = kmsEditText.getText().toString().trim();
            String province = provinceEditText.getText().toString().trim();

            if (fromStationEditText.getText().toString().trim().equalsIgnoreCase("") || toStationEditText.getText().toString().trim().equalsIgnoreCase("")){
                showMessage(getString(R.string.str_please_select_departure_airport_and_arrival_airport));
                return;
            }

           /* if (kms.equalsIgnoreCase("")) {
                showMessage(getString(R.string.enter_air_dista));
                return;
            }*/
            if (province.equalsIgnoreCase("")) {
                showMessage(getString(R.string.select_please_flight_option));
                return;
            }

            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

            FlightModel flightModel = new FlightModel();

            if (isEdit && (fromAirportId == 0 || toAirportId == 0)){
                flightModel.air_distance = model.air_distance;
            }else{
                flightModel.air_distance = String.valueOf(kms);
            }

            flightModel.fk_user_id = userId;
            flightModel.flight_option = String.valueOf(flightOption);
            flightModel.travel_mode = String.valueOf(whichIndex);
            flightModel.business_trip = String.valueOf(businessTrip);
            flightModel.departure_airport = fromStationEditText.getText().toString().trim();
            flightModel.arrival_airport = toStationEditText.getText().toString().trim();
            flightModel.fk_departure_airport_id = fromAirportId;
            flightModel.fk_arrival_airport_id = toAirportId;

            Intent intent = new Intent(this, FlightOffsetV1.class);
            intent.putExtra("isEdit", isEdit);
            intent.putExtra("inAppEdit", inAppEdit);
            intent.putExtra("isFlightModel", true);
            intent.putExtra("flightModel", flightModel);
            if (isEdit){
                FlightModel model = getIntent().getParcelableExtra("model");
                intent.putExtra("model", model);
            }
            startActivityForResult(intent, 112);

            /*if (isEdit) {
                flightModel.id = model.id;
                updateFlightAudit(this, flightModel, addFlight);
            } else {
                addFlightAudit(this, flightModel, addFlight);
            }*/
        });

        autoSuggestAdapter = new AutoSuggestAdapter(this,
                android.R.layout.simple_dropdown_item_1line);
        fromStationEditText.setThreshold(2);
        fromStationEditText.setAdapter(autoSuggestAdapter);
        fromStationEditText.setOnItemClickListener(
                (parent, view, position, id) -> {

                    for (int i = 0; i < airportModelsFrom.size(); i++){
                        String airportName = airportModelsFrom.get(i).name + " (" + airportModelsFrom.get(i).code + ")";
                        if (airportName.equalsIgnoreCase(autoSuggestAdapter.getObject(position))){
                            fromAirportId = airportModelsFrom.get(i).id;
                            break;
                        }
                    }

                    if (fromAirportId > 0 && toAirportId > 0){
                        getdistancebetweenairport(this, fromAirportId, toAirportId, "airportDistance");
                    }
                    //showMessage(autoSuggestAdapter.getObject(position));
                });
        fromStationEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int
                    count, int after) {
            }
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                handler.removeMessages(TRIGGER_AUTO_COMPLETE);
                handler.sendEmptyMessageDelayed(TRIGGER_AUTO_COMPLETE, AUTO_COMPLETE_DELAY);
            }
            @Override
            public void afterTextChanged(Editable s) {
            }
        });
        handler = new Handler(msg -> {
            if (msg.what == TRIGGER_AUTO_COMPLETE) {
                if (!TextUtils.isEmpty(fromStationEditText.getText())) {

                    searchAirport(this, fromStationEditText.getText().toString().trim(), "searchAirportFrom");
                }
            }
            return false;
        });

        //To Airport
        autoSuggestAdapterTo = new AutoSuggestAdapter(this,
                android.R.layout.simple_dropdown_item_1line);
        toStationEditText.setThreshold(2);
        toStationEditText.setAdapter(autoSuggestAdapterTo);
        toStationEditText.setOnItemClickListener(
                (parent, view, position, id) -> {

                    for (int i = 0; i < airportModelsTo.size(); i++){
                        String airportName = airportModelsTo.get(i).name + " (" + airportModelsTo.get(i).code + ")";
                        if (airportName.equalsIgnoreCase(autoSuggestAdapterTo.getObject(position))){
                            toAirportId = airportModelsTo.get(i).id;
                            break;
                        }
                    }
                    if (fromAirportId > 0 && toAirportId > 0){
                        getdistancebetweenairport(this, fromAirportId, toAirportId, "airportDistance");
                    }
                   // showMessage(autoSuggestAdapterTo.getObject(position));
                });
        toStationEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int
                    count, int after) {
            }
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                handlerTo.removeMessages(TRIGGER_AUTO_COMPLETE_TO);
                handlerTo.sendEmptyMessageDelayed(TRIGGER_AUTO_COMPLETE_TO, AUTO_COMPLETE_DELAY);
            }
            @Override
            public void afterTextChanged(Editable s) {
            }
        });
        handlerTo = new Handler(msg -> {
            if (msg.what == TRIGGER_AUTO_COMPLETE_TO) {
                if (!TextUtils.isEmpty(toStationEditText.getText())) {
                    searchAirport(this, toStationEditText.getText().toString().trim(), "searchAirportTo");
                }
            }
            return false;
        });
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(addFlight)) {
            setResult(RESULT_OK);
            finish();
        } else if (apiTag.equalsIgnoreCase("searchAirportFrom")){

            airportModelsFrom = AirportModel.getAirports(jsonElement);

            ArrayList<String> stringList = new ArrayList<>();
            for (int i = 0; i < airportModelsFrom.size();i++){
                stringList.add(airportModelsFrom.get(i).name + " (" + airportModelsFrom.get(i).code + ")");
            }
            autoSuggestAdapter.setData(stringList);
            autoSuggestAdapter.notifyDataSetChanged();
        } else if (apiTag.equalsIgnoreCase("searchAirportTo")){

            airportModelsTo = AirportModel.getAirports(jsonElement);

            ArrayList<String> stringList = new ArrayList<>();
            for (int i = 0; i < airportModelsTo.size();i++){
                stringList.add(airportModelsTo.get(i).name + " (" + airportModelsTo.get(i).code + ")");
            }
            autoSuggestAdapterTo.setData(stringList);
            autoSuggestAdapterTo.notifyDataSetChanged();
        } else if (apiTag.equalsIgnoreCase("airportDistance")) {
            if (jsonElement instanceof JsonObject) {
                JsonObject jsonObject = jsonElement.getAsJsonObject();

                if (jsonObject != null) {
                    kms = Commons.getJsonDouble(jsonObject, "Kilometers");
                }
            }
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

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 112 && resultCode == RESULT_OK) {
            setResult(RESULT_OK);
            finish();
        }
    }
}