package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.Get7DaysChallenge;
import static com.luta.trees.utils.Commons.Get7DaysChallengeTab;
import static com.luta.trees.utils.Commons.GetDailyChallenge;
import static com.luta.trees.utils.Commons.GetDailyChallengeTab;
import static com.luta.trees.utils.Commons.checkLocationPermission;
import static com.luta.trees.utils.Commons.isRogersEnable;
import static com.luta.trees.utils.Commons.isToday;
import static com.luta.trees.utils.Commons.postDailyChallenge;
import static com.luta.trees.utils.Commons.showSnackbar;
import static com.luta.trees.utils.Commons.updateDailyChallenge;

import android.app.Activity;
import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.provider.Settings;
import android.text.Html;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.addisonelliott.segmentedbutton.SegmentedButton;
import com.addisonelliott.segmentedbutton.SegmentedButtonGroup;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.OnChartGestureListener;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterDailyGHGChallenge;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.baseclass.MyMarkerView;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.DailyEngagementModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;

public class DailyGHGAutomated extends BaseActivity implements ServiceConnection, ResponseInterface, OnChartGestureListener, AdapterDailyGHGChallenge.DeleteDailyEntry, AdapterDailyGHGChallenge.EditDailyEntry {

    private BarChart chart;
    private TextView dateText;
    private TextView nodataTextView;
    private ImageView addDataIcon;
    private ImageView settingsImageView;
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
    int number = 0;
    boolean weekdaysSelected = false;
    private boolean isPersonalRadio = true;
    private boolean isWorkRadio = false;
    private boolean radio1 = false;
    private boolean radio2 = false;
    private boolean radio3 = false;
    private boolean radio4 = false;
    private boolean radio5 = false;
    private boolean radio6 = false;
    private boolean radio7 = false;
    private String kms = "";
    private boolean isLocalUpdate = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        pushNotification = getIntent().getBooleanExtra("pushNotification", false);

        setId();

        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        getUserDetailsById(this, userId, "getProfile");
    }

    private void setId() {
        TextView addDataButton = findViewById(R.id.addDataButton);
        recyclerView = findViewById(R.id.ghgChallengeRecyclerView);
        totalEmissionsAmount = findViewById(R.id.totalEmissionsAmount);
        totalTraveledKms = findViewById(R.id.totalTraveledKms);
        ImageView rightIcon = findViewById(R.id.rightIcon);
        ImageView leftIcon = findViewById(R.id.leftIcon);
        dateText = findViewById(R.id.dateText);
        textView = findViewById(R.id.textView);
        nodataTextView = findViewById(R.id.nodataTextView);
        addDataIcon = findViewById(R.id.addDataIcon);
        settingsImageView = findViewById(R.id.settingsImageView);
        ImageView backIcon = findViewById(R.id.backIcon);
        LinearLayout bottomLayout = findViewById(R.id.bottomLayout);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                bottomLayout.setBackgroundColor(backgroundColor);
            }
        }
        nodataTextView.setOnClickListener(view -> {
            settingsImageView.performClick();
/*            Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
            Uri uri = Uri.fromParts("package", getPackageName(), null);
            intent.setData(uri);
            startActivityForResult(intent, 121);*/
        });

        settingsImageView.setOnClickListener(view -> {

            /*Intent intent = new Intent(this, DailyGHGV1.class);
            intent.putExtra("editResponse", true);
            startActivityForResult(intent, 121);*/

            //showDialogforOptions(this);
            AlertDialog.Builder builder = new AlertDialog.Builder(this);

            String[] titles;
            if (checkLocationPermission(this)) {
                titles = new String[]{getString(R.string.str_initial_interview), getString(R.string.str_disable_location)};
            } else {
                titles = new String[]{getString(R.string.str_initial_interview), getString(R.string.str_enable_location)};
            }

            builder.setItems(titles, (dialog, which) -> {
                Intent intent;
                switch (which) {
                    case 0:
                        intent = new Intent(this, DailyGHGV1.class);
                        intent.putExtra("editResponse", true);
                        startActivityForResult(intent, 121);
                        break;
                    case 1:
                        if (titles[which].equalsIgnoreCase(getString(R.string.str_enable_location))) {
                            showlocation();
                        } else {
                            intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                            Uri uri = Uri.fromParts("package", getPackageName(), null);
                            intent.setData(uri);
                            startActivity(intent);
                        }
                        break;
                }
            });

            AlertDialog dialog = builder.create();
            dialog.show();
        });

        backIcon.setOnClickListener(view -> {
            finish();
        });

        getListFordays();

        if (pushNotification) {
            dateText.setText(getCurrentPushDate());
        } else {
            dateText.setText(getCurrentDate());
        }

        rightIcon.setOnClickListener(view -> setDateForChallege(dateText, true));

        leftIcon.setOnClickListener(view -> setDateForChallege(dateText, false));

        addDataButton.setOnClickListener(view -> showDialog(this, false, ""));

        addDataIcon.setOnClickListener(view -> {
            reset();
            showDialog(this, false, "");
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

            if (!isLocalUpdate) {
                if (pushNotification) {
                    dateText.setText(getCurrentPushDate());
                } else {
                    dateText.setText(getCurrentDate());
                }
            } else {
                isLocalUpdate = false;
            }

            if (pushNotification) {
                pushNotification = false;
                getUserDailyEngagementV2(this, getPushDate(), GetDailyChallengeTab);
            } else {
                String dateStringApi = "";
                Date date = new Date();
                try {
                    java.text.DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
                    java.text.DateFormat dateFormatApi = new SimpleDateFormat("yyyy-MM-dd");

                    date = dateFormat.parse(dateText.getText().toString());
                    if (date != null) {
                        dateStringApi = dateFormatApi.format(date);
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
                getUserDailyEngagementV2(this, dateStringApi, GetDailyChallengeTab);
            }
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

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {

        if (requestCode == 111 && resultCode == RESULT_OK) {
            if (data != null) {
                if (this.userModel != null) {
                    modeOfTransportation = "0";
                    this.userModel.carModel = data.getParcelableExtra("carInfo");
                }
            }
        } else if (requestCode == 121 && resultCode == RESULT_OK) {
            setResult(RESULT_OK);
            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            getUserDetailsById(this, userId, "getProfile");
        }

        super.onActivityResult(requestCode, resultCode, data);
    }

    private void getListFordays() {
        Date date = new Date();
        date.setTime(Calendar.getInstance().getTimeInMillis());
        //String dayOfTheWeek = (String) DateFormat.format("EEE", date);

        String two = (String) DateFormat.format("EEE", decrementDateByOne(date, -1));
        String three = (String) DateFormat.format("EEE", decrementDateByOne(date, -2));
        String four = (String) DateFormat.format("EEE", decrementDateByOne(date, -3));
        String five = (String) DateFormat.format("EEE", decrementDateByOne(date, -4));
        String six = (String) DateFormat.format("EEE", decrementDateByOne(date, -5));
        String seven = (String) DateFormat.format("EEE", decrementDateByOne(date, -6));

        daysList = new ArrayList<>();

        daysList.add(seven);
        daysList.add(six);
        daysList.add(five);
        daysList.add(four);
        daysList.add(three);
        daysList.add(two);
        daysList.add(getString(R.string.str_today));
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
            Color.rgb(95, 171, 103),
            Color.rgb(95, 171, 103),
            Color.rgb(95, 171, 103),
            Color.rgb(95, 171, 103),
            Color.rgb(95, 171, 103),
            Color.rgb(95, 171, 103),
            Color.rgb(95, 171, 103)};

    public void setDateForChallege(TextView textView, boolean isAdd) {
        java.text.DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        java.text.DateFormat dateFormatApi = new SimpleDateFormat("yyyy-MM-dd");

        try {
            Date date = dateFormat.parse(textView.getText().toString());
            if (isAdd) {
                date = incrementDateByOne(date);
                if (date == null) {
                    showSnackbar(this, getString(R.string.str_you_can_not_see_the_future_date), false);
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

    public void setView(ArrayList<DailyEngagementModel> dailyEngagementModels, ArrayList<DailyEngagementModel> last7EngagementModels) {

        if (checkLocationPermission(this)) {
            nodataTextView.setVisibility(View.VISIBLE);
            nodataTextView.setText(getString(R.string.str_you_can_edit_your_daily_commute_impact_anytime_up_to_past_four_weeks));
        } else {
            nodataTextView.setVisibility(View.VISIBLE);
            nodataTextView.setText(getString(R.string.str_please_consider_allowing_location_permission_to_calculate_emissions_automatically_and_accurately_from_your_daily_commute_by_tap_here_you_can_edit_your_daily_commute_impact_anytime_up_to_past_four_weeks));
        }

        boolean isToday = isToday(dateText.getText().toString());

        if (isToday) {
            addDataIcon.setVisibility(View.VISIBLE);
        } else {
            addDataIcon.setVisibility(View.GONE);
        }

        if (dailyEngagementModels.size() == 0) {
            recyclerView.setVisibility(View.INVISIBLE);
            totalTraveledKms.setText("0km");
            totalEmissionsAmount.setText("0" + getResources().getString(R.string.gm));
        } else {

            recyclerView.setVisibility(View.VISIBLE);

            AdapterDailyGHGChallenge adapterDailyGHGChallenge = new AdapterDailyGHGChallenge(this, dailyEngagementModels, isToday);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapterDailyGHGChallenge);

            int gm = 0;
            int km = 0;

            for (int i = 0; i < dailyEngagementModels.size(); i++) {
                km = (int) (km + Double.parseDouble(dailyEngagementModels.get(i).travel_kilometers));
                gm = gm + Math.round(Float.parseFloat(dailyEngagementModels.get(i).ghg_emission));
            }

            totalTraveledKms.setText(km + "km");
            totalEmissionsAmount.setText(gm + getResources().getString(R.string.gm));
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

        Collections.reverse(doubles);

        XAxis xAxis = chart.getXAxis();
        BarDataSet barDataSet = new BarDataSet(getData(doubles), "");
      //  barDataSet.setColors(COLORFUL_COLORS);
        barDataSet.setColors(getResources().getColor(R.color.appColor));
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                barDataSet.setColors(backgroundColor);
            }
        }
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
        Log.i("LongPress", getString(R.string.str_chart_long_pressed));
    }

    @Override
    public void onChartDoubleTapped(MotionEvent me) {
        Log.i("DoubleTap", getString(R.string.str_chart_double_tapped));
    }

    @Override
    public void onChartSingleTapped(MotionEvent me) {
        Log.i("SingleTap", getString(R.string.str_chart_single_tapped));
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

    public void showDialog(Context context, boolean isEdit, String transport) {
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        if (userId == 0) {
            showSnackbar(this, getString(R.string.str_please_login_first), false);
            return;
        }
        final Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.popup_add_data);

        RadioButton personalRadio = dialog.findViewById(R.id.personalRadio);
        RadioButton workRadio = dialog.findViewById(R.id.workRadio);

        TextView addDataText = dialog.findViewById(R.id.addDataText);
        addDataText.setText(getString(R.string.str_please_add_today_s_commute));

        EditText kmsEditText = dialog.findViewById(R.id.kmsEditText);
        TextView titleText = dialog.findViewById(R.id.titleText);
        TextView addButton = dialog.findViewById(R.id.addButton);
        TextView titleText3 = dialog.findViewById(R.id.titleText3);
        RelativeLayout daysRelativeLayout = dialog.findViewById(R.id.daysRelativeLayout);
        ImageView cancelIcon = dialog.findViewById(R.id.cancelIcon);
        ImageView infoImageView = dialog.findViewById(R.id.infoImageView);

        CheckBox checkBox1 = dialog.findViewById(R.id.checkbox1);
        CheckBox checkBox2 = dialog.findViewById(R.id.checkbox2);
        CheckBox checkBox3 = dialog.findViewById(R.id.checkbox3);
        CheckBox checkBox4 = dialog.findViewById(R.id.checkbox4);
        CheckBox checkBox5 = dialog.findViewById(R.id.checkbox5);
        CheckBox checkBox6 = dialog.findViewById(R.id.checkbox6);
        CheckBox checkBox7 = dialog.findViewById(R.id.checkbox7);
        AppCompatButton weekdaysSelect = dialog.findViewById(R.id.weekdaysSelect);

        titleText3.setVisibility(View.GONE);
        daysRelativeLayout.setVisibility(View.GONE);

        weekdaysSelect.setOnClickListener(v -> {
            weekdaysSelected = !weekdaysSelected;

            if (weekdaysSelected) {
                weekdaysSelect.setTextColor(context.getResources().getColor(R.color.white));
                weekdaysSelect.setBackgroundTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.appColor)));
                if (Commons.isLutaDemoEnable()) {
                    if (LutaPreferences.getInstance().hasCustomAppColor()) {
                        int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                        weekdaysSelect.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
                    }
                }
            } else {
                weekdaysSelect.setTextColor(context.getResources().getColor(R.color.black));
                weekdaysSelect.setBackgroundTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.grey3)));
            }

            checkBox1.setChecked(weekdaysSelected);
            checkBox2.setChecked(weekdaysSelected);
            checkBox3.setChecked(weekdaysSelected);
            checkBox4.setChecked(weekdaysSelected);
            checkBox5.setChecked(weekdaysSelected);
        });

        personalRadio.setOnCheckedChangeListener((buttonView, isChecked) -> {
            workRadio.setChecked(!isChecked);
        });

        workRadio.setOnCheckedChangeListener((buttonView, isChecked) -> {
            personalRadio.setChecked(!isChecked);
        });

        infoImageView.setOnClickListener(view -> showInfo());

        titleText.setOnClickListener(view -> {
            dialog.dismiss();
            kms = kmsEditText.getText().toString().trim();
            isPersonalRadio = personalRadio.isChecked();
            isWorkRadio = workRadio.isChecked();
            radio1 = checkBox1.isChecked();
            radio2 = checkBox2.isChecked();
            radio3 = checkBox3.isChecked();
            radio4 = checkBox4.isChecked();
            radio5 = checkBox5.isChecked();
            radio6 = checkBox6.isChecked();
            radio7 = checkBox7.isChecked();
            showDialogForModeSelect(context, isEdit);
        });

        cancelIcon.setOnClickListener(view -> dialog.cancel());

        if (isEdit) {
            modeOfTransportation = dailyEngagementModel.mode_of_transportation;
            if (transport.equalsIgnoreCase("")) {
                transport = modeOfTransportation;
            }
            addButton.setText(getResources().getString(R.string.update));
            kmsEditText.setText(dailyEngagementModel.travel_kilometers);

            checkBox1.setChecked(dailyEngagementModel.is_travelling_monday.equalsIgnoreCase("1"));
            checkBox2.setChecked(dailyEngagementModel.is_travelling_tuesday.equalsIgnoreCase("1"));
            checkBox3.setChecked(dailyEngagementModel.is_travelling_wednesday.equalsIgnoreCase("1"));
            checkBox4.setChecked(dailyEngagementModel.is_travelling_thursday.equalsIgnoreCase("1"));
            checkBox5.setChecked(dailyEngagementModel.is_travelling_friday.equalsIgnoreCase("1"));
            checkBox6.setChecked(dailyEngagementModel.is_travelling_saturday.equalsIgnoreCase("1"));
            checkBox7.setChecked(dailyEngagementModel.is_travelling_sunday.equalsIgnoreCase("1"));

            kms = kmsEditText.getText().toString().trim();
            isPersonalRadio = personalRadio.isChecked();
            isWorkRadio = workRadio.isChecked();
            radio1 = checkBox1.isChecked();
            radio2 = checkBox2.isChecked();
            radio3 = checkBox3.isChecked();
            radio4 = checkBox4.isChecked();
            radio5 = checkBox5.isChecked();
            radio6 = checkBox6.isChecked();
            radio7 = checkBox7.isChecked();
        }

        if (transport.equalsIgnoreCase("0")) {
            titleText.setText(context.getString(R.string.my_car_text));
        } else if (transport.equalsIgnoreCase("1")) {
            titleText.setText(context.getString(R.string.public_tran_text));
        } else if (transport.equalsIgnoreCase("2")) {
            titleText.setText(context.getString(R.string.car_pool_t));
        } else if (transport.equalsIgnoreCase("3")) {
            titleText.setText(context.getString(R.string.motor_bike_t));
        } else if (transport.equalsIgnoreCase("4")) {
            titleText.setText(context.getString(R.string.bike_text));
        } else if (transport.equalsIgnoreCase("5")) {
            titleText.setText(context.getString(R.string.walking_text));
        }

        checkBox1.setChecked(radio1);
        checkBox2.setChecked(radio2);
        checkBox3.setChecked(radio3);
        checkBox4.setChecked(radio4);
        checkBox5.setChecked(radio5);
        checkBox6.setChecked(radio6);
        checkBox7.setChecked(radio7);
        personalRadio.setChecked(isPersonalRadio);
        workRadio.setChecked(isWorkRadio);
        kmsEditText.setText(kms);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                addButton.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
            }
        }
        addButton.setOnClickListener(view -> {
            String kmss = kmsEditText.getText().toString().trim();
            if (kmss.equalsIgnoreCase("")) {
                showSnackbar(this, getString(R.string.select_how_km), false);
                return;
            }

            if (modeOfTransportation.equalsIgnoreCase("")) {
                showSnackbar(this, getString(R.string.str_please_select_mode_of_transport), false);
                return;
            }

            String dateStringApi = "";
            Date date = new Date();
            try {
                java.text.DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
                java.text.DateFormat dateFormatApi = new SimpleDateFormat("yyyy-MM-dd");

                date = dateFormat.parse(dateText.getText().toString());
                if (date != null) {
                    dateStringApi = dateFormatApi.format(date);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }

            if (date == null) {
                date = new Date();
            }

            DailyEngagementModel dailyEngagementModel = new DailyEngagementModel(0, userId, dateStringApi, kmss, modeOfTransportation, "", carType, number, date.getTime() / 1000);
            dailyEngagementModel.is_travelling_monday = checkBox1.isChecked() ? "1" : "0";
            dailyEngagementModel.is_travelling_tuesday = checkBox2.isChecked() ? "1" : "0";
            dailyEngagementModel.is_travelling_wednesday = checkBox3.isChecked() ? "1" : "0";
            dailyEngagementModel.is_travelling_thursday = checkBox4.isChecked() ? "1" : "0";
            dailyEngagementModel.is_travelling_friday = checkBox5.isChecked() ? "1" : "0";
            dailyEngagementModel.is_travelling_saturday = checkBox6.isChecked() ? "1" : "0";
            dailyEngagementModel.is_travelling_sunday = checkBox7.isChecked() ? "1" : "0";

            if (personalRadio.isChecked()) {
                dailyEngagementModel.travel_type = "0";
            } else {
                dailyEngagementModel.travel_type = "1";
            }

            isLocalUpdate = true;
            if (isEdit) {
                dailyEngagementModel.id = this.dailyEngagementModel.id;
                updateUserDailyEngagement(this, dailyEngagementModel, this.dailyEngagementModel.id, updateDailyChallenge);
            } else {
                addUserDailyEngagement(this, dailyEngagementModel, postDailyChallenge);
            }

            reset();

            dialog.dismiss();
        });

        dialog.getWindow().setLayout(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
        dialog.show();
    }

    private void reset() {
        carType = "";
        modeOfTransportation = "";
        number = 0;
        weekdaysSelected = false;
        isPersonalRadio = true;
        isWorkRadio = false;
        radio1 = false;
        radio2 = false;
        radio3 = false;
        radio4 = false;
        radio5 = false;
        radio6 = false;
        radio7 = false;
        kms = "";
    }

    public void showDialogForModeSelect(Context context, boolean isEdit) {
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        if (userId == 0) {
            showSnackbar(this, getString(R.string.str_please_login_first), false);
            return;
        }
        final Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.popup_add_data_mode);

        TextView addButton = dialog.findViewById(R.id.addButton);
        ImageView cancelIcon = dialog.findViewById(R.id.cancelIcon);
        TextView addDataText = dialog.findViewById(R.id.addDataText);
        addDataText.setText(getResources().getString(R.string.str_please_add_today_s_commute));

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
        SegmentedButton gasolineText = dialog.findViewById(R.id.gasolineText);
        SegmentedButton hybridText = dialog.findViewById(R.id.hybridText);
        SegmentedButton electricText = dialog.findViewById(R.id.electricText);
        SegmentedButton text2 = dialog.findViewById(R.id.text2);
        SegmentedButton text3 = dialog.findViewById(R.id.text3);
        SegmentedButton text4Plus = dialog.findViewById(R.id.text4Plus);

        cancelIcon.setOnClickListener(view -> dialog.cancel());
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                addButton.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
                gasolineText.setSelectedBackground(backgroundColor);
                hybridText.setSelectedBackground(backgroundColor);
                electricText.setSelectedBackground(backgroundColor);
                text2.setSelectedBackground(backgroundColor);
                text3.setSelectedBackground(backgroundColor);
                text4Plus.setSelectedBackground(backgroundColor);

            }
        }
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
            setPopupBoxBackground(Integer.parseInt(dailyEngagementModel.mode_of_transportation) + 1);
        }

        addButton.setOnClickListener(view -> {

            if (modeOfTransportation.equalsIgnoreCase("2")) {
                if (tabsView.getPosition() == 3) {
                    showSnackbar(this, getString(R.string.str_please_select_your_vehicle_type), false);
                    return;
                }

                if (tabsView1.getPosition() == 3) {
                    showSnackbar(this, getString(R.string.str_please_select_number_of_people), false);
                    return;
                }

                if (tabsView.getPosition() == 2) {
                    carType = "0";
                } else if (tabsView.getPosition() == 1) {
                    carType = "1";
                } else {
                    carType = "2";
                }
                number = tabsView1.getPosition() + 2;
            }

            dialog.dismiss();

            showDialog(context, isEdit, modeOfTransportation);
        });

        dialog.getWindow().setLayout(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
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
            myCarText.setTextColor(getResources().getColor(R.color.appColor));
            if (Commons.isLutaDemoEnable()) {
                if (LutaPreferences.getInstance().hasCustomAppColor()) {
                    int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                    GradientDrawable background = (GradientDrawable) myCarView.getBackground();
                    background.setStroke(2, backgroundColor);
                    myCarText.setTextColor(backgroundColor);
                }
            }
        } else if (i == 2) {
            publicTransportView.setBackgroundResource(R.drawable.unselected_button);
            publicTransportText.setTextColor(getResources().getColor(R.color.appColor));
            if (Commons.isLutaDemoEnable()) {
                if (LutaPreferences.getInstance().hasCustomAppColor()) {
                    int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                    GradientDrawable background = (GradientDrawable) publicTransportView.getBackground();
                    background.setStroke(2, backgroundColor);
                    publicTransportText.setTextColor(backgroundColor);
                }
            }
        } else if (i == 3) {
            carPoolView.setBackgroundResource(R.drawable.unselected_button);
            carPoolText.setTextColor(getResources().getColor(R.color.appColor));
            if (Commons.isLutaDemoEnable()) {
                if (LutaPreferences.getInstance().hasCustomAppColor()) {
                    int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                    GradientDrawable background = (GradientDrawable) carPoolView.getBackground();
                    background.setStroke(2, backgroundColor);
                    carPoolText.setTextColor(backgroundColor);
                }
            }
        } else if (i == 4) {
            motorBikeView.setBackgroundResource(R.drawable.unselected_button);
            motorBikeText.setTextColor(getResources().getColor(R.color.appColor));
            if (Commons.isLutaDemoEnable()) {
                if (LutaPreferences.getInstance().hasCustomAppColor()) {
                    int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                    GradientDrawable background = (GradientDrawable) motorBikeView.getBackground();
                    background.setStroke(2, backgroundColor);
                    motorBikeText.setTextColor(backgroundColor);
                }
            }
        } else if (i == 5) {
            bikeView.setBackgroundResource(R.drawable.unselected_button);
            bikeText.setTextColor(getResources().getColor(R.color.appColor));
            if (Commons.isLutaDemoEnable()) {
                if (LutaPreferences.getInstance().hasCustomAppColor()) {
                    int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                    GradientDrawable background = (GradientDrawable) bikeView.getBackground();
                    background.setStroke(2, backgroundColor);
                    bikeText.setTextColor(backgroundColor);
                }
            }
        } else if (i == 6) {
            walkView.setBackgroundResource(R.drawable.unselected_button);
            walkText.setTextColor(getResources().getColor(R.color.appColor));
            if (Commons.isLutaDemoEnable()) {
                if (LutaPreferences.getInstance().hasCustomAppColor()) {
                    int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                    GradientDrawable background = (GradientDrawable) walkView.getBackground();
                    background.setStroke(2, backgroundColor);
                    walkText.setTextColor(backgroundColor);
                }
            }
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
        reset();
        this.dailyEngagementModel = dailyEngagementModel;
        showDialog(this, true, dailyEngagementModel.mode_of_transportation);
    }

    public void showInfo() {
        BottomSheetDialog changePwBottomSheet = new BottomSheetDialog(this, R.style.DialogStyle);
        changePwBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);

        View bottomSheetView = getLayoutInflater().inflate(R.layout.dialog_info_add, null);
        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        closeImageView.setOnClickListener(view -> changePwBottomSheet.dismiss());

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }

    public void showDialogforOptions(Activity activity) {
        final Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.popup_options_response);

        TextView option1 = dialog.findViewById(R.id.option1);
        TextView option2 = dialog.findViewById(R.id.option2);
        ImageView cancelImageView = dialog.findViewById(R.id.cancelImageView);
        View viewLine = dialog.findViewById(R.id.viewLine);

        if (!checkLocationPermission(this)) {
            option2.setVisibility(View.GONE);
            viewLine.setVisibility(View.GONE);
        }

        cancelImageView.setOnClickListener(view -> {
            dialog.dismiss();
        });

        option1.setOnClickListener(view -> {
            dialog.dismiss();

            Intent intent = new Intent(this, DailyGHGV1.class);
            intent.putExtra("editResponse", true);
            startActivityForResult(intent, 121);
        });

        option2.setOnClickListener(view -> {
            dialog.dismiss();

            Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
            Uri uri = Uri.fromParts("package", getPackageName(), null);
            intent.setData(uri);
            startActivity(intent);
        });

        dialog.getWindow().setLayout(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
        dialog.show();
    }

    private void showlocation() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        String messgae = getString(R.string.confirm_location);
        if (isRogersEnable()) {
            messgae = getString(R.string.confirm_location_rogers);
        }
        builder.setMessage(messgae)
                .setCancelable(false)
                .setPositiveButton(getResources().getString(R.string.str_yes), (dialog, id) -> {
                    dialog.dismiss();

                    Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                    Uri uri = Uri.fromParts("package", getPackageName(), null);
                    intent.setData(uri);
                    startActivity(intent);
                })
                .setNegativeButton(getResources().getString(R.string.str_no), (dialog, id) -> {
                    dialog.dismiss();
                });
        AlertDialog alert = builder.create();
        alert.show();
    }
}