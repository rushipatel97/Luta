

package com.luta.carbon.calculator.services;

import static com.luta.carbon.calculator.application.LutaApplication.getAppContext;
import static com.luta.carbon.calculator.utils.Commons.appendLog;
import static com.luta.carbon.calculator.utils.Commons.createNewTrip;
import static com.luta.carbon.calculator.utils.Commons.insertApiCall;
import static com.luta.carbon.calculator.utils.Commons.round;
import static com.luta.carbon.calculator.utils.Commons.tripId;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.AsyncTask;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;

import com.google.android.gms.location.ActivityRecognition;
import com.google.android.gms.location.ActivityTransition;
import com.google.android.gms.location.ActivityTransitionEvent;
import com.google.android.gms.location.ActivityTransitionRequest;
import com.google.android.gms.location.ActivityTransitionResult;
import com.google.android.gms.location.DetectedActivity;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.Task;
import com.luta.carbon.calculator.BuildConfig;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.application.LutaApplication;
import com.luta.carbon.calculator.database.AppDatabase;
import com.luta.carbon.calculator.entities.DetectTrip;
import com.luta.carbon.calculator.entities.TripDetails;
import com.luta.carbon.calculator.utils.LutaPreferences;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class LocationService extends Service {
    private static final String TAG = LocationService.class.getSimpleName();

    private static final long UPDATE_INTERVAL_IN_MILLISECONDS = 5000;
    private FusedLocationProviderClient mFusedLocationClient;
    private LocationRequest locationRequest;
    public static final int walking = 5;
    public static final int running = 4;
    public static final int car = 0;
    private PendingIntent mPendingIntent;

    private final String TRANSITIONS_RECEIVER_ACTION =
            BuildConfig.APPLICATION_ID + "TRANSITIONS_RECEIVER_ACTION";

    IBinder mBinder = new LocationService.LocalBinder();

    public class LocalBinder extends Binder {
        public LocationService getServerInstance() {
            return LocationService.this;
        }
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return mBinder;
    }

    @Override
    public void onCreate() {
        super.onCreate();


        List<ActivityTransition> transitions = new ArrayList<>();

        transitions.add(
                new ActivityTransition.Builder()
                        .setActivityType(DetectedActivity.IN_VEHICLE)
                        .setActivityTransition(ActivityTransition.ACTIVITY_TRANSITION_ENTER)
                        .build());

        transitions.add(
                new ActivityTransition.Builder()
                        .setActivityType(DetectedActivity.IN_VEHICLE)
                        .setActivityTransition(ActivityTransition.ACTIVITY_TRANSITION_EXIT)
                        .build());

        transitions.add(
                new ActivityTransition.Builder()
                        .setActivityType(DetectedActivity.WALKING)
                        .setActivityTransition(ActivityTransition.ACTIVITY_TRANSITION_ENTER)
                        .build());

        transitions.add(
                new ActivityTransition.Builder()
                        .setActivityType(DetectedActivity.WALKING)
                        .setActivityTransition(ActivityTransition.ACTIVITY_TRANSITION_EXIT)
                        .build());

        transitions.add(
                new ActivityTransition.Builder()
                        .setActivityType(DetectedActivity.RUNNING)
                        .setActivityTransition(ActivityTransition.ACTIVITY_TRANSITION_ENTER)
                        .build());

        transitions.add(
                new ActivityTransition.Builder()
                        .setActivityType(DetectedActivity.RUNNING)
                        .setActivityTransition(ActivityTransition.ACTIVITY_TRANSITION_EXIT)
                        .build());

        transitions.add(
                new ActivityTransition.Builder()
                        .setActivityType(DetectedActivity.ON_BICYCLE)
                        .setActivityTransition(ActivityTransition.ACTIVITY_TRANSITION_ENTER)
                        .build());

        transitions.add(
                new ActivityTransition.Builder()
                        .setActivityType(DetectedActivity.ON_BICYCLE)
                        .setActivityTransition(ActivityTransition.ACTIVITY_TRANSITION_EXIT)
                        .build());

        ActivityTransitionRequest request = new ActivityTransitionRequest(transitions);


        //Intent mIntentService = new Intent(getAppContext(), DetectedActivitiesIntentService.class);
        //mPendingIntent = PendingIntent.getService(getAppContext(), 1, mIntentService, PendingIntent.FLAG_UPDATE_CURRENT);

        Intent mIntentService = new Intent(TRANSITIONS_RECEIVER_ACTION);
        mPendingIntent = PendingIntent.getBroadcast(getAppContext(), 0, mIntentService, PendingIntent.FLAG_IMMUTABLE);
        requestActivityUpdatesButtonHandler(request, mPendingIntent);
        TransitionsReceiver mTransitionsReceiver = new TransitionsReceiver();
        registerReceiver(mTransitionsReceiver, new IntentFilter(TRANSITIONS_RECEIVER_ACTION));

        createNewTrip("New Trip");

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

            AsyncTask.execute(() -> {
                DetectTrip detectTrip = AppDatabase.getInstance(getAppContext()).detectTripDao().getLastTripStatus();

                if (detectTrip != null && detectTrip.running == 1) {
                    TripDetails tripDetails = new TripDetails();
                    tripDetails.tripId = LutaPreferences.getInstance().getPref().getInt("tripId", 0);
                    tripDetails.created = Calendar.getInstance().getTimeInMillis();
                    tripDetails.timeStamp = Calendar.getInstance().getTimeInMillis();
                    tripDetails.latitude = currentLocation.getLatitude();
                    tripDetails.longitude = currentLocation.getLongitude();
                    if (currentLocation.hasSpeed()) {
                        tripDetails.speed = (double) currentLocation.getSpeed() * 3.6;
                    } else {
                        tripDetails.speed = 0.0;
                    }

                    AsyncTask.execute(() -> AppDatabase.getInstance(getApplicationContext()).tripDetailsDao().insert(tripDetails));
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

    /*private void logicForStartingNewTrip() {
        if (lastMillis == 0) {
            lastMillis = Calendar.getInstance().getTimeInMillis();
            return;
        }
        if (lastMillis + checkStartripTimer < Calendar.getInstance().getTimeInMillis()) {
            lastMillis = Calendar.getInstance().getTimeInMillis();

            AsyncTask.execute(() -> {
                int tripId = Commons.tripId = LutaPreferences.getInstance().getPref().getInt("tripId", 0);
                List<TripDetails> trips = AppDatabase.getInstance(getAppContext()).tripDetailsDao().getAllLast(tripId);

                double speed = 0;
                for (int i = 0; i < trips.size(); i++) {
                    speed = speed + trips.get(i).speed;
                }

                speed = speed / trips.size();

                int modeOfTransportation = -1;
                if (speed >= 1 && speed <= 5) {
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
                    detectTrip.tripId = tripId;
                    detectTrip.trip_mode = modeOfTransportation;

                    appendLog("Trip Detected");
                    AppDatabase.getInstance(getApplicationContext()).detectTripDao().insert(detectTrip);
                } else {
                    appendLog("Data Removed");

                    AppDatabase.getInstance(getAppContext()).tripDetailsDao().deleteAll(tripId);
                }
            });
        }
    }

    private void logicForEndingATrip(DetectTrip detectTrip) {
        if (lastMillis + checkEndTripTimer < Calendar.getInstance().getTimeInMillis()) {
            lastMillis = Calendar.getInstance().getTimeInMillis();

            int tripId = Commons.tripId = LutaPreferences.getInstance().getPref().getInt("tripId", 0);

            long ts = Calendar.getInstance().getTimeInMillis()*//* - checkEndTripTimer*//*;
            List<TripDetails> trips = AppDatabase.getInstance(getAppContext()).tripDetailsDao().getAll(tripId, ts);

            double speed = 0;
            for (int i = 0; i < trips.size(); i++) {
                speed = speed + trips.get(i).speed;
            }
            if (trips.size() == 0) {
                speed = 0;
            } else {
                speed = speed / trips.size();
            }

            // When trip ended, remove last 30 seconds data.
            if (detectTrip.trip_mode == walking) {
                if (speed < 1 || speed > 5) {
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
        appendLog("Trip End Detected");

        detectTrip.running = 0;
        detectTrip.tripId = tripId;
        AppDatabase.getInstance(getApplicationContext()).detectTripDao().update(detectTrip);

        long l = Calendar.getInstance().getTimeInMillis() - checkEndTripTimer;
        List<TripDetails> finalTrips = AppDatabase.getInstance(getAppContext()).tripDetailsDao().getAllFinalTrips(tripId);

        double finalSpeed = 0;
        for (int i = 0; i < finalTrips.size(); i++) {
            finalSpeed = finalSpeed + finalTrips.get(i).speed;
        }

        finalSpeed = finalSpeed / finalTrips.size();

        if (finalTrips.size() == 0) {
            appendLog("Trip Discarded");
            createNewTrip("");
            return;
        }
        long time1 = finalTrips.get(0).timeStamp;
        long time2 = finalTrips.get(finalTrips.size() - 1).timeStamp;

        long time = time2 - time1;

        //time = time / 1000;
        double ll = (double) time / (double) 3600000;
        double distance = (ll * finalSpeed);
        distance = round(distance, 2);

        if (distance > 0) {
            String text = "Size: " + finalTrips.size() + " Speed" + finalSpeed + " Distance:" + distance + " EndTrip Before" + l + " Time:" + time + " First:" + finalTrips.get(0).id + " Last:" + finalTrips.get(finalTrips.size() - 1).id;
            appendLog("1) " + text);
            insertApiCall(String.valueOf(detectTrip.trip_mode), distance, detectTrip);
        } else {
            if (finalTrips.size() > 0) {
                String text = "Size: " + finalTrips.size() + " Speed" + finalSpeed + " Distance:" + distance + " EndTrip Before" + l + " Time:" + time + " First:" + finalTrips.get(0).id + " Last:" + finalTrips.get(finalTrips.size() - 1).id;
                createNewTrip(text);
                appendLog("2) " + text);
            } else {
                String text = "Size: " + finalTrips.size() + " Speed" + finalSpeed + " Distance:" + distance + " EndTrip Before" + l + " Time:" + time;
                createNewTrip(text);
                appendLog("3) " + text);
            }
            AsyncTask.execute(() -> {
                detectTrip.uploaded = 2;
                AppDatabase.getInstance(getAppContext()).detectTripDao().update(detectTrip);
            });
        }
    }*/

    public void requestActivityUpdatesButtonHandler(ActivityTransitionRequest request, PendingIntent myPendingIntent) {
        Task<Void> task = ActivityRecognition.getClient(getAppContext())
                .requestActivityTransitionUpdates(request, myPendingIntent);

        task.addOnSuccessListener(
                result -> {
                    // Handle success
                }
        );

        task.addOnFailureListener(
                e -> {
                    // Handle error
                }
        );

    }

    /*public void removeActivityUpdatesButtonHandler() {
        Task<Void> task = mActivityRecognitionClient.removeActivityUpdates(
                mPendingIntent);
        task.addOnSuccessListener(result -> Toast.makeText(getApplicationContext(),
                "Removed activity updates successfully!",
                Toast.LENGTH_SHORT)
                .show());

        task.addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                Toast.makeText(getApplicationContext(), "Failed to remove activity updates!",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }*/

    public class TransitionsReceiver extends BroadcastReceiver {

        @Override
        public void onReceive(Context context, Intent intent) {

            if (!TextUtils.equals(TRANSITIONS_RECEIVER_ACTION, intent.getAction())) {
                return;
            }

            if (ActivityTransitionResult.hasResult(intent)) {
                ActivityTransitionResult result = ActivityTransitionResult.extractResult(intent);
                for (ActivityTransitionEvent event : result.getTransitionEvents()) {
                    appendLog("Detected activity: " + toActivityString(event.getActivityType()) + ", " + toTransitionType(event.getTransitionType()));
                    Log.d(TAG, "Detected activity: " + toActivityString(event.getActivityType()) + ", " + toTransitionType(event.getTransitionType()));

                    setTask(event.getActivityType(), event.getTransitionType() == 0);

                }
            }
        }
    }


    private void setTask(int activity, boolean isEnter) {
        AsyncTask.execute(() -> {
                if (activity == DetectedActivity.WALKING) {
                    DetectTrip detectTrip = AppDatabase.getInstance(getAppContext()).detectTripDao().getLastTripStatus(LocationService.walking);

                    if (!isEnter) {
                        completeTrip(detectTrip);
                    } else {
                        tripDetected(LocationService.walking);
                    }
                } else if (activity == DetectedActivity.RUNNING) {
                    DetectTrip detectTrip = AppDatabase.getInstance(getAppContext()).detectTripDao().getLastTripStatus(LocationService.running);

                    if (!isEnter) {
                        completeTrip(detectTrip);
                    } else {
                        tripDetected(LocationService.running);
                    }
                } else if (activity == DetectedActivity.IN_VEHICLE) {
                    DetectTrip detectTrip = AppDatabase.getInstance(getAppContext()).detectTripDao().getLastTripStatus(LocationService.car);

                    if (!isEnter) {
                        completeTrip(detectTrip);
                    } else {
                        tripDetected(LocationService.car);
                    }
                } else if (activity == DetectedActivity.ON_BICYCLE) {
                    DetectTrip detectTrip = AppDatabase.getInstance(getAppContext()).detectTripDao().getLastTripStatus(LocationService.running);

                    if (!isEnter) {
                        completeTrip(detectTrip);
                    } else {
                        tripDetected(LocationService.running);
                    }
                }
        });
    }

    private void tripDetected(int modeOfTransportation) {
        DetectTrip detectTrip = new DetectTrip();
        detectTrip.created = Calendar.getInstance().getTimeInMillis();
        detectTrip.running = 1;
        detectTrip.tripId = tripId;
        detectTrip.trip_mode = modeOfTransportation;

        appendLog("Trip Detected " + modeOfTransportation);
        AppDatabase.getInstance(getApplicationContext()).detectTripDao().insert(detectTrip);
    }

    private void completeTrip(DetectTrip detectTrip) {
        appendLog("Trip End Detected");

        detectTrip.running = 0;
        AppDatabase.getInstance(getApplicationContext()).detectTripDao().update(detectTrip);

        List<TripDetails> finalTrips = AppDatabase.getInstance(getAppContext()).tripDetailsDao().getAllFinalTrips(detectTrip.tripId);

        double finalSpeed = 0;
        for (int i = 0; i < finalTrips.size(); i++) {
            finalSpeed = finalSpeed + finalTrips.get(i).speed;
        }

        finalSpeed = finalSpeed / finalTrips.size();

        if (finalTrips.size() == 0) {
            appendLog("Trip Discarded");
            createNewTrip("Last Trip Discarded");
            return;
        }
        long time1 = finalTrips.get(0).timeStamp;
        long time2 = finalTrips.get(finalTrips.size() - 1).timeStamp;

        long time = time2 - time1;

        //time = time / 1000;
        double ll = (double) time / (double) 3600000;
        double distance = (ll * finalSpeed);
        distance = round(distance, 2);

        if (distance > 0) {
            String text = "Size: " + finalTrips.size() + " Speed: " + finalSpeed + " Distance: " + distance + " Time: " + time + " First: " + finalTrips.get(0).id + " Last: " + finalTrips.get(finalTrips.size() - 1).id;
            appendLog("Trip Api Called\n" + text);
            insertApiCall(String.valueOf(detectTrip.trip_mode), distance, detectTrip);
        } else {
            if (finalTrips.size() > 0) {
                String text = "Size: " + finalTrips.size() + " Speed: " + finalSpeed + " Distance: " + distance + " Time: " + time + " First: " + finalTrips.get(0).id + " Last: " + finalTrips.get(finalTrips.size() - 1).id;
                createNewTrip(text);
                appendLog("Trip Api Not called as distance is 0\n" + text);
            } else {
                String text = "Size: " + finalTrips.size() + " Speed" + finalSpeed + " Distance:" + distance + " Time:" + time;
                createNewTrip(text);
                appendLog("Trip Api Not called as distance is 0 & No data to calculate\n" + text);
            }
            AsyncTask.execute(() -> {
                detectTrip.uploaded = 2;
                AppDatabase.getInstance(getAppContext()).detectTripDao().update(detectTrip);
            });
        }
    }

    private static String toActivityString(int activity) {
        switch (activity) {
            case DetectedActivity.STILL:
                return "STILL";
            case DetectedActivity.WALKING:
                return "WALKING";
            case DetectedActivity.IN_VEHICLE:
                return "IN_VEHICLE";
            case DetectedActivity.ON_BICYCLE:
                return "ON_BICYCLE";
            case DetectedActivity.ON_FOOT:
                return "ON_FOOT";
            case DetectedActivity.RUNNING:
                return "RUNNING";
            default:
                return "UNKNOWN";
        }
    }

    private static String toTransitionType(int transitionType) {
        switch (transitionType) {
            case ActivityTransition.ACTIVITY_TRANSITION_ENTER:
                return "ENTER";
            case ActivityTransition.ACTIVITY_TRANSITION_EXIT:
                return "EXIT";
            default:
                return "UNKNOWN";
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
