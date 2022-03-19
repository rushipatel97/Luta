package com.luta.services;

import static com.luta.utils.Commons.isTripOver;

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
import com.luta.R;
import com.luta.application.LutaApplication;
import com.luta.database.AppDatabase;
import com.luta.entities.TripDetails;
import com.luta.utils.LutaPreferences;

import java.util.Calendar;

public class LocationService extends Service {

    private static final long UPDATE_INTERVAL_IN_MILLISECONDS = 5000;
    private FusedLocationProviderClient mFusedLocationClient;
    private LocationRequest locationRequest;

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public void onCreate() {
        super.onCreate();

        String NOTIFICATION_CHANNEL_ID = "my_notification_location";
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, NOTIFICATION_CHANNEL_ID)
                .setOngoing(false)
                .setContentTitle("Why are we tracking?")
                .setContentText("Tracking helps us to get all the data and we can provide you with best results.")
                .setSmallIcon(R.drawable.ic_launcher_background);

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

            isTripOver();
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
        mFusedLocationClient.removeLocationUpdates(locationCallback);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        stopLocationUpdates();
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