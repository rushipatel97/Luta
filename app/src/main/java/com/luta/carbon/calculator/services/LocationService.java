

package com.luta.carbon.calculator.services;

import static com.luta.carbon.calculator.application.LutaApplication.getAppContext;
import static com.luta.carbon.calculator.utils.Commons.createNewTrip;
import static com.luta.carbon.calculator.utils.Commons.insertApiCall;
import static com.luta.carbon.calculator.utils.Commons.round;
import static com.luta.carbon.calculator.utils.Commons.tripId;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.application.LutaApplication;
import com.luta.carbon.calculator.database.AppDatabase;
import com.luta.carbon.calculator.entities.DetectTrip;
import com.luta.carbon.calculator.entities.TripDetails;
import com.luta.carbon.calculator.utils.Commons;
import com.luta.carbon.calculator.utils.LutaPreferences;

import java.util.Calendar;
import java.util.List;

public class LocationService extends Service {

    private static final long UPDATE_INTERVAL_IN_MILLISECONDS = 5000;
    private FusedLocationProviderClient mFusedLocationClient;
    private LocationRequest locationRequest;
    private long lastMillis = 0;
    private static final long checkEndTripTimer = 3 * 60 * 1000;
    private static final long checkStartripTimer = 30000;
    private static final int walking = 5;
    private static final int running = 4;
    private static final int car = 0;

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public void onCreate() {
        super.onCreate();

        createNewTrip("New Entry");

        String NOTIFICATION_CHANNEL_ID = "CarbonCalculator";
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, NOTIFICATION_CHANNEL_ID)
                .setOngoing(false)
                .setContentTitle("Why are we tracking?")
                .setContentText("Tracking helps us to detect the impact.")
                .setSmallIcon(R.drawable.logo);

        /*Intent yesReceive = new Intent();
        yesReceive.setAction("STOP_ACTION");
        PendingIntent pendingIntentYes = PendingIntent.getBroadcast(this, 123, yesReceive, PendingIntent.FLAG_MUTABLE);
        builder.addAction(R.drawable.common_full_open_on_phone, "Yes", pendingIntentYes);*/

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationManager notificationManager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
            NotificationChannel notificationChannel = new NotificationChannel(NOTIFICATION_CHANNEL_ID, NOTIFICATION_CHANNEL_ID, NotificationManager.IMPORTANCE_LOW);
            notificationChannel.setDescription(NOTIFICATION_CHANNEL_ID);
            notificationChannel.setSound(null, null);
            notificationManager.createNotificationChannel(notificationChannel);
            startForeground(1, builder.build());
        }
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        initData();
        return START_STICKY;
    }

    private final LocationCallback locationCallback = new LocationCallback() {
        @Override
        public void onLocationResult(@NonNull LocationResult locationResult) {
            super.onLocationResult(locationResult);
            Location currentLocation = locationResult.getLastLocation();

            TripDetails tripDetails = new TripDetails();
            tripDetails.tripId = LutaPreferences.getInstance().getPref().getInt("tripId", 0);
            tripDetails.created = Calendar.getInstance().getTimeInMillis();
            tripDetails.timeStamp = Calendar.getInstance().getTimeInMillis();
            tripDetails.latitude = currentLocation.getLatitude();
            tripDetails.longitude = currentLocation.getLongitude();
            tripDetails.speed = (double) currentLocation.getSpeed();

            AsyncTask.execute(() -> AppDatabase.getInstance(getApplicationContext()).tripDetailsDao().insert(tripDetails));

            AsyncTask.execute(() -> {
                DetectTrip detectTrip = AppDatabase.getInstance(getAppContext()).detectTripDao().getLastTripStatus();

                if (detectTrip != null && detectTrip.running == 1) {
                    logicForEndingATrip(detectTrip);
                } else {
                    logicForStartingNewTrip();
                }
            });
            Log.d("Locations", currentLocation.getLatitude() + "," + currentLocation.getLongitude());
        }
    };

    private void startLocationUpdates() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        mFusedLocationClient.requestLocationUpdates(locationRequest,
                locationCallback, Looper.getMainLooper());
    }

    private void initData() {
        locationRequest = LocationRequest.create();
        locationRequest.setInterval(UPDATE_INTERVAL_IN_MILLISECONDS);
        locationRequest.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);

        mFusedLocationClient = LocationServices.getFusedLocationProviderClient(LutaApplication.getAppContext());

        startLocationUpdates();
    }

    private void stopLocationUpdates() {
        if (mFusedLocationClient != null && locationCallback != null) {
            mFusedLocationClient.removeLocationUpdates(locationCallback);
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        stopLocationUpdates();
    }

    private void logicForStartingNewTrip() {
        if (lastMillis == 0) {
            lastMillis = Calendar.getInstance().getTimeInMillis();
            return;
        }
        if (lastMillis + checkStartripTimer < Calendar.getInstance().getTimeInMillis()) {
            lastMillis = Calendar.getInstance().getTimeInMillis();

            AsyncTask.execute(() -> {
                int tripId = Commons.tripId = LutaPreferences.getInstance().getPref().getInt("tripId", 0);
                List<TripDetails> trips = AppDatabase.getInstance(getAppContext()).tripDetailsDao().getAll(tripId);

                double speed = 0;
                for (int i = 0; i < trips.size(); i++) {
                    speed = speed + trips.get(i).speed;
                }

                speed = speed / trips.size();

                int modeOfTransportation = -1;
                if (speed >= 0.6 && speed <= 5) {
                    modeOfTransportation = walking;
                } else if (speed > 5 && speed <= 10) {
                    modeOfTransportation = running;
                } else if (speed > 10) {
                    modeOfTransportation = car;
                }

                if (modeOfTransportation != -1) {
                    DetectTrip detectTrip = new DetectTrip();
                    detectTrip.created = Calendar.getInstance().getTimeInMillis();
                    detectTrip.running = 1;
                    detectTrip.trip_mode = modeOfTransportation;

                    AppDatabase.getInstance(getApplicationContext()).detectTripDao().insert(detectTrip);
                } else {
                    AppDatabase.getInstance(getAppContext()).tripDetailsDao().deleteAll(tripId);
                }
            });
        }
    }

    private void logicForEndingATrip(DetectTrip detectTrip) {
        if (lastMillis + checkEndTripTimer < Calendar.getInstance().getTimeInMillis()) {
            lastMillis = Calendar.getInstance().getTimeInMillis();

            int tripId = Commons.tripId = LutaPreferences.getInstance().getPref().getInt("tripId", 0);

            long ts = Calendar.getInstance().getTimeInMillis() - checkEndTripTimer;
            List<TripDetails> trips = AppDatabase.getInstance(getAppContext()).tripDetailsDao().getAll(tripId, ts);

            double speed = 0;
            for (int i = 0; i < trips.size(); i++) {
                speed = speed + trips.get(i).speed;
            }
            speed = speed / trips.size();

            // When trip ended, remove last 30 seconds data.
            if (detectTrip.trip_mode == walking) {
                if (speed < 0.6 || speed > 5) {
                    completeTrip(detectTrip);
                }
            } else if (detectTrip.trip_mode == running) {
                if (speed < 5 || speed > 10) {
                    completeTrip(detectTrip);
                }
            } else if (detectTrip.trip_mode == car) {
                if (speed < 10) {
                    completeTrip(detectTrip);
                }
            }
        }
    }

    private void completeTrip(DetectTrip detectTrip) {
        detectTrip.running = 0;
        AppDatabase.getInstance(getApplicationContext()).detectTripDao().update(detectTrip);

        long l = Calendar.getInstance().getTimeInMillis() - checkEndTripTimer;
        List<TripDetails> finalTrips = AppDatabase.getInstance(getAppContext()).tripDetailsDao().getAllFinalTrips(l, tripId);

        double finalSpeed = 0;
        for (int i = 0; i < finalTrips.size(); i++) {
            finalSpeed = finalSpeed + finalTrips.get(i).speed;
        }

        finalSpeed = finalSpeed / finalTrips.size();

        long time1 = finalTrips.get(0).timeStamp;
        long time2 = finalTrips.get(finalTrips.size() - 1).timeStamp;

        long time = time2 - time1;

        //time = time / 1000;
        double ll = (double) time / (double) 3600000;
        double distance = (ll * finalSpeed);
        distance = round(distance, 2);

        if (distance > 0) {
            insertApiCall(String.valueOf(detectTrip.trip_mode), distance, detectTrip);
        } else {
            if (finalTrips.size() > 0) {
                createNewTrip("Size: " + finalTrips.size() + " Speed" + finalSpeed + " Distance:" + distance + " EndTrip Before" + l + " Time:" + time + " First:" + finalTrips.get(0).id + " Last:" + finalTrips.get(finalTrips.size() - 1).id);
            } else {
                createNewTrip("Size: " + finalTrips.size() + " Speed" + finalSpeed + " Distance:" + distance + " EndTrip Before" + l + " Time:" + time);
            }
            AsyncTask.execute(() -> {
                detectTrip.uploaded = 2;
                AppDatabase.getInstance(getAppContext()).detectTripDao().update(detectTrip);
            });
        }
    }
}
/*Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                AsyncTask.execute(() -> {
                    GPSTracker gpsTracker = new GPSTracker(LocationService.this);


                });
            }
        }, 0, 1000);*/
