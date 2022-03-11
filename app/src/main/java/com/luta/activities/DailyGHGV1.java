package com.luta.activities;

import static com.luta.activities.BottomNavigation.getCurrentDate;
import static com.luta.utils.Commons.GetDailyChallenge;
import static com.luta.utils.Commons.GetDailyChallengeTab;
import static com.luta.utils.Commons.postDailyChallenge;
import static com.luta.utils.Commons.showSnackbar;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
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

import androidx.annotation.Nullable;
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
import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.adapters.AdapterDailyGHGChallenge;
import com.luta.baseclass.BaseActivity;
import com.luta.baseclass.MyMarkerView;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.DailyEngagementModel;
import com.luta.models.UserModel;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;

public class DailyGHGV1 extends BaseActivity implements OnChartGestureListener, ResponseInterface {

    private String entryDate = "";
    private BarChart chart;
    private RelativeLayout nodataRelativeLayout;
    private RecyclerView recyclerView;
    private TextView totalEmissionsAmount;
    private TextView totalTraveledKms;
    private TextView textView;
    private ArrayList<String> daysList = new ArrayList<>();
    public ArrayList<DailyEngagementModel> dailyEngagementModels = new ArrayList<>();
    public ArrayList<DailyEngagementModel> last7EngagementModels = new ArrayList<>();

    private RelativeLayout myCarView, publicTransportView, carPoolView, motorBikeView, bikeView, walkView;
    private TextView myCarText, publicTransportText, carPoolText, motorBikeText, bikeText, walkText;
    private String carType = "";
    private String modeOfTransportation = "";
    private UserModel userModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.daily_ghg_v1);

        setId();

        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        getUserDetailsById(this, userId, "getProfile");
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getProfile")) {

            userModel = UserModel.getUserModel(jsonElement);

            getUserDailyEngagement(this, getCurrentDateApi(), GetDailyChallenge);
        } else if (apiTag.equalsIgnoreCase(GetDailyChallengeTab)) {
            dailyEngagementModels = DailyEngagementModel.dailyEngagementModels(jsonElement);
            setView(dailyEngagementModels, last7EngagementModels);
        } else if (apiTag.equalsIgnoreCase(postDailyChallenge)) {
            LutaPreferences.getInstance().getEditor().putBoolean(Commons.dailyGhgAdded, true).apply();

            Intent intent = new Intent(this, FlightControlV1.class);
            startActivity(intent);
            finish();
        }
    }

    private void setId() {
        TextView addDataButton = findViewById(R.id.addDataButton);
        recyclerView = findViewById(R.id.ghgChallengeRecyclerView);
        nodataRelativeLayout = findViewById(R.id.nodataRelativeLayout);
        totalEmissionsAmount = findViewById(R.id.totalEmissionsAmount);
        totalTraveledKms = findViewById(R.id.totalTraveledKms);
        ImageView rightIcon = findViewById(R.id.rightIcon);
        ImageView leftIcon = findViewById(R.id.leftIcon);
        TextView dateText = findViewById(R.id.dateText);
        textView = findViewById(R.id.textView);

        rightIcon.setVisibility(View.GONE);
        leftIcon.setVisibility(View.GONE);

        getListFordays();

        dateText.setText(getCurrentDate());

        addDataButton.setOnClickListener(view -> {
            showDialog(this);
        });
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
            dates.add(getCurrentDateApi2(i));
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

    public void setView(ArrayList<DailyEngagementModel> dailyEngagementModels,
                        ArrayList<DailyEngagementModel> last7EngagementModels) {
        if (dailyEngagementModels.size() == 0) {
            nodataRelativeLayout.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.INVISIBLE);
            totalTraveledKms.setText("0km");
            totalEmissionsAmount.setText("0gm");
        } else {
            nodataRelativeLayout.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);

            AdapterDailyGHGChallenge adapterDailyGHGChallenge = new AdapterDailyGHGChallenge(this, dailyEngagementModels);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapterDailyGHGChallenge);

            int gm = 0;
            int km = 0;

            for (int i = 0; i < dailyEngagementModels.size(); i++) {
                km = km + Integer.parseInt(dailyEngagementModels.get(i).travel_kilometers);
                gm = gm + Math.round(Float.parseFloat(dailyEngagementModels.get(i).ghg_emission));
            }

            totalTraveledKms.setText(km + "km");
            totalEmissionsAmount.setText(gm + "gm");
        }

        if (last7EngagementModels != null) {
            setChart(last7EngagementModels);
        }
    }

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

        daysList.add("T'Day");
        daysList.add("Y'Day");
        daysList.add(three);
        daysList.add(four);
        daysList.add(five);
        daysList.add(six);
        daysList.add(seven);
    }

    public String getCurrentDateApi2(int i) {
        i = -i;
        Date c = Calendar.getInstance().getTime();
        c = decrementDateByOne(c, i);
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        return df.format(c);
    }

    public String getCurrentDateApi() {
        Date c = Calendar.getInstance().getTime();
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        entryDate = df.format(c);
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


    public void showDialog(Context context) {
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
            addUserDailyEngagement(this, dailyEngagementModel, postDailyChallenge);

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
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 333) {
            listAlert(this, Commons.listAlerts);
        } else if (requestCode == 111 && resultCode == RESULT_OK) {
            if (data != null) {
                if (this.userModel != null) {
                    modeOfTransportation = "0";
                    this.userModel.carModel = data.getParcelableExtra("carInfo");
                }
            }
        }
    }
}