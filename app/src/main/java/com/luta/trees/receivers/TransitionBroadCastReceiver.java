package com.luta.trees.receivers;

import static com.luta.trees.application.LutaApplication.getAppContext;
import static com.luta.trees.utils.Commons.appendLog;
import static com.luta.trees.utils.Commons.createNewTrip;
import static com.luta.trees.utils.Commons.insertApiCall;
import static com.luta.trees.utils.Commons.round;
import static com.luta.trees.utils.Commons.tripId;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;

import com.google.android.gms.location.ActivityTransition;
import com.google.android.gms.location.ActivityTransitionEvent;
import com.google.android.gms.location.ActivityTransitionResult;
import com.google.android.gms.location.DetectedActivity;
import com.luta.trees.BuildConfig;
import com.luta.trees.database.AppDatabase;
import com.luta.trees.entities.DetectTrip;
import com.luta.trees.entities.TripDetails;
import com.luta.trees.services.LocationService;
import com.luta.trees.utils.Commons;

import java.util.Calendar;
import java.util.List;

public class TransitionBroadCastReceiver extends BroadcastReceiver {
    private final String TRANSITIONS_RECEIVER_ACTION = "com.luta.trees.TRANSITIONS_RECEIVER_ACTION";

    @Override
    public void onReceive(Context context, Intent intent) {
        Log.d(LocationService.TAG, "Detected activity: 2 " + intent.getAction());

        if (!TextUtils.equals(TRANSITIONS_RECEIVER_ACTION, intent.getAction())) {
            Log.d(LocationService.TAG, "Detected activity: 3");
            return;
        }
        Log.d(LocationService.TAG, "Detected activity: 4");
        if (ActivityTransitionResult.hasResult(intent)) {
            Log.d(LocationService.TAG, "Detected activity: 5");

            ActivityTransitionResult result = ActivityTransitionResult.extractResult(intent);
            if (result != null) {
                for (ActivityTransitionEvent event : result.getTransitionEvents()) {
                    appendLog("Detected activity: " + toActivityString(event.getActivityType()) + ", " + toTransitionType(event.getTransitionType()));
                    Log.d(LocationService.TAG, "Detected activity: " + toActivityString(event.getActivityType()) + ", " + toTransitionType(event.getTransitionType()));

                    setTask(event.getActivityType(), event.getTransitionType() == 0, getAppContext());
                }
            }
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

    private void setTask(int activity, boolean isEnter, Context context) {
        try {
            AsyncTask.execute(() -> {
                Log.d(LocationService.TAG, "Detected activity2: " + toActivityString(activity));


                if (activity == DetectedActivity.WALKING) {
                    DetectTrip detectTrip = AppDatabase.getInstance(getAppContext()).detectTripDao().getLastTripStatus(LocationService.walking);

                    if (!isEnter) {
                        completeTrip(detectTrip, context);
                    } else {
                        tripDetected(LocationService.walking, context);
                    }
                } else if (activity == DetectedActivity.RUNNING) {
                    DetectTrip detectTrip = AppDatabase.getInstance(getAppContext()).detectTripDao().getLastTripStatus(LocationService.running);
                    if (!isEnter) {
                        completeTrip(detectTrip, context);
                    } else {
                        tripDetected(LocationService.running, context);
                    }
                } else if (activity == DetectedActivity.IN_VEHICLE) {
                    DetectTrip detectTrip = AppDatabase.getInstance(getAppContext()).detectTripDao().getLastTripStatus(LocationService.car);
                    if (!isEnter) {
                        completeTrip(detectTrip, context);
                    } else {
                        tripDetected(LocationService.car, context);
                    }
                } else if (activity == DetectedActivity.ON_BICYCLE) {
                    DetectTrip detectTrip = AppDatabase.getInstance(getAppContext()).detectTripDao().getLastTripStatus(LocationService.running);

                    if (!isEnter) {
                        completeTrip(detectTrip, context);
                    } else {
                        tripDetected(LocationService.running, context);
                    }
                } else if (activity == DetectedActivity.STILL) {
                    Log.d(LocationService.TAG, "STILLLLLLL");
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void tripDetected(int modeOfTransportation, Context context) {
        try {
            AsyncTask.execute(() -> {
                DetectTrip detectTrip = new DetectTrip();
                detectTrip.created = Calendar.getInstance().getTimeInMillis();
                detectTrip.running = 1;
                detectTrip.tripId = tripId;
                detectTrip.trip_mode = modeOfTransportation;

                appendLog("Trip Detected " + modeOfTransportation);
                AppDatabase.getInstance(getAppContext()).detectTripDao().insert(detectTrip);
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void completeTrip(DetectTrip detectTrip, Context context) {
        try {
            AsyncTask.execute(() -> {
                appendLog("Trip End Detected");

                detectTrip.running = 0;
                AppDatabase.getInstance(getAppContext()).detectTripDao().update(detectTrip);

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
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
