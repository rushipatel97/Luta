/*
package com.luta.carbon.calculator.fragments;

import static com.luta.carbon.calculator.activities.RBCHomeScreen.getCurrentDate;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Html;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.OnChartGestureListener;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.activities.RBCHomeScreen;
import com.luta.carbon.calculator.adapters.AdapterDailyGHGChallenge;
import com.luta.carbon.calculator.baseclass.MyMarkerView;
import com.luta.carbon.calculator.baseclass.SimpleFragment;
import com.luta.carbon.calculator.models.DailyEngagementModel;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;

public class Challenge extends SimpleFragment implements OnChartGestureListener {

    private View view;
    private BarChart chart;
    private RelativeLayout nodataRelativeLayout;
    private RecyclerView recyclerView;
    private TextView totalEmissionsAmount;
    private TextView totalTraveledKms;
    private TextView textView;
    private ArrayList<String> daysList = new ArrayList<>();

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_challenge, container, false);

        setId();

        return view;
    }

    private void setId() {
        TextView addDataButton = view.findViewById(R.id.addDataButton);
        recyclerView = view.findViewById(R.id.ghgChallengeRecyclerView);
        nodataRelativeLayout = view.findViewById(R.id.nodataRelativeLayout);
        totalEmissionsAmount = view.findViewById(R.id.totalEmissionsAmount);
        totalTraveledKms = view.findViewById(R.id.totalTraveledKms);
        ImageView rightIcon = view.findViewById(R.id.rightIcon);
        ImageView leftIcon = view.findViewById(R.id.leftIcon);
        TextView dateText = view.findViewById(R.id.dateText);
        textView = view.findViewById(R.id.textView);

        getListFordays();

        dateText.setText(getCurrentDate());

        rightIcon.setOnClickListener(view -> {
            if (getActivity() instanceof RBCHomeScreen) {
                ((RBCHomeScreen) getActivity()).setDateForChallege(dateText, true);
            }
        });

        leftIcon.setOnClickListener(view -> {
            if (getActivity() instanceof RBCHomeScreen) {
                ((RBCHomeScreen) getActivity()).setDateForChallege(dateText, false);
            }
        });

        addDataButton.setOnClickListener(view -> {
            if (getActivity() instanceof RBCHomeScreen) {
                ((RBCHomeScreen) getActivity()).showDialog(getActivity());
            }
        });
    }

    private void setChart(View v, ArrayList<DailyEngagementModel> last7EngagementModels) {
        // create a new chart object

        if (chart != null) {
            chart.fitScreen();
            chart.getBarData().clearValues();
            chart.getXAxis().setValueFormatter(null);
            chart.getAxisLeft().setValueFormatter(null);
            chart.notifyDataSetChanged();
            chart.invalidate();
        }

        chart = new BarChart(getActivity());
        chart.getDescription().setEnabled(false);
        chart.setOnChartGestureListener(this);

        MyMarkerView mv = new MyMarkerView(getActivity(), R.layout.custom_marker_view);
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
        FrameLayout parent = v.findViewById(R.id.parentLayout);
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

            AdapterDailyGHGChallenge adapterDailyGHGChallenge = new AdapterDailyGHGChallenge(getActivity(), dailyEngagementModels);
            recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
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
            setChart(view, last7EngagementModels);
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
}*/
