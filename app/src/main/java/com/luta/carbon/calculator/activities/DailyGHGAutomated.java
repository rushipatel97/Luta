package com.luta.carbon.calculator.activities;

import static com.luta.carbon.calculator.utils.Commons.Get7DaysChallenge;
import static com.luta.carbon.calculator.utils.Commons.Get7DaysChallengeTab;
import static com.luta.carbon.calculator.utils.Commons.GetDailyChallenge;
import static com.luta.carbon.calculator.utils.Commons.GetDailyChallengeTab;
import static com.luta.carbon.calculator.utils.Commons.isMyServiceRunning;
import static com.luta.carbon.calculator.utils.Commons.isToday;
import static com.luta.carbon.calculator.utils.Commons.postDailyChallenge;
import static com.luta.carbon.calculator.utils.Commons.showSnackbar;
import static com.luta.carbon.calculator.utils.Commons.updateDailyChallenge;

import android.Manifest;
import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.IBinder;
import android.provider.Settings;
import android.text.Html;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.addisonelliott.segmentedbutton.SegmentedButtonGroup;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.OnChartGestureListener;
import com.google.android.gms.location.ActivityTransition;
import com.google.android.gms.location.DetectedActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.JsonElement;
import com.luta.carbon.calculator.BuildConfig;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.adapters.AdapterDailyGHGChallenge;
import com.luta.carbon.calculator.baseclass.BaseActivity;
import com.luta.carbon.calculator.baseclass.MyMarkerView;
import com.luta.carbon.calculator.database.AppDatabase;
import com.luta.carbon.calculator.entities.Trip;
import com.luta.carbon.calculator.entities.TripDetails;
import com.luta.carbon.calculator.interfaces.ResponseInterface;
import com.luta.carbon.calculator.models.DailyEngagementModel;
import com.luta.carbon.calculator.models.UserModel;
import com.luta.carbon.calculator.services.LocationService;
import com.luta.carbon.calculator.utils.Commons;
import com.luta.carbon.calculator.utils.LutaPreferences;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DailyGHGAutomated extends BaseActivity implements ServiceConnection, ResponseInterface, OnChartGestureListener,
        AdapterDailyGHGChallenge.DeleteDailyEntry, AdapterDailyGHGChallenge.EditDailyEntry {

    private List<TripDetails> tripDetails = new ArrayList<>();

    private final static String TAG = "MainActivityTransition";
    private final boolean runningQOrLater =
            android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q;

    private boolean activityTrackingEnabled;

    private List<ActivityTransition> activityTransitionList;
    private StringBuilder stringBuilder = new StringBuilder();

    // Action fired when transitions are triggered.
    private final String TRANSITIONS_RECEIVER_ACTION =
            BuildConfig.APPLICATION_ID + "TRANSITIONS_RECEIVER_ACTION";

    //private PendingIntent mActivityTransitionsPendingIntent;
    //private TransitionsReceiver mTransitionsReceiver;

    private BarChart chart;
    private RelativeLayout nodataRelativeLayout;
    private TextView dateText;
    private TextView nodataTextView;
    private RecyclerView recyclerView;
    private TextView totalEmissionsAmount;
    private TextView totalTraveledKms;
    private TextView textView;
    private ArrayList<String> daysList = new ArrayList<>();
    public ArrayList<DailyEngagementModel> dailyEngagementModels = new ArrayList<>();
    public ArrayList<DailyEngagementModel> last7EngagementModels = new ArrayList<>();
    private String entryDate = "";
    private String carType = "";
    private String modeOfTransportation = "";
    private RelativeLayout myCarView, publicTransportView, carPoolView, motorBikeView, bikeView, walkView;
    private TextView myCarText, publicTransportText, carPoolText, motorBikeText, bikeText, walkText;
    private UserModel userModel;
    private DailyEngagementModel dailyEngagementModel;
    private boolean pushNotification;
    //private TextView labelTextView;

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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        pushNotification = getIntent().getBooleanExtra("pushNotification", false);

        /*if (!Commons.checkPermission(this)) {
            //requestPermission();
        } else {
            setTripId();
        }*/

       /* DataSource ESTIMATED_STEP_DELTAS = new DataSource.Builder()
                .setDataType(DataType.TYPE_STEP_COUNT_DELTA)
                .setType(DataSource.TYPE_DERIVED)
                .setStreamName("estimated_steps")
                .setAppPackageName("com.google.android.gms")
                .build();

        DataReadRequest readRequest = new DataReadRequest.Builder()
                .aggregate(ESTIMATED_STEP_DELTAS, DataType.AGGREGATE_STEP_COUNT_DELTA)
                .bucketByActivityType(1, TimeUnit.SECONDS)
                .setTimeRange(Calendar.getInstance().getTimeInMillis() - (24 * 60 * 60 * 1000), Calendar.getInstance().getTimeInMillis(), TimeUnit.MILLISECONDS)
                .build();

        DataReadResult dataReadResult =
                Fitness.HistoryApi.readData(mGoogleApiClient, readRequest).await(1, TimeUnit.MINUTES);

*/

        /*activityTrackingEnabled = false;
        // List of activity transitions to track.
        activityTransitionList = new ArrayList<>();

        ArrayList<Integer> integers = new ArrayList<>();
        integers.add(DetectedActivity.WALKING);
        integers.add(DetectedActivity.STILL);
        integers.add(DetectedActivity.ON_BICYCLE);
        integers.add(DetectedActivity.ON_FOOT);
        integers.add(DetectedActivity.IN_VEHICLE);
        integers.add(DetectedActivity.RUNNING);

        for (int i = 0; i < integers.size(); i++) {
            activityTransitionList.add(new ActivityTransition.Builder().setActivityType(integers.get(i))
                    .setActivityTransition(ActivityTransition.ACTIVITY_TRANSITION_ENTER).build());
            activityTransitionList.add(new ActivityTransition.Builder().setActivityType(integers.get(i))
                    .setActivityTransition(ActivityTransition.ACTIVITY_TRANSITION_EXIT).build());
        }

        Intent intent = new Intent(TRANSITIONS_RECEIVER_ACTION);
        mActivityTransitionsPendingIntent = PendingIntent.getBroadcast(this, 0, intent, 0);
        mTransitionsReceiver = new TransitionsReceiver();

        onClickEnableOrDisableActivityRecognition();*/

        setId();

        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        getUserDetailsById(this, userId, "getProfile");
    }

    private void setId() {
        TextView addDataButton = findViewById(R.id.addDataButton);
        recyclerView = findViewById(R.id.ghgChallengeRecyclerView);
        nodataRelativeLayout = findViewById(R.id.nodataRelativeLayout);
        totalEmissionsAmount = findViewById(R.id.totalEmissionsAmount);
        totalTraveledKms = findViewById(R.id.totalTraveledKms);
        ImageView rightIcon = findViewById(R.id.rightIcon);
        ImageView leftIcon = findViewById(R.id.leftIcon);
        dateText = findViewById(R.id.dateText);
        textView = findViewById(R.id.textView);
        nodataTextView = findViewById(R.id.nodataTextView);
        ImageView addDataIcon = findViewById(R.id.addDataIcon);
        ImageView backIcon = findViewById(R.id.backIcon);

        nodataTextView.setOnClickListener(view -> {
            Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
            Uri uri = Uri.fromParts("package", getPackageName(), null);
            intent.setData(uri);
            startActivityForResult(intent, 121);
        });

        backIcon.setOnClickListener(view -> {
            finish();
        });

        getListFordays();
        dateText.setText(getCurrentDate());
        /* if (pushNotification) {
            dateText.setText(getCurrentPushDate());
        } else {
            dateText.setText(getCurrentDate());
        }*/

        rightIcon.setOnClickListener(view -> {
            setDateForChallege(dateText, true);
        });

        leftIcon.setOnClickListener(view -> {
            setDateForChallege(dateText, false);
        });

        addDataButton.setOnClickListener(view -> {
            showDialog(this, false);
        });

        addDataIcon.setOnClickListener(view -> {
            showDialog(this, false);
        });
    }

    private void setTripId() {
        AsyncTask.execute(() -> {

            Trip trip = new Trip();
            trip.created = Calendar.getInstance().getTimeInMillis();
            AppDatabase.getInstance(this).tripDao().insert(trip);

            Commons.tripId = AppDatabase.getInstance(this).tripDao().getLastId();
            LutaPreferences.getInstance().getEditor().putInt("tripId", Commons.tripId).apply();

            if (!isMyServiceRunning(LocationService.class, this)) {
                Intent serviceIntent = new Intent(this, LocationService.class);
                startService(serviceIntent);
                bindService(serviceIntent, this, Context.BIND_AUTO_CREATE);
            }
        });
    }

    @Override
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {

    }

    @Override
    public void onServiceDisconnected(ComponentName componentName) {

    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(GetDailyChallenge)) {
            dailyEngagementModels = DailyEngagementModel.dailyEngagementModels(jsonElement);
            setView(dailyEngagementModels, last7EngagementModels);
        } else if (apiTag.equalsIgnoreCase(Get7DaysChallenge)) {
            last7EngagementModels = DailyEngagementModel.dailyEngagementModels(jsonElement);
            setView(dailyEngagementModels, last7EngagementModels);
        } else if (apiTag.equalsIgnoreCase(Get7DaysChallengeTab)) {
            last7EngagementModels = DailyEngagementModel.dailyEngagementModels(jsonElement);
            getUserDailyEngagementV2(this, getCurrentDateApi(), GetDailyChallengeTab);
            /*if (pushNotification) {
                pushNotification = false;
                getUserDailyEngagementV2(this, getPushDate(), GetDailyChallengeTab);
            } else {
                getUserDailyEngagementV2(this, getCurrentDateApi(), GetDailyChallengeTab);
            }*/
        } else if (apiTag.equalsIgnoreCase(GetDailyChallengeTab)) {
            dailyEngagementModels = DailyEngagementModel.dailyEngagementModels(jsonElement);
            setView(dailyEngagementModels, last7EngagementModels);
        } else if (apiTag.equalsIgnoreCase(postDailyChallenge)) {
            getUserEngagementOfLastSevenDays(this, Get7DaysChallengeTab);
        } else if (apiTag.equalsIgnoreCase(updateDailyChallenge)) {
            getUserEngagementOfLastSevenDays(this, Get7DaysChallengeTab);
        } else if (apiTag.equalsIgnoreCase("getProfile")) {
            userModel = UserModel.getUserModel(jsonElement);
            getUserEngagementOfLastSevenDays(this, Get7DaysChallengeTab);
        }
    }

    /*public class TransitionsReceiver extends BroadcastReceiver {

        @Override
        public void onReceive(Context context, Intent intent) {

            if (!TextUtils.equals(TRANSITIONS_RECEIVER_ACTION, intent.getAction())) {
                printToScreen("Received an unsupported action in TransitionsReceiver: action = " +
                        intent.getAction());
                return;
            }

            if (ActivityTransitionResult.hasResult(intent)) {
                ActivityTransitionResult result = ActivityTransitionResult.extractResult(intent);
                for (ActivityTransitionEvent event : result.getTransitionEvents()) {

                    String info = "Transition: " + toActivityString(event.getActivityType()) +
                            " (" + toTransitionType(event.getTransitionType()) + ")" + "   " +
                            new SimpleDateFormat("HH:mm:ss", Locale.US).format(new Date());

                    stringBuilder.append(info).append("\n");

                    //labelTextView.setText(stringBuilder.toString());
                    printToScreen(info);

                    if (toTransitionType(event.getTransitionType()).equalsIgnoreCase("ENTER")) {
                        setTripId();
                    } else if (toTransitionType(event.getTransitionType()).equalsIgnoreCase("EXIT")) {

                        modeOfTransportation = "";
                        if (event.getActivityType() == DetectedActivity.WALKING) {
                            modeOfTransportation = "5";
                        } else if (event.getActivityType() == DetectedActivity.IN_VEHICLE) {
                            modeOfTransportation = "0";
                        } else if (event.getActivityType() == DetectedActivity.ON_BICYCLE) {
                            modeOfTransportation = "4";
                        }

                        if (!modeOfTransportation.equalsIgnoreCase("")) {
                            int tripId = Commons.tripId = LutaPreferences.getInstance().getPref().getInt("tripId", 0);
                            AsyncTask.execute(() -> tripDetails = AppDatabase.getInstance(DailyGHGAutomated.this).tripDetailsDao().getAll(tripId));

                            if (tripDetails.size() > 0) {
                                double lat1 = tripDetails.get(0).latitude;
                                double long1 = tripDetails.get(0).longitude;

                                double lat2 = tripDetails.get(tripDetails.size() - 1).latitude;
                                double long2 = tripDetails.get(tripDetails.size() - 1).longitude;

                                double d = distance(lat1, long1, lat2, long2);

                                carType = "0";
                                DailyEngagementModel dailyEngagementModel = new DailyEngagementModel(0,
                                        userModel.id, entryDate, String.valueOf(d), modeOfTransportation, "",
                                        carType, 1, System.currentTimeMillis());
                                addUserDailyEngagement(DailyGHGAutomated.this, dailyEngagementModel, postDailyChallenge);
                            }
                        }
                    }
                }
            }
        }
    }*/

    private void printToScreen(@NonNull String message) {
        Log.d(TAG, message);
        //   Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    /*private void disableActivityTransitions() {

        Log.d(TAG, "disableActivityTransitions()");

        ActivityRecognition.getClient(this).removeActivityTransitionUpdates(mActivityTransitionsPendingIntent)
                .addOnSuccessListener(aVoid -> {
                    activityTrackingEnabled = false;
                    printToScreen("Transitions successfully unregistered.");
                })
                .addOnFailureListener(e -> {
                    printToScreen("Transitions could not be unregistered: " + e);
                    Log.e(TAG, "Transitions could not be unregistered: " + e);
                });
    }*/

    private boolean activityRecognitionPermissionApproved() {
        if (runningQOrLater) {
            return PackageManager.PERMISSION_GRANTED == ActivityCompat.checkSelfPermission(this, Manifest.permission.ACTIVITY_RECOGNITION);
        } else {
            return true;
        }
    }

    /*public void onClickEnableOrDisableActivityRecognition() {
        if (activityRecognitionPermissionApproved()) {
            if (activityTrackingEnabled) {
                disableActivityTransitions();
            } else {
                enableActivityTransitions();
            }
        } else {
            Intent startIntent = new Intent(this, PermissionRationalActivity.class);
            startActivityForResult(startIntent, 0);
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        registerReceiver(mTransitionsReceiver, new IntentFilter(TRANSITIONS_RECEIVER_ACTION));
    }*/

    /*@Override
    protected void onPause() {
        if (activityTrackingEnabled) {
            disableActivityTransitions();
        }
        super.onPause();
    }*/


    @Override
    protected void onStop() {
        //unregisterReceiver(mTransitionsReceiver);

        super.onStop();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {

        if (requestCode == 111 && resultCode == RESULT_OK) {
            if (data != null) {
                if (this.userModel != null) {
                    this.userModel.carModel = data.getParcelableExtra("carInfo");

                }
            }
        } else if (activityRecognitionPermissionApproved() && !activityTrackingEnabled) {
            // enableActivityTransitions();
        }

        super.onActivityResult(requestCode, resultCode, data);
    }

    /*private void enableActivityTransitions() {
        Log.d(TAG, "enableActivityTransitions()");
        ActivityTransitionRequest request = new ActivityTransitionRequest(activityTransitionList);

        Task<Void> task = ActivityRecognition.getClient(this).requestActivityTransitionUpdates(request, mActivityTransitionsPendingIntent);
        task.addOnSuccessListener(result -> {
            activityTrackingEnabled = true;
            printToScreen("Transitions was successfully registered.");
        });

        task.addOnFailureListener(e -> {
            printToScreen("Transitions Api could NOT be registered: " + e);
            Log.e(TAG, "Transitions Api could NOT be registered: " + e);
        });
    }*/

    private void getListFordays() {
        Date date = new Date();
        date.setTime(Calendar.getInstance().getTimeInMillis());
        String dayOfTheWeek = (String) DateFormat.format("EEE", date);

        String two = (String) DateFormat.format("EEE", decrementDateByOne(date, -1));
        String three = (String) DateFormat.format("EEE", decrementDateByOne(date, -2));
        String four = (String) DateFormat.format("EEE", decrementDateByOne(date, -3));
        String five = (String) DateFormat.format("EEE", decrementDateByOne(date, -4));
        String six = (String) DateFormat.format("EEE", decrementDateByOne(date, -5));
        String seven = (String) DateFormat.format("EEE", decrementDateByOne(date, -6));

        daysList = new ArrayList<>();

        daysList.add("Today");
        daysList.add(two);
        daysList.add(three);
        daysList.add(four);
        daysList.add(five);
        daysList.add(six);
        daysList.add(seven);
    }

    public String getCurrentDateApi(int i) {
        i = -i;
        Date c = Calendar.getInstance().getTime();
        c = decrementDateByOne(c, i);
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        return df.format(c);
    }

    public Date decrementDateByOne(Date date, int i) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.add(Calendar.DAY_OF_YEAR, i);
        return c.getTime();
    }

    public static final int[] COLORFUL_COLORS = {
            Color.rgb(84, 209, 141),
            Color.rgb(84, 209, 141),
            Color.rgb(84, 209, 141),
            Color.rgb(84, 209, 141),
            Color.rgb(84, 209, 141),
            Color.rgb(84, 209, 141),
            Color.rgb(84, 209, 141)
    };

    public void setDateForChallege(TextView textView, boolean isAdd) {
        java.text.DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        java.text.DateFormat dateFormatApi = new SimpleDateFormat("yyyy-MM-dd");

        try {
            Date date = dateFormat.parse(textView.getText().toString());
            if (isAdd) {
                date = incrementDateByOne(date);
                if (date == null) {
                    showSnackbar(this, "You can not see the future date", false);
                    return;
                }
            } else {
                date = decrementDateByOne(date);
            }

            String dateString = dateFormat.format(date);
            String dateStringApi = dateFormatApi.format(date);

            textView.setText(dateString);
            entryDate = dateStringApi;
            getUserDailyEngagementV2(this, dateStringApi, GetDailyChallengeTab);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Date incrementDateByOne(Date date) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        if (c.getTimeInMillis() > (System.currentTimeMillis() - 24 * 60 * 60 * 1000)) {
            return null;
        }
        c.add(Calendar.DAY_OF_YEAR, 1);
        return c.getTime();
    }

    public Date decrementDateByOne(Date date) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.add(Calendar.DAY_OF_YEAR, -1);
        return c.getTime();
    }

    public static String getCurrentDate() {
        Date c = Calendar.getInstance().getTime();
        SimpleDateFormat df = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
        return df.format(c);
    }

    public static String getCurrentPushDate() {
        Calendar c = Calendar.getInstance();
        c.add(Calendar.DAY_OF_YEAR, -1);
        Date d = c.getTime();
        SimpleDateFormat df = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
        return df.format(d);
    }

    public String getCurrentDateApi() {
        Date c = Calendar.getInstance().getTime();
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        entryDate = df.format(c);
        return df.format(c);
    }

    public String getPushDate() {
        Calendar c = Calendar.getInstance();
        c.add(Calendar.DAY_OF_YEAR, -1);

        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        entryDate = df.format(c.getTime());
        return df.format(c.getTime());
    }

    public void setView(ArrayList<DailyEngagementModel> dailyEngagementModels,
                        ArrayList<DailyEngagementModel> last7EngagementModels) {

        if (userModel != null && userModel.location_permission_give.equalsIgnoreCase("1")) {
            nodataTextView.setVisibility(View.VISIBLE);
            nodataTextView.setText("You will receive notification every following day in the morning at 10am to confirm your carbon impact. You can edit the data by 2 p.m.");
        } else {
            nodataTextView.setVisibility(View.VISIBLE);
            nodataTextView.setText("You will receive a notification every following day at 10 a.m. ET to confirm your carbon impact. You can edit the data until 2 p.m ET. To start automated impact calculation, please provide the App with the permission “Always On” in your phone’s Location settings.");
        }

        if (dailyEngagementModels.size() == 0) {

            recyclerView.setVisibility(View.INVISIBLE);
            totalTraveledKms.setText("0km");
            totalEmissionsAmount.setText("0gm");
        } else {

            recyclerView.setVisibility(View.VISIBLE);

            AdapterDailyGHGChallenge adapterDailyGHGChallenge = new AdapterDailyGHGChallenge(this, dailyEngagementModels, isToday(dateText.getText().toString()));
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapterDailyGHGChallenge);

            int gm = 0;
            int km = 0;

            for (int i = 0; i < dailyEngagementModels.size(); i++) {
                km = (int) (km + Double.parseDouble(dailyEngagementModels.get(i).travel_kilometers));
                gm = gm + Math.round(Float.parseFloat(dailyEngagementModels.get(i).ghg_emission));
            }

            totalTraveledKms.setText(km + "km");
            totalEmissionsAmount.setText(gm + "gm");
        }

        if (last7EngagementModels != null) {
            setChart(last7EngagementModels);
        }
    }

    private void setChart(ArrayList<DailyEngagementModel> last7EngagementModels) {
        // create a new chart object

        if (chart != null) {
            chart.fitScreen();
            chart.getBarData().clearValues();
            chart.getXAxis().setValueFormatter(null);
            chart.getAxisLeft().setValueFormatter(null);
            chart.notifyDataSetChanged();
            chart.invalidate();
        }

        chart = new BarChart(this);
        chart.getDescription().setEnabled(false);
        chart.setOnChartGestureListener(this);

        MyMarkerView mv = new MyMarkerView(this, R.layout.custom_marker_view);
        mv.setChartView(chart); // For bounds control
        chart.setMarker(mv);

        chart.setDrawGridBackground(false);
        chart.setDrawBarShadow(false);

        ArrayList<String> doubles = new ArrayList<>();

        Collections.reverse(last7EngagementModels);

        ArrayList<String> dates = new ArrayList<>();
        for (int i = 0; i < 7; i++) {
            dates.add(getCurrentDateApi(i));
        }

        double totaGhg = 0;
        double totalKm = 0;
        for (int j = 0; j < dates.size(); j++) {
            double ghg = 0;
            double kms = 0;
            for (int i = 0; i < last7EngagementModels.size(); i++) {
                if (last7EngagementModels.get(i).entry_date.equalsIgnoreCase(dates.get(j))) {
                    ghg = ghg + Double.parseDouble(last7EngagementModels.get(i).ghg_emission);
                    kms = kms + Double.parseDouble(last7EngagementModels.get(i).travel_kilometers);
                }
            }
            totaGhg = totaGhg + ghg;
            totalKm = totalKm + kms;
            doubles.add(String.valueOf(ghg / kms));
        }

        String s = getString(R.string.your_average) + "<b>" + Math.round(totaGhg / totalKm) + " " + getString(R.string.gm_km) + "</b>";
        textView.setText(Html.fromHtml(s));

        for (int i = 0; i < doubles.size(); i++) {
            if (doubles.get(i) != null && doubles.get(i).equalsIgnoreCase("NaN")) {
                doubles.set(i, "0");
            }
        }

        XAxis xAxis = chart.getXAxis();
        BarDataSet barDataSet = new BarDataSet(getData(doubles), "");
        barDataSet.setColors(COLORFUL_COLORS);
        BarData barData = new BarData(barDataSet);
        barData.setBarWidth(0.2f);
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        String[] months = new String[7];
        for (int i = 0; i < daysList.size(); i++) {
            months[i] = daysList.get(i);
        }
        chart.getAxisRight().setEnabled(false);
        IndexAxisValueFormatter formatter1 = new IndexAxisValueFormatter(months);
        xAxis.setGranularity(1f);
        xAxis.setValueFormatter(formatter1);
        xAxis.setDrawGridLines(false);
        chart.getAxisLeft().setAxisMinimum(0f);
        chart.setData(barData);
        chart.setFitBars(true);
        chart.getLegend().setEnabled(false);
        chart.invalidate();

        // programmatically add the chart
        FrameLayout parent = findViewById(R.id.parentLayout);
        parent.removeAllViews();
        parent.addView(chart);
    }

    private ArrayList<BarEntry> getData(ArrayList<String> strings) {
        ArrayList<BarEntry> entries = new ArrayList<>();
        entries.add(new BarEntry(0f, Float.parseFloat(strings.get(0))));
        entries.add(new BarEntry(1f, Float.parseFloat(strings.get(1))));
        entries.add(new BarEntry(2f, Float.parseFloat(strings.get(2))));
        entries.add(new BarEntry(3f, Float.parseFloat(strings.get(3))));
        entries.add(new BarEntry(4f, Float.parseFloat(strings.get(4))));
        entries.add(new BarEntry(5f, Float.parseFloat(strings.get(5))));
        entries.add(new BarEntry(6f, Float.parseFloat(strings.get(6))));
        return entries;
    }

    @Override
    public void onChartGestureStart(MotionEvent me, ChartTouchListener.ChartGesture lastPerformedGesture) {
        Log.i("Gesture", "START");
    }

    @Override
    public void onChartGestureEnd(MotionEvent me, ChartTouchListener.ChartGesture lastPerformedGesture) {
        Log.i("Gesture", "END");
        chart.highlightValues(null);
    }

    @Override
    public void onChartLongPressed(MotionEvent me) {
        Log.i("LongPress", "Chart long pressed.");
    }

    @Override
    public void onChartDoubleTapped(MotionEvent me) {
        Log.i("DoubleTap", "Chart double-tapped.");
    }

    @Override
    public void onChartSingleTapped(MotionEvent me) {
        Log.i("SingleTap", "Chart single-tapped.");
    }

    @Override
    public void onChartFling(MotionEvent me1, MotionEvent me2, float velocityX, float velocityY) {
        Log.i("Fling", "Chart fling. VelocityX: " + velocityX + ", VelocityY: " + velocityY);
    }

    @Override
    public void onChartScale(MotionEvent me, float scaleX, float scaleY) {
        Log.i("Scale / Zoom", "ScaleX: " + scaleX + ", ScaleY: " + scaleY);
    }

    @Override
    public void onChartTranslate(MotionEvent me, float dX, float dY) {
        Log.i("Translate / Move", "dX: " + dX + ", dY: " + dY);
    }

    public void showDialog(Context context, boolean isEdit) {
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        if (userId == 0) {
            showSnackbar(this, "Please login first", false);
            return;
        }
        final Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.popup_add_data);

        EditText kmsEditText = dialog.findViewById(R.id.kmsEditText);
        TextView addButton = dialog.findViewById(R.id.addButton);
        ImageView cancelIcon = dialog.findViewById(R.id.cancelIcon);
        ImageView infoImageView = dialog.findViewById(R.id.infoImageView);

        myCarView = dialog.findViewById(R.id.myCarView);
        publicTransportView = dialog.findViewById(R.id.publicTransportView);
        carPoolView = dialog.findViewById(R.id.carPoolView);
        motorBikeView = dialog.findViewById(R.id.motorBikeView);
        bikeView = dialog.findViewById(R.id.bikeView);
        walkView = dialog.findViewById(R.id.walkView);

        myCarText = dialog.findViewById(R.id.myCarText);
        publicTransportText = dialog.findViewById(R.id.publicTransportText);
        carPoolText = dialog.findViewById(R.id.carPoolText);
        motorBikeText = dialog.findViewById(R.id.motorBikeText);
        bikeText = dialog.findViewById(R.id.bikeText);
        walkText = dialog.findViewById(R.id.walkText);

        RelativeLayout carPoolExtraLayout = dialog.findViewById(R.id.carPoolExtraLayout);
        SegmentedButtonGroup tabsView1 = dialog.findViewById(R.id.tabsView1);
        SegmentedButtonGroup tabsView = dialog.findViewById(R.id.tabsView);

        infoImageView.setOnClickListener(view -> {
            showInfo();
        });

        cancelIcon.setOnClickListener(view -> dialog.cancel());

        myCarView.setOnClickListener(view -> {
            setPopupBoxBackground(1);
            if (carPoolExtraLayout.getVisibility() != View.GONE) {
                carPoolExtraLayout.setVisibility(View.GONE);
            }
            if (userModel == null || userModel.carModel == null) {
                Intent intent = new Intent(this, AddCar.class);
                startActivityForResult(intent, 111);
                return;
            }

            carType = userModel.carModel.car_type;
            modeOfTransportation = "0";
        });

        publicTransportView.setOnClickListener(view -> {
            setPopupBoxBackground(2);
            if (carPoolExtraLayout.getVisibility() != View.GONE) {
                carPoolExtraLayout.setVisibility(View.GONE);
            }
            modeOfTransportation = "1";
            carType = "";
        });

        motorBikeView.setOnClickListener(view -> {
            setPopupBoxBackground(4);
            if (carPoolExtraLayout.getVisibility() != View.GONE) {
                carPoolExtraLayout.setVisibility(View.GONE);
            }

            modeOfTransportation = "3";
            carType = "";
        });

        bikeView.setOnClickListener(view -> {
            setPopupBoxBackground(5);
            if (carPoolExtraLayout.getVisibility() != View.GONE) {
                carPoolExtraLayout.setVisibility(View.GONE);
            }
            modeOfTransportation = "4";
            carType = "";
        });

        walkView.setOnClickListener(view -> {
            setPopupBoxBackground(6);
            if (carPoolExtraLayout.getVisibility() != View.GONE) {
                carPoolExtraLayout.setVisibility(View.GONE);
            }
            modeOfTransportation = "5";
            carType = "";
        });

        carPoolView.setOnClickListener(view -> {
            setPopupBoxBackground(3);
            if (carPoolExtraLayout.getVisibility() != View.VISIBLE) {
                carPoolExtraLayout.setVisibility(View.VISIBLE);
            }
            modeOfTransportation = "2";
        });

        if (isEdit) {
            modeOfTransportation = dailyEngagementModel.mode_of_transportation;
            addButton.setText(getResources().getString(R.string.update));
            kmsEditText.setText(dailyEngagementModel.travel_kilometers);
            setPopupBoxBackground(Integer.parseInt(dailyEngagementModel.mode_of_transportation) + 1);
        }

        addButton.setOnClickListener(view -> {
            String kms = kmsEditText.getText().toString().trim();
            if (kms.equalsIgnoreCase("")) {
                showSnackbar(this, getString(R.string.select_how_km), false);
                return;
            }

            int number = 0;
            if (modeOfTransportation.equalsIgnoreCase("2")) {
                if (tabsView.getPosition() == 2) {
                    carType = "0";
                } else if (tabsView.getPosition() == 1) {
                    carType = "1";
                } else {
                    carType = "2";
                }
                number = tabsView1.getPosition() + 2;
            }

            DailyEngagementModel dailyEngagementModel = new DailyEngagementModel(0,
                    userId, entryDate, kms, modeOfTransportation, "",
                    carType, number, System.currentTimeMillis());
            if (isEdit) {
                dailyEngagementModel.id = this.dailyEngagementModel.id;
                updateUserDailyEngagement(this, dailyEngagementModel, this.dailyEngagementModel.id, updateDailyChallenge);
            } else {
                addUserDailyEngagement(this, dailyEngagementModel, postDailyChallenge);
            }

            dialog.dismiss();
        });

        dialog.getWindow().setLayout(RelativeLayout.LayoutParams.MATCH_PARENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT);
        dialog.show();
    }

    private void setPopupBoxBackground(int i) {
        myCarView.setBackgroundResource(R.drawable.grey_box);
        publicTransportView.setBackgroundResource(R.drawable.grey_box);
        carPoolView.setBackgroundResource(R.drawable.grey_box);
        motorBikeView.setBackgroundResource(R.drawable.grey_box);
        bikeView.setBackgroundResource(R.drawable.grey_box);
        walkView.setBackgroundResource(R.drawable.grey_box);

        myCarText.setTextColor(getResources().getColor(R.color.black));
        publicTransportText.setTextColor(getResources().getColor(R.color.black));
        carPoolText.setTextColor(getResources().getColor(R.color.black));
        motorBikeText.setTextColor(getResources().getColor(R.color.black));
        bikeText.setTextColor(getResources().getColor(R.color.black));
        walkText.setTextColor(getResources().getColor(R.color.black));

        if (i == 1) {
            myCarView.setBackgroundResource(R.drawable.unselected_button);
            myCarText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (i == 2) {
            publicTransportView.setBackgroundResource(R.drawable.unselected_button);
            publicTransportText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (i == 3) {
            carPoolView.setBackgroundResource(R.drawable.unselected_button);
            carPoolText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (i == 4) {
            motorBikeView.setBackgroundResource(R.drawable.unselected_button);
            motorBikeText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (i == 5) {
            bikeView.setBackgroundResource(R.drawable.unselected_button);
            bikeText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (i == 6) {
            walkView.setBackgroundResource(R.drawable.unselected_button);
            walkText.setTextColor(getResources().getColor(R.color.appGreen));
        }
    }

    @Override
    public void delete(DailyEngagementModel dailyEngagementModel) {
        deleteDailyEngagement(this, dailyEngagementModel.id, Commons.deleteDailyChallenge);

        for (int i = 0; i < dailyEngagementModels.size(); i++) {
            if (dailyEngagementModel.id == dailyEngagementModels.get(i).id) {
                dailyEngagementModels.remove(i);
                break;
            }
        }

        setView(dailyEngagementModels, last7EngagementModels);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        //setTripId();
    }

    @Override
    public void editDaily(DailyEngagementModel dailyEngagementModel) {
        this.dailyEngagementModel = dailyEngagementModel;
        showDialog(this, true);
    }

    public void showInfo() {
        BottomSheetDialog changePwBottomSheet = new BottomSheetDialog(this, R.style.DialogStyle);
        changePwBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);

        View bottomSheetView = getLayoutInflater().inflate(R.layout.dialog_info_add, null);
        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        closeImageView.setOnClickListener(view -> {
            changePwBottomSheet.dismiss();
        });

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }
}