package com.luta.fragments;

import android.os.Bundle;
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
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.OnChartGestureListener;
import com.luta.R;
import com.luta.activities.BottomNavigation;
import com.luta.adapters.AdapterDailyGHGChallenge;
import com.luta.baseclass.MyMarkerView;
import com.luta.baseclass.SimpleFragment;
import com.luta.models.DailyEngagementModel;

import java.util.ArrayList;

import static com.luta.activities.BottomNavigation.getCurrentDate;

public class Challenge extends SimpleFragment implements OnChartGestureListener {

    private View view;
    private BarChart chart;
    private RelativeLayout nodataRelativeLayout;
    private RecyclerView recyclerView;
    private TextView totalEmissionsAmount;
    private TextView totalTraveledKms;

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

        dateText.setText(getCurrentDate());

        rightIcon.setOnClickListener(view -> {
            if (getActivity() instanceof BottomNavigation) {
                ((BottomNavigation) getActivity()).setDateForChallege(dateText, true);
            }
        });

        leftIcon.setOnClickListener(view -> {
            if (getActivity() instanceof BottomNavigation) {
                ((BottomNavigation) getActivity()).setDateForChallege(dateText, false);
            }
        });

        addDataButton.setOnClickListener(view -> {
            if (getActivity() instanceof BottomNavigation) {
                ((BottomNavigation) getActivity()).showDialog(getActivity());
            }
        });

        setChart(view);
    }

    private void setChart(View v) {
        // create a new chart object
        chart = new BarChart(getActivity());
        chart.getDescription().setEnabled(false);
        chart.setOnChartGestureListener(this);

        MyMarkerView mv = new MyMarkerView(getActivity(), R.layout.custom_marker_view);
        mv.setChartView(chart); // For bounds control
        chart.setMarker(mv);

        chart.setDrawGridBackground(false);
        chart.setDrawBarShadow(false);

        ArrayList<String> xAxisLables = new ArrayList();
        xAxisLables.add("1");
        xAxisLables.add("2");
        xAxisLables.add("3");
        xAxisLables.add("4");
        xAxisLables.add("5");
        xAxisLables.add("6");
        xAxisLables.add("7");

        chart.setData(generateBarData(1, 20000, 7, xAxisLables));

        Legend l = chart.getLegend();

        YAxis leftAxis = chart.getAxisLeft();
        leftAxis.setAxisMinimum(0f); // this replaces setStartAtZero(true)

        chart.getAxisRight().setEnabled(false);
        chart.getXAxis().setAxisLineWidth(100f);

        XAxis xAxis = chart.getXAxis();
        ;
        xAxis.setEnabled(false);

        // programmatically add the chart
        FrameLayout parent = v.findViewById(R.id.parentLayout);
        parent.addView(chart);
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

    public void setView(ArrayList<DailyEngagementModel> dailyEngagementModels, ArrayList<DailyEngagementModel> last7EngagementModels) {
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

            for (int i = 0; i < dailyEngagementModels.size(); i++){
                km = km + Integer.parseInt(dailyEngagementModels.get(i).travel_kilometers);
                gm = gm + Math.round(Float.parseFloat(dailyEngagementModels.get(i).ghg_emission));
            }

            totalTraveledKms.setText(km + "km");
            totalEmissionsAmount.setText(gm + "gm");
        }
    }
}