package com.luta.carbon.calculator.logs;

import static com.luta.carbon.calculator.application.LutaApplication.getAppContext;
import static com.luta.carbon.calculator.utils.Commons.appendLog;
import static com.luta.carbon.calculator.utils.Commons.createNewTrip;
import static com.luta.carbon.calculator.utils.Commons.insertApiCall;
import static com.luta.carbon.calculator.utils.Commons.round;
import static com.luta.carbon.calculator.utils.Commons.tripId;

import android.app.IntentService;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import com.google.android.gms.location.ActivityRecognitionResult;
import com.google.android.gms.location.DetectedActivity;
import com.luta.carbon.calculator.database.AppDatabase;
import com.luta.carbon.calculator.entities.DetectTrip;
import com.luta.carbon.calculator.entities.TripDetails;
import com.luta.carbon.calculator.services.LocationService;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class DetectedActivitiesIntentService extends IntentService {

    protected static final String TAG = DetectedActivitiesIntentService.class.getSimpleName();

    public DetectedActivitiesIntentService() {
        super(TAG);
    }

    @Override
    public void onCreate() {
        super.onCreate();
    }

    @SuppressWarnings("unchecked")
    @Override
    protected void onHandleIntent(Intent intent) {
        ActivityRecognitionResult result = ActivityRecognitionResult.extractResult(intent);

        // Get the list of the probable activities associated with the current state of the
        // device. Each activity is associated with a confidence level, which is an int between
        // 0 and 100.
        ArrayList<DetectedActivity> detectedActivities = (ArrayList) result.getProbableActivities();

        for (DetectedActivity activity : detectedActivities) {
            appendLog("Detected activity: " + activity.getType() + ", " + activity.getConfidence());
            Log.e(TAG, "Detected activity: " + activity.getType() + ", " + activity.getConfidence());

            setTask(activity);
        }
    }

    private void setTask(DetectedActivity activity) {
        AsyncTask.execute(() -> {
            new Handler(Looper.getMainLooper()).post(() -> {
                if (activity.getType() == DetectedActivity.WALKING && activity.getConfidence() == 100) {
                    DetectTrip detectTrip = AppDatabase.getInstance(getAppContext()).detectTripDao().getLastTripStatus(LocationService.walking);
                    boolean isTripStarted = detectTrip != null && detectTrip.running == 1;

                    if (isTripStarted) {
                        completeTrip(detectTrip);
                    } else {
                        tripDetected(LocationService.walking);
                    }
                } else if (activity.getType() == DetectedActivity.RUNNING && activity.getConfidence() == 100) {
                    DetectTrip detectTrip = AppDatabase.getInstance(getAppContext()).detectTripDao().getLastTripStatus(LocationService.running);
                    boolean isTripStarted = detectTrip != null && detectTrip.running == 1;

                    if (isTripStarted) {
                        completeTrip(detectTrip);
                    } else {
                        tripDetected(LocationService.running);
                    }
                } else if (activity.getType() == DetectedActivity.IN_VEHICLE && activity.getConfidence() == 100) {
                    DetectTrip detectTrip = AppDatabase.getInstance(getAppContext()).detectTripDao().getLastTripStatus(LocationService.car);
                    boolean isTripStarted = detectTrip != null && detectTrip.running == 1;

                    if (isTripStarted) {
                        completeTrip(detectTrip);
                    } else {
                        tripDetected(LocationService.car);
                    }
                } else if (activity.getType() == DetectedActivity.ON_BICYCLE && activity.getConfidence() == 100) {
                    DetectTrip detectTrip = AppDatabase.getInstance(getAppContext()).detectTripDao().getLastTripStatus(LocationService.running);
                    boolean isTripStarted = detectTrip != null && detectTrip.running == 1;

                    if (isTripStarted) {
                        completeTrip(detectTrip);
                    } else {
                        tripDetected(LocationService.running);
                    }
                }
            });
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
            String text = "Size: " + finalTrips.size() + " Speed" + finalSpeed + " Distance:" + distance + " Time:" + time + " First:" + finalTrips.get(0).id + " Last:" + finalTrips.get(finalTrips.size() - 1).id;
            appendLog("Trip Api Called\n" + text);
            insertApiCall(String.valueOf(detectTrip.trip_mode), distance, detectTrip);
        } else {
            if (finalTrips.size() > 0) {
                String text = "Size: " + finalTrips.size() + " Speed" + finalSpeed + " Distance:" + distance + " Time:" + time + " First:" + finalTrips.get(0).id + " Last:" + finalTrips.get(finalTrips.size() - 1).id;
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
}