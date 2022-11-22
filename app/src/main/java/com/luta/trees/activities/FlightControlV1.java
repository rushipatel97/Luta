package com.luta.trees.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

import java.util.Calendar;

public class FlightControlV1 extends BaseActivity implements ResponseInterface {

    private int whichIndex = 1;
    private UserModel userModel;
    private boolean isUpdateBoarding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.flight_control_v1);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        isUpdateBoarding = getIntent().getBooleanExtra("isUpdateBoarding", false);

        ImageView oneTo5TextView = findViewById(R.id.oneTo5TextView);
        ImageView sixTo10TextView = findViewById(R.id.sixTo10TextView);
        TextView nextButton = findViewById(R.id.nextButton);

        oneTo5TextView.setOnClickListener(view -> {
            whichIndex = 1;
            setView(oneTo5TextView, sixTo10TextView);
        });

        sixTo10TextView.setOnClickListener(view -> {
            whichIndex = 0;
            setView(sixTo10TextView, oneTo5TextView);
        });

        nextButton.setOnClickListener(view -> {

            userModel.air_travel_every_year = String.valueOf(whichIndex);
            updateUser(this, userModel, Commons.updateUser);
        });

        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        getUserDetailsById(this, userId, "getProfile");
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getProfile")) {
            userModel = UserModel.getUserModel(jsonElement);

            /*if (userModel != null && userModel.location_permission_give.equalsIgnoreCase("1")){
                if (Commons.checkLocationPermission(FlightControlV1.this)) {
                    setTripId();
                }
            }*/
        } else if (apiTag.equalsIgnoreCase(Commons.updateUser)) {
            if (isUpdateBoarding) {
                setResult(RESULT_OK);
                finish();
                return;
            }

            LutaPreferences.getInstance().getEditor().putBoolean(Commons.flightAdded, true).apply();
            LutaPreferences.getInstance().getEditor().putLong(Commons.flighDate, Calendar.getInstance().getTimeInMillis() - (2 * 60 * 60 * 1000)).apply();

            Intent intent = new Intent(this, FoodControlV1.class);
            startActivity(intent);
        }
    }

    private void setView(ImageView imageView, ImageView unselected) {
        imageView.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        unselected.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
    }
}