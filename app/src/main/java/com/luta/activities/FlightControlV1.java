package com.luta.activities;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.baseclass.BaseActivity;
import com.luta.database.AppDatabase;
import com.luta.entities.Trip;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.UserModel;
import com.luta.services.LocationService;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;

import java.util.Calendar;

public class FlightControlV1 extends BaseActivity implements ResponseInterface {

    private int whichIndex = 1;
    private UserModel userModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.flight_control_v1);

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

            if (userModel != null && userModel.location_permission_give.equalsIgnoreCase("1")){
                if (checkPermission()) {
                    setTripId();
                }
            }
        } else if (apiTag.equalsIgnoreCase(Commons.updateUser)) {
            LutaPreferences.getInstance().getEditor().putBoolean(Commons.flightAdded, true).apply();
            LutaPreferences.getInstance().getEditor().putLong(Commons.flighDate, Calendar.getInstance().getTimeInMillis() - (2*60*60*1000)).apply();

            Intent intent = new Intent(this, FoodControlV1.class);
            startActivity(intent);
        }
    }

    private void setView(ImageView imageView, ImageView unselected){
        imageView.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        unselected.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
    }

    @Override
    public void onBackPressed() {

    }

    private void setTripId() {
        AsyncTask.execute(() -> {

            Trip trip = new Trip();
            trip.created = Calendar.getInstance().getTimeInMillis();
            AppDatabase.getInstance(this).tripDao().insert(trip);

            Commons.tripId = AppDatabase.getInstance(this).tripDao().getLastId();
            LutaPreferences.getInstance().getEditor().putInt("tripId", Commons.tripId).apply();

            Intent serviceIntent = new Intent(this, LocationService.class);
            startService(serviceIntent);
            //bindService(serviceIntent, this, Context.BIND_AUTO_CREATE);
        });
    }
    /*private boolean isMyServiceRunning(Class<?> serviceClass) {
        ActivityManager manager = (ActivityManager) getSystemService(Context.ACTIVITY_SERVICE);
        for (ActivityManager.RunningServiceInfo service : manager.getRunningServices(Integer.MAX_VALUE)) {
            if (serviceClass.getName().equals(service.service.getClassName())) {
                return true;
            }
        }
        return false;
    }*/
}