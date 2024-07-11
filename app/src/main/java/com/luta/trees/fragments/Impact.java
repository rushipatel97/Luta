package com.luta.trees.fragments;

import static com.luta.trees.utils.Commons.UsergetApi;
import static com.luta.trees.utils.Commons.dynamicLinkCustomScheme;
import static com.luta.trees.utils.Commons.getCarbonFootPrintNoProgress;
import static com.luta.trees.utils.Commons.isRogersEnable;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;

import com.bumptech.glide.Glide;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.OnChartGestureListener;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.google.firebase.dynamiclinks.FirebaseDynamicLinks;
import com.luta.trees.R;
import com.luta.trees.activities.ACControlV1;
import com.luta.trees.activities.AddUserInfoScreen;
import com.luta.trees.activities.CarbonNeutralActivity;
import com.luta.trees.activities.DailyGHGAutomated;
import com.luta.trees.activities.DailyGHGV1;
import com.luta.trees.activities.FlightDetailsScreen;
import com.luta.trees.activities.FoodControlV1;
import com.luta.trees.activities.FoodDetailsScreen;
import com.luta.trees.activities.FurnaceCalculator;
import com.luta.trees.activities.HeatingAndCoolingActivity;
import com.luta.trees.activities.ImpactMyActionsScreen;
import com.luta.trees.activities.InterviewPreviewScreen;
import com.luta.trees.activities.NotificationScreen;
import com.luta.trees.activities.RBCHomeScreen;
import com.luta.trees.activities.RedeemGHGCoins;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.baseclass.MyMarkerView;
import com.luta.trees.models.AirConditionAuditModel;
import com.luta.trees.models.CarbonNeutralModel;
import com.luta.trees.models.ConnectWithHydroModel;
import com.luta.trees.models.FlightModel;
import com.luta.trees.models.FoodModel;
import com.luta.trees.models.FurnaceAuditModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.models.YeartodateModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.luta.trees.utils.ProgressDialog;
import com.skydoves.progressview.ProgressView;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Locale;

public class Impact extends Fragment implements OnChartGestureListener {

    private View view;
    private YeartodateModel yeartodateModel;
    private FurnaceAuditModel furnaceAuditModel;
    private CarbonNeutralModel carbonNeutralModel;
    private AirConditionAuditModel airConditionAuditModel;
    private TextView totalImpactTextView;
    private TextView graphTitleTextView;
    private TextView graphTitleTextView2;
    private TextView netImpactTextView;
    private TextView furnaceValueTextView;
    private TextView acValueTextView;
    private TextView dailyValueTextView;
    private TextView carbonValueTextView;
    private TextView graphActionButton;
    private TextView dailyTravelTextView;
    private TextView foodValueTextView;
    private TextView flightValueTextView;
    private FrameLayout graphFrameLayout;
    public double netImpact = 0.0;
    public String netImpactValue = "";
    public String totalImpactValue = "";
    private ImageView furnaceImageView;
    private ImageView acImageView;
    public RelativeLayout myactions;
    public boolean refreshUser;
    double footPrint = 0;
    double averageimpact = 0;
    private BarChart chart;
    private TextView furnaceTextView;
    private RelativeLayout rel2;
    private RelativeLayout carbonbadgeView;
    private ImageView badgeImageView;
    private ScrollView energyMainScrollLayout;
    private ScrollView mainImpactScrollLayout;
    private LinearLayout eVehiclesEnergyLayout;
    private LinearLayout solarEnergyLayout;
    private LinearLayout myEnergyAlert;
    private LinearLayout heatingAndCoolingEnergyLayout;
    private LinearLayout oakvilleHydroLayout;
    private LinearLayout connectWithOakvilaLayout;
    private LinearLayout enbridgeLayout;
    private TextView enbridgeText1;
    private TextView enbridgeText2;
    private TextView oakvilleText1;
    private TextView oakvilleText2;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_impact_v1, container, false);

        setIds();
        setFonts();
        // setChart();

        return view;
    }

    private void setFonts() {
        /*graphTitleTextView.setTypeface(Commons.getSemiBoldFontTypeFace(getActivity()));
        graphTitleTextView2.setTypeface(Commons.getRegularFontTypeFace(getActivity()));
        graphActionButton.setTypeface(Commons.getMediumFontTypeFace(getActivity()));
        dailyTravelTextView.setTypeface(Commons.getSemiBoldFontTypeFace(getActivity()));*/
    }

    private void setChart() {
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
        doubles.add("14.2");
        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setDecimalSeparator('.');
        symbols.setGroupingSeparator('\u0000');
        DecimalFormat decimalFormat = new DecimalFormat("#.#", symbols);

        decimalFormat.setMaximumFractionDigits(1);
        String totalimpactStr = decimalFormat.format(carbonNeutralModel.totalimpact);
        String averageimpactStr = decimalFormat.format(carbonNeutralModel.averageimpact);

        doubles.add(totalimpactStr);
        doubles.add(averageimpactStr);
        XAxis xAxis = chart.getXAxis();
        ArrayList<BarEntry> entries = new ArrayList<>();
        entries = getData(doubles);
        for (int i = 0; i < entries.size(); i++) {
            if (entries.get(i).getY() < 0) {
                entries.get(i).setY(0.0f);
            }
        }
        BarDataSet barDataSet = new BarDataSet(entries, getString(R.string.str_carbon_neutral));
        ValueFormatter valueFormatter = new ValueFormatter() {
            @Override
            public String getFormattedValue(float value) {
                return String.format(Locale.US, "%.1f", value);
            }
        };
        Typeface typeface = ResourcesCompat.getFont(getActivity(), R.font.poppins_semibold);
        Typeface typeface2 = ResourcesCompat.getFont(getActivity(), R.font.poppins_regular);
        barDataSet.setValueFormatter(valueFormatter);
        barDataSet.setColors(COLORFUL_COLORS);
        BarData barData = new BarData(barDataSet);
        barData.setBarWidth(0.35f);
        barData.setValueTextSize(10f);
        barData.setValueTypeface(typeface);
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        String[] months = new String[3];
        months[0] = getString(R.string.str_canadian);
        months[1] = getString(R.string.str_you);
        months[2] = getString(R.string.str_app_community);

        chart.getAxisRight().setEnabled(false);
        IndexAxisValueFormatter formatter1 = new IndexAxisValueFormatter(months);
        xAxis.setGranularity(1f);
        xAxis.setValueFormatter(formatter1);
        xAxis.setDrawGridLines(false);
        xAxis.setDrawAxisLine(false);
        xAxis.setTypeface(typeface2);

        chart.getAxisLeft().setEnabled(false);
        chart.getAxisLeft().setAxisMinimum(0f);
        chart.setData(barData);
        chart.setFitBars(true);
        chart.getDescription().setEnabled(false);
        chart.getLegend().setEnabled(false);

        // set space between bars
        float groupSpace = 0.1f;
        float groupWidth = entries.size() + groupSpace;
        xAxis.setAxisMinimum(1 - groupWidth / 2);
        xAxis.setAxisMaximum(1 + groupWidth / 2);

        chart.setExtraBottomOffset(10f);
        chart.invalidate();

        // programmatically add the chart

        graphFrameLayout.removeAllViews();
        graphFrameLayout.addView(chart);

        /*if (carbonNeutralModel.footprint != 0 && carbonNeutralModel.averageimpact != 0) {
            graphActionButton.setVisibility(View.VISIBLE);
        } else {
            graphActionButton.setVisibility(View.VISIBLE);
            graphActionButton.setText(getResources().getString(R.string.start_tracking));
        }*/

        if (carbonNeutralModel.footprint == 0) {
            graphActionButton.setVisibility(View.VISIBLE);
            carbonbadgeView.setVisibility(View.GONE);
            graphActionButton.setText(getResources().getString(R.string.start_tracking));
        } else if (carbonNeutralModel.treetocarbonneutral > 0) {
            graphActionButton.setVisibility(View.VISIBLE);
            graphActionButton.setText(getResources().getString(R.string.str_go_to_carbon_neutral));
            carbonbadgeView.setVisibility(View.GONE);
        } else {
            graphActionButton.setVisibility(View.GONE);
            graphActionButton.setText("");
            carbonbadgeView.setVisibility(View.VISIBLE);
            if (Commons.getSystemLanguage().equalsIgnoreCase("fr")) {
                Glide.with(this).load(getResources().getDrawable(R.drawable.carbon_badge_french)).into(badgeImageView);
            } else {
                Glide.with(getActivity()).load("https://treecanada-production.s3.ca-central-1.amazonaws.com/images/169865699716818940141_en%20%282%29.png").into(badgeImageView);
            }
            carbonbadgeView.setOnClickListener(v -> shareCarbonNeutral());
            //graphActionButton.setText(getResources().getString(R.string.str_carbon_neutral_badge));
        }
    }

    public static final int[] COLORFUL_COLORS = {
            Color.rgb(192, 192, 192),
            Color.rgb(192, 192, 192),
            Color.rgb(192, 192, 192),
            Color.rgb(192, 192, 192),
            Color.rgb(192, 192, 192),
            Color.rgb(192, 192, 192),
            Color.rgb(192, 192, 192)};

    private ArrayList<BarEntry> getData(ArrayList<String> strings) {
        ArrayList<BarEntry> entries = new ArrayList<>();

        entries.add(new BarEntry(0f, Float.parseFloat(strings.get(0))));
        entries.add(new BarEntry(1f, Float.parseFloat(strings.get(1))));
        entries.add(new BarEntry(2f, Float.parseFloat(strings.get(2))));
        return entries;

    }

    private void setIds() {
        myactions = view.findViewById(R.id.myactions);
        RelativeLayout rel1 = view.findViewById(R.id.rel1);
        rel2 = view.findViewById(R.id.rel2);
        carbonbadgeView = view.findViewById(R.id.carbonbadgeView);
        badgeImageView = view.findViewById(R.id.badgeImageView);
        mainImpactScrollLayout = view.findViewById(R.id.mainImpactScrollLayout);
        energyMainScrollLayout = view.findViewById(R.id.energyMainScrollLayout);
        eVehiclesEnergyLayout = view.findViewById(R.id.eVehiclesEnergyLayout);
        solarEnergyLayout = view.findViewById(R.id.solarEnergyLayout);
        myEnergyAlert = view.findViewById(R.id.myEnergyAlert);
        heatingAndCoolingEnergyLayout = view.findViewById(R.id.heatingAndCoolingEnergyLayout);
        oakvilleHydroLayout = view.findViewById(R.id.oakvilleHydroLayout);
        enbridgeLayout = view.findViewById(R.id.enbridgeLayout);
        enbridgeText1 = view.findViewById(R.id.enbridgeText1);
        enbridgeText2 = view.findViewById(R.id.enbridgeText2);
        oakvilleText1 = view.findViewById(R.id.oakvilleText1);
        oakvilleText2 = view.findViewById(R.id.oakvilleText2);
        connectWithOakvilaLayout = view.findViewById(R.id.connectWithOakvilaLayout);

        RelativeLayout rel3 = view.findViewById(R.id.rel3);
        RelativeLayout rel6 = view.findViewById(R.id.rel6);

        RelativeLayout rel4 = view.findViewById(R.id.rel4);
        RelativeLayout rel5 = view.findViewById(R.id.rel5);

        totalImpactTextView = view.findViewById(R.id.totalImpactTextView);
        dailyTravelTextView = view.findViewById(R.id.dailyTravelTextView);
        graphTitleTextView = view.findViewById(R.id.graphTitleTextView);
        graphTitleTextView2 = view.findViewById(R.id.graphTitleTextView2);
        graphFrameLayout = view.findViewById(R.id.graphFrameLayout);
        netImpactTextView = view.findViewById(R.id.netImpactTextView);
        furnaceValueTextView = view.findViewById(R.id.furnaceValueTextView);
        acValueTextView = view.findViewById(R.id.acValueTextView);
        dailyValueTextView = view.findViewById(R.id.dailyValueTextView);
        carbonValueTextView = view.findViewById(R.id.carbonValueTextView);
        graphActionButton = view.findViewById(R.id.graphActionButton);
        foodValueTextView = view.findViewById(R.id.foodValueTextView);
        flightValueTextView = view.findViewById(R.id.flightValueTextView);
        furnaceImageView = view.findViewById(R.id.furnaceImageView);
        acImageView = view.findViewById(R.id.acImageView);
        furnaceTextView = view.findViewById(R.id.furnaceTextView);
        ImageView estimatedInfoImageView = view.findViewById(R.id.estimatedInfoImageView);

        RelativeLayout rell1 = view.findViewById(R.id.rell1);
        RelativeLayout rell2 = view.findViewById(R.id.rell2);

        int airId = LutaPreferences.getInstance().getPref().getInt(Commons.airConditionId, 0);

        if (Commons.isEcoShiftEnable()) {
            mainImpactScrollLayout.setVisibility(View.GONE);
            myactions.setVisibility(View.GONE);
            energyMainScrollLayout.setVisibility(View.VISIBLE);
        } else {
            mainImpactScrollLayout.setVisibility(View.VISIBLE);
            energyMainScrollLayout.setVisibility(View.GONE);
        }

        if (airId == 0) {
            furnaceTextView.setText(getString(R.string.str_heating_cooling));
            rel2.setVisibility(View.GONE);
        } else {
            furnaceTextView.setText(getString(R.string.str_heating));
            rel2.setVisibility(View.VISIBLE);
        }

        rell1.setOnClickListener(view -> {
            ((RBCHomeScreen) requireActivity()).showDialogForPopUp();
        });
        oakvilleHydroLayout.setOnClickListener(view -> {
            showConnectHydroAlert(true);
        });
        enbridgeLayout.setOnClickListener(view -> {
            // showConnectHydroAlert(false);
        });
        myEnergyAlert.setOnClickListener(view -> {
            Intent intent = new Intent(requireActivity(), NotificationScreen.class);
            intent.putExtra("isFromMyEnergyAlert", true);
            startActivity(intent);
        });

        heatingAndCoolingEnergyLayout.setOnClickListener(view -> {
            Intent intent = new Intent(requireActivity(), HeatingAndCoolingActivity.class);
            intent.putExtra("fromWhichScreen", 0);
            intent.putExtra("userModel", ((RBCHomeScreen) requireActivity()).userModel);
            startActivity(intent);
        });

        solarEnergyLayout.setOnClickListener(view -> {
            Intent intent = new Intent(requireActivity(), HeatingAndCoolingActivity.class);
            intent.putExtra("fromWhichScreen", 1);
            intent.putExtra("userModel", ((RBCHomeScreen) requireActivity()).userModel);
            startActivity(intent);
        });
        connectWithOakvilaLayout.setOnClickListener(view -> {
            showConnectOakvillaDialog();
        });

        eVehiclesEnergyLayout.setOnClickListener(view -> {
            Intent intent = new Intent(requireActivity(), HeatingAndCoolingActivity.class);
            intent.putExtra("fromWhichScreen", 2);
            intent.putExtra("userModel", ((RBCHomeScreen) requireActivity()).userModel);
            startActivity(intent);
        });

        estimatedInfoImageView.setOnClickListener(view -> {
            ((RBCHomeScreen) requireActivity()).showDialogForEstimatedPopUp();
        });

        graphActionButton.setOnClickListener(view -> {
            if (isCompleteInterview()) {
                if (graphActionButton.getText().toString().equals(getResources().getString(R.string.start_tracking))) {
                    Intent intent = new Intent(getActivity(), InterviewPreviewScreen.class);
                    startActivity(intent);
                } else if (graphActionButton.getText().toString().equals(getResources().getString(R.string.str_go_to_carbon_neutral))) {
                    if (Commons.isRogersEnable()) {
                        showAlert(carbonNeutralModel.treetocarbonneutral);
                    } else {
                        Intent intent = new Intent(getActivity(), AddUserInfoScreen.class);
                        // intent.putExtra("id", id);
                        intent.putExtra("isFromCarbonNeutral", true);
                        intent.putExtra("quantity", 1);
                        intent.putExtra("number_of_trees", String.valueOf(carbonNeutralModel.treetocarbonneutral));
                        intent.putExtra("amount", Double.valueOf(String.valueOf(carbonNeutralModel.treetocarbonneutral * carbonNeutralModel.amount)));
                        intent.putExtra("originalAmount", Double.valueOf(String.valueOf(carbonNeutralModel.amount)));
                        startActivityForResult(intent, 121);
                    }

                } else {
                    shareCarbonNeutral();
                }
            }
        });

        rell2.setOnClickListener(view -> {
            ((RBCHomeScreen) requireActivity()).showNetDialogForPopUp();
        });

        rel1.setOnClickListener(view -> {
            if (getActivity() instanceof RBCHomeScreen) {
                if (isCompleteInterview()) {
                    /*if (((RBCHomeScreen) getActivity()).furnaceAuditModel != null && ((RBCHomeScreen) getActivity()).furnaceAuditModel.user_control_furnace.equalsIgnoreCase("1")) {
                        Intent intent = new Intent(getActivity(), EnergyReport.class);
                        intent.putExtra("isFuranceAdded", true);
                        intent.putExtra("isAirConditionAdded", false);
                        intent.putExtra("furnaceAuditModel", ((RBCHomeScreen) getActivity()).furnaceAuditModel);
                        intent.putExtra("furanceshow", true);
                        startActivityForResult(intent, 133);
                    } else {*/
                    if (graphActionButton.getText().toString().equals(getResources().getString(R.string.start_tracking))) {
                        Intent intent = new Intent(getActivity(), InterviewPreviewScreen.class);
                        startActivity(intent);
                    } else {
                        Intent intent = new Intent(getActivity(), FurnaceCalculator.class);
                        intent.putExtra("isUpdateIntro", true);
                        intent.putExtra("furnaceUpdateModel", furnaceAuditModel);
                        startActivityForResult(intent, 133);
                    }
                    //}
                }
            }
        });

        rel2.setOnClickListener(view -> {
            if (getActivity() instanceof RBCHomeScreen) {
                if (isCompleteInterview()) {
                    /*if (((RBCHomeScreen) getActivity()).airConditionAuditModel != null && ((RBCHomeScreen) getActivity()).airConditionAuditModel.user_control_ac.equalsIgnoreCase("1")) {
                        Intent intent = new Intent(getActivity(), EnergyReport.class);
                        intent.putExtra("isFuranceAdded", false);
                        intent.putExtra("isAirConditionAdded", true);
                        intent.putExtra("airConditionAuditModel", ((RBCHomeScreen) getActivity()).airConditionAuditModel);
                        intent.putExtra("acaudit", true);
                        startActivityForResult(intent, 134);
                    } else {*/
                    if (graphActionButton.getText().toString().equals(getResources().getString(R.string.start_tracking))) {
                        Intent intent = new Intent(getActivity(), InterviewPreviewScreen.class);
                        startActivity(intent);
                    } else {
                        Intent intent = new Intent(getActivity(), ACControlV1.class);
                        intent.putExtra("isUpdateIntro", true);
                        intent.putExtra("acUpdateModel", airConditionAuditModel);
                        startActivityForResult(intent, 134);
                    }
                    //}
                }
            }
        });

        rel3.setOnClickListener(view -> {
            if (isCompleteInterview()) {
                if (graphActionButton.getText().toString().equals(getResources().getString(R.string.start_tracking))) {
                    Intent intent = new Intent(getActivity(), InterviewPreviewScreen.class);
                    startActivity(intent);
                } else {
                    Intent intent = new Intent(getActivity(), DailyGHGAutomated.class);
                    startActivityForResult(intent, 125);
                }
            }
        });

        rel6.setOnClickListener(view -> {
            if (isCompleteInterview() && carbonNeutralModel != null) {
                if (graphActionButton.getText().toString().equals(getResources().getString(R.string.start_tracking))) {
                    Intent intent = new Intent(getActivity(), InterviewPreviewScreen.class);
                    startActivity(intent);
                } else {
                    Intent intent = new Intent(getActivity(), CarbonNeutralActivity.class);
                    intent.putExtra("footprint", String.valueOf(footPrint));
                    intent.putExtra("treetocarbonneutral", carbonNeutralModel.treetocarbonneutral);
                    intent.putExtra("averageimpact", String.valueOf(averageimpact));
                    startActivity(intent);
                }
            }
        });

        rel4.setOnClickListener(view -> {
           /* if (addYourFoodTextView.getVisibility() == View.VISIBLE) {
                Intent intent = new Intent(getActivity(), FoodEatV1.class);
                startActivityForResult(intent, 121);

                return;
            }*/
            if (isCompleteInterview()) {
                if (graphActionButton.getText().toString().equals(getResources().getString(R.string.start_tracking))) {
                    Intent intent = new Intent(getActivity(), InterviewPreviewScreen.class);
                    startActivity(intent);
                } else {
                    Intent intent = new Intent(getActivity(), FoodDetailsScreen.class);
                    intent.putExtra("foodValue", foodValueTextView.getText().toString().trim());
                    startActivityForResult(intent, 121);
                }
            }
        });

        rel5.setOnClickListener(view -> {
            /*if (addYourFlightTextView.getVisibility() == View.VISIBLE) {
                Intent intent = new Intent(getActivity(), FlightWeekV1.class);
                startActivityForResult(intent, 122);
            }*/
            if (isCompleteInterview()) {
                if (graphActionButton.getText().toString().equals(getResources().getString(R.string.start_tracking))) {
                    Intent intent = new Intent(getActivity(), InterviewPreviewScreen.class);
                    startActivity(intent);
                } else {
                    Intent intent = new Intent(getActivity(), FlightDetailsScreen.class);
                    startActivityForResult(intent, 122);
                }
            }

            /*Intent intent = new Intent(getActivity(), FlightControlV1.class);
            intent.putExtra("isUpdateBoarding", true);
            startActivity(intent);*/
        });

        myactions.setOnClickListener(view -> {
            /*boolean isFirstActionClick = LutaPreferences.getInstance().getPref().getBoolean("isFirstActionClick", false);
            if (!isFirstActionClick) {
                LutaPreferences.getInstance().getEditor().putBoolean("isFirstActionClick", true).apply();

                AlertDialog.Builder builder = new AlertDialog.Builder(requireActivity());
                builder.setMessage(getString(R.string.my_actions_plant_trees))
                        .setCancelable(false)
                        .setPositiveButton("Okay", (dialog, id) -> {
                            dialog.dismiss();

                            performClick();
                        });
                AlertDialog alert = builder.create();
                alert.show();
            } else {*/
            if (isCompleteInterview()) {
                performClick();
            }
            // }
        });

        /*furnaceImageView.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), FurnaceControlV1.class);
            intent.putExtra("isUpdateIntro", true);
            intent.putExtra("furnaceUpdateModel", furnaceAuditModel);
            startActivityForResult(intent, 133);
        });

        acImageView.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), ACControlV1.class);
            intent.putExtra("isUpdateIntro", true);
            intent.putExtra("acUpdateModel", airConditionAuditModel);
            startActivityForResult(intent, 134);
        });*/
    }

    private void showConnectHydroAlert(boolean isFromOakvilleHydro) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        String message = requireContext().getResources().getString(R.string.str_connect_green_button_data_text);

        if (isFromOakvilleHydro) {
            String hasHydroPermission = ((RBCHomeScreen) requireActivity()).userModel.hasHydroPermission;
            if (hasHydroPermission.equals("1")) {
                message = requireContext().getResources().getString(R.string.str_remove_permission);
            }
        } else {
            String hasHydroPermission = ((RBCHomeScreen) requireActivity()).userModel.hasEnbridgePermission;
            if (hasHydroPermission.equals("1")) {
                message = requireContext().getResources().getString(R.string.str_remove_permission);
            }
        }
        builder.setMessage(message)
                .setCancelable(false)
                .setPositiveButton(getResources().getString(R.string.str_yes), (dialog, id) -> {
                    int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
                    String customerId = ((RBCHomeScreen) requireActivity()).userModel.hydro_customer_id;
                    if (isFromOakvilleHydro) {
                        String hasHydroPermission = ((RBCHomeScreen) requireActivity()).userModel.hasHydroPermission;
                        if (hasHydroPermission.equals("1")) {
                            hasHydroPermission = "0";
                        } else {
                            hasHydroPermission = "1";
                        }

                        ConnectWithHydroModel connectWithHydroModel = new ConnectWithHydroModel(userId, customerId, "0", hasHydroPermission, "");
                        ((BaseActivity) requireActivity()).updateHydro(requireContext(), connectWithHydroModel, "updateHydroPermission");
                    } else {
                        String hasHydroPermission = ((RBCHomeScreen) requireActivity()).userModel.hasEnbridgePermission;
                        if (hasHydroPermission.equals("1")) {
                            hasHydroPermission = "0";
                        } else {
                            hasHydroPermission = "1";
                        }
                        ConnectWithHydroModel connectWithHydroModel = new ConnectWithHydroModel(userId, "0", customerId, "", hasHydroPermission);
                        ((BaseActivity) requireActivity()).updateEnbridge(requireContext(), connectWithHydroModel, "updateEnbridgePermission");
                    }

                    dialog.dismiss();
                })
                .setNegativeButton(getResources().getString(R.string.str_no), (dialog, id) -> dialog.dismiss());
        AlertDialog alert = builder.create();
        alert.show();
    }

    private boolean isCompleteInterview() {
        boolean furnaceAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.furnaceAdded, false);
        boolean acAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.acAdded, false);
        boolean dailyGhgAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.dailyGhgAdded, false);
        boolean flightAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.flightAdded, false);
        boolean foodAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.foodAdded, false);
        /*boolean userInfoAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.userInfoAdded, false);

        if (!userInfoAdded) {
            Intent intent = new Intent(getActivity(), UserInformationScreen.class);
            startActivity(intent);
            return false;
        }*/

        if (!furnaceAdded) {
            Intent intent = new Intent(getActivity(), InterviewPreviewScreen.class);
            startActivity(intent);
            return false;
        }

        if (!acAdded) {
            Intent intent = new Intent(getActivity(), ACControlV1.class);
            startActivity(intent);
            return false;
        }

        if (!dailyGhgAdded) {
            Intent intent = new Intent(getActivity(), DailyGHGV1.class);
            startActivity(intent);
            return false;
        }

        if (!foodAdded) {
            Intent intent = new Intent(getActivity(), FoodControlV1.class);
            startActivity(intent);
            return false;
        }
        return true;
    }

    public void setData(ArrayList<YeartodateModel> yeartodateModels) {
        if (yeartodateModels.size() > 0) {
            yeartodateModel = yeartodateModels.get(0);
        }
        setData();
    }

    private void showConnectOakvillaDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle("Please select option")
                .setPositiveButton("Phone", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();

                        Intent intent = new Intent(Intent.ACTION_DIAL);
                        intent.setData(Uri.parse("tel:" + "+1 905 825 9400"));
                        startActivity(intent);

                    }
                })
                .setNegativeButton("Email", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();

                        String[] address = {"customerservice@oakvillehydro.com"};
                        Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
                        emailIntent.setData(Uri.parse("mailto:")); // only email apps should handle this
                        emailIntent.putExtra(Intent.EXTRA_SUBJECT, Commons.isRogersEnable() ? getString(R.string.str_from_tree_canada_carbon_tracker_user_rogers) : getString(R.string.str_from_tree_canada_carbon_tracker_user));
                        emailIntent.putExtra(Intent.EXTRA_EMAIL, address);
                        emailIntent.putExtra(Intent.EXTRA_TEXT, "");
                        try {
                            startActivity(Intent.createChooser(emailIntent, "Send mail"));
                        } catch (android.content.ActivityNotFoundException ex) {
                            Toast.makeText(getActivity(), getString(R.string.no_email_text), Toast.LENGTH_SHORT).show();
                        }
                    }
                })
                .setNeutralButton("Cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });

        // Create and show the alert dialog
        AlertDialog dialog = builder.create();
        dialog.show();
    }

    private void showAlert(int no_off_trees) {
        final Dialog dialog = new Dialog(requireContext());
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.popup_go_carbon_neutral);

        TextView infoTextView = dialog.findViewById(R.id.infoTextView);
        TextView redeemTextView = dialog.findViewById(R.id.redeemTextView);
        TextView noTextView = dialog.findViewById(R.id.noTextView);
        ImageView carbonBadgeIv = dialog.findViewById(R.id.carbonBadgeIv);
        ProgressView progressView1 = dialog.findViewById(R.id.progressView1);
        TextView totalMonthlyDrawPointTv = dialog.findViewById(R.id.totalMonthlyDrawPointTv);
        infoTextView.setText(getString(R.string.str_congratulations_for_going_carbon_neutral_by_planting2) + " " + no_off_trees + " " + getString(R.string.str_trees_planting_trees_is_one_way_to_help_compensate_for_carbon_emissions_that_cannot_be_reduced_your_card_will_be_charged_for2));

        int totalTrees = no_off_trees + ((RBCHomeScreen) requireActivity()).userModel.number_of_tree_planted;

        if (Commons.getSystemLanguage().equalsIgnoreCase("fr")) {
            Glide.with(this).load(getResources().getDrawable(R.drawable.carbon_badge_french)).into(carbonBadgeIv);
        } else {
            Glide.with(getActivity()).load("https://treecanada-production.s3.ca-central-1.amazonaws.com/images/169865699716818940141_en%20%282%29.png").placeholder(getResources().getDrawable(R.drawable.carbon_badge_french)).into(carbonBadgeIv);
        }

        totalMonthlyDrawPointTv.setText("" + totalTrees);
        progressView1.setLabelText("" + ((RBCHomeScreen) requireActivity()).userModel.number_of_tree_planted + "\n" + requireContext().getResources().getString(R.string.str_planted));
        int progress = (((RBCHomeScreen) requireActivity()).userModel.number_of_tree_planted * 100) / totalTrees;
        progressView1.setProgress(progress);

        redeemTextView.setOnClickListener(v -> {
            dialog.dismiss();
            Intent intent = new Intent(requireActivity(), RedeemGHGCoins.class);
            intent.putExtra("isFromEcoChampion", true);
            intent.putExtra("isFromPlantTrees", true);
            requireContext().startActivity(intent);
        });
        noTextView.setOnClickListener(v -> {
            dialog.dismiss();
        });
        dialog.getWindow().setLayout(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
        dialog.show();
    }

    public void setUser(UserModel userModel) {
        setData();
    }

    public void setGreenButtonData(String hasHydroPermission, String hasEnbridgePermission) {
        if (hasHydroPermission.equals("1")) {
            oakvilleText1.setTextColor(getResources().getColor(R.color.white));
            oakvilleText2.setTextColor(getResources().getColor(R.color.white));
            oakvilleHydroLayout.setBackground(getResources().getDrawable(R.drawable.rounded_green_bg));
        } else {
            oakvilleText1.setTextColor(getResources().getColor(R.color.rightKnowledgeTestAnswerColor));
            oakvilleText2.setTextColor(getResources().getColor(R.color.green_ecoshift));
            oakvilleHydroLayout.setBackground(getResources().getDrawable(R.drawable.rounded_green_border_bg));
        }

        if (hasEnbridgePermission.equals("1")) {
            enbridgeText1.setTextColor(getResources().getColor(R.color.white));
            enbridgeText2.setTextColor(getResources().getColor(R.color.white));
            enbridgeLayout.setBackground(getResources().getDrawable(R.drawable.rounded_green_bg));
        } else {
            enbridgeText1.setTextColor(getResources().getColor(R.color.rightKnowledgeTestAnswerColor));
            enbridgeText2.setTextColor(getResources().getColor(R.color.green_ecoshift));
            enbridgeLayout.setBackground(getResources().getDrawable(R.drawable.rounded_green_border_bg));
        }

    }

    public void setFurnace(FurnaceAuditModel furnaceAuditModel) {
        this.furnaceAuditModel = furnaceAuditModel;

        /*if (furnaceAuditModel != null && furnaceAuditModel.user_control_furnace.equalsIgnoreCase("1")) {
            furnaceImageView.setVisibility(View.VISIBLE);
        } else {
            furnaceImageView.setVisibility(View.GONE);
        }*/
        furnaceImageView.setVisibility(View.VISIBLE);

        if (furnaceAuditModel != null && furnaceAuditModel.furance_type.equalsIgnoreCase("3")) {
            furnaceTextView.setText(getResources().getString(R.string.heating_cooling_add));
            rel2.setVisibility(View.GONE);
        } else {
            furnaceTextView.setText(getResources().getString(R.string.heating));
            rel2.setVisibility(View.VISIBLE);
        }
        setData();
    }

    public void setAc(AirConditionAuditModel airConditionAuditModel) {
        this.airConditionAuditModel = airConditionAuditModel;

        int airId = LutaPreferences.getInstance().getPref().getInt(Commons.airConditionId, 0);
        if (airId == 0) {
            acImageView.setVisibility(View.GONE);
        } else {
            acImageView.setVisibility(View.VISIBLE);
        }
        setData();
    }

    public void setVisibilityForFoodFLight(ArrayList<FoodModel> foodModels, ArrayList<FlightModel> flightModels) {
        setData();
    }

    public void setCarbonNeutral(CarbonNeutralModel carbonNeutralModel) {
        this.carbonNeutralModel = carbonNeutralModel;
        if (this.carbonNeutralModel == null) {
            this.carbonNeutralModel = new CarbonNeutralModel();
        }
        setData();
        setChart();
    }

    public void shareCarbonNeutral() {
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

        String imageUrl = "https://treecanada-production.s3.ca-central-1.amazonaws.com/images/1705895767carbon_badge_french.png";

        if (!Commons.getSystemLanguage().equalsIgnoreCase("fr")) {
            imageUrl = "https://treecanada-production.s3.ca-central-1.amazonaws.com/images/169865699716818940141_en%20%282%29.png";
        }

        ProgressDialog progressDialog = ProgressDialog.show(getActivity());
        FirebaseDynamicLinks.getInstance().createDynamicLink()
                .setLink(Uri.parse("https://treecanada.ca/carbon-calculator/app/inviteUser?uid=" + userId))
                .setDomainUriPrefix(getActivity().getResources().getString(R.string.str_dynamic_link)) // Set parameters
                .setSocialMetaTagParameters(
                        new DynamicLink.SocialMetaTagParameters.Builder()
                                .setDescription(getString(R.string.str_carbon_neutral))
                                .setImageUrl(Uri.parse(imageUrl))
                                .build())
                .setAndroidParameters(
                        new DynamicLink.AndroidParameters.Builder(getActivity().getResources().getString(R.string.str_android_package_name))
                                .setMinimumVersion(1)
                                .setFallbackUrl(Uri.parse(getActivity().getResources().getString(R.string.str_playstore_link)))
                                .build())
                .setIosParameters(
                        new DynamicLink.IosParameters.Builder(getResources().getString(R.string.str_ios_bundle_id))
                                .setIpadBundleId(getResources().getString(R.string.str_ios_bundle_id))
                                .setFallbackUrl(Uri.parse(getResources().getString(R.string.str_ios_fallback_url)))
                                .setIpadFallbackUrl(Uri.parse(getResources().getString(R.string.str_ios_fallback_url)))
                                .setMinimumVersion("1.0")
                                .setCustomScheme(dynamicLinkCustomScheme)
                                .setAppStoreId(getResources().getString(R.string.str_ios_store_id))
                                .build())
                .buildShortDynamicLink()
                .addOnCompleteListener(task -> {
                    progressDialog.dismiss();
                    if (task.isSuccessful()) {
                        String message = getResources().getString(R.string.str_badge_come_join_me_on_tree_canada_carbon_tracker_to_get_amazing_badges);
                        if (isRogersEnable()) {
                            message = getResources().getString(R.string.str_badge_come_join_me_on_tree_canada_carbon_tracker_to_get_amazing_badges_rogers);
                        }
                        String shortLink = task.getResult().getShortLink().toString();

                        Intent shareIntent = new Intent();
                        shareIntent.setAction(Intent.ACTION_SEND);
                        shareIntent.setType("text/plain");
                        shareIntent.putExtra(Intent.EXTRA_TEXT, getString(R.string.str_i_earned_a) + getString(R.string.str_carbon_neutral) + message + shortLink);
                        startActivity(Intent.createChooser(shareIntent, "Invite"));
                    }
                });
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 133 && resultCode == Activity.RESULT_OK) {
            //Refresh
            ((RBCHomeScreen) getActivity()).getFurnaceAudit(getActivity(), "furnaceAudit");
            ((RBCHomeScreen) requireActivity()).getCarbonFootPrintAudit(getActivity(), getCarbonFootPrintNoProgress);
            ((RBCHomeScreen) requireActivity()).getyeartodateconsumption(getActivity(), "yearTodateRefresh");
        } else if (requestCode == 134 && resultCode == Activity.RESULT_OK) {
            ((RBCHomeScreen) getActivity()).getAirConditionAudit(getActivity(), "acAuditUpdate");
            ((RBCHomeScreen) requireActivity()).getCarbonFootPrintAudit(getActivity(), getCarbonFootPrintNoProgress);
            ((RBCHomeScreen) requireActivity()).getyeartodateconsumption(getActivity(), "yearTodateRefresh");
        } else if (requestCode == 125 && resultCode == Activity.RESULT_OK) {
            ((RBCHomeScreen) requireActivity()).getCarbonFootPrintAudit(getActivity(), getCarbonFootPrintNoProgress);
            ((RBCHomeScreen) requireActivity()).getyeartodateconsumption(getActivity(), "yearTodateRefresh");
        } else if (requestCode == 121 && resultCode == Activity.RESULT_OK) {
            //addYourFoodTextView.setVisibility(View.GONE);
            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            ((RBCHomeScreen) requireActivity()).getUserDetailsById(getActivity(), userId, UsergetApi);
            ((RBCHomeScreen) requireActivity()).getFood(getActivity(), Commons.getFoodRefresh);
            ((RBCHomeScreen) requireActivity()).getyeartodateconsumption(getActivity(), "yearTodateRefresh");
            ((RBCHomeScreen) requireActivity()).getCarbonFootPrintAudit(getActivity(), getCarbonFootPrintNoProgress);

        } else if (requestCode == 122 && resultCode == Activity.RESULT_OK) {
            //addYourFlightTextView.setVisibility(View.GONE);
            ((RBCHomeScreen) requireActivity()).getFlightAudit(getActivity(), Commons.getFlightRefresh);
            ((RBCHomeScreen) requireActivity()).getyeartodateconsumption(getActivity(), "yearTodateRefresh");
            ((RBCHomeScreen) requireActivity()).getCarbonFootPrintAudit(getActivity(), getCarbonFootPrintNoProgress);
        } else if (requestCode == 128 && resultCode == Activity.RESULT_OK) {
            if (data != null) {
                boolean isFurnace = data.getBooleanExtra("isFurnace", false);
                boolean isAc = data.getBooleanExtra("isAc", false);

                if (isAc) {
                    airConditionAuditModel = data.getParcelableExtra("airConditionAuditModel");
                    ((RBCHomeScreen) requireActivity()).airConditionAuditModel = airConditionAuditModel;
                }

                if (isFurnace) {
                    furnaceAuditModel = data.getParcelableExtra("furnaceAuditModel");
                    ((RBCHomeScreen) requireActivity()).furnaceAuditModel = furnaceAuditModel;
                }

                if (isFurnace || isAc) {
                    yeartodateModel = data.getParcelableExtra("yeartodateModel");
                    ((RBCHomeScreen) requireActivity()).yeartodateModel = yeartodateModel;
                    ((RBCHomeScreen) requireActivity()).updateHomeScreen(yeartodateModel);
                    setData();
                }
            }
        }
    }

    private void setData() {
        double valueEstimatedGhgFurnace = 0;
        if (yeartodateModel != null) {
            valueEstimatedGhgFurnace = yeartodateModel.furance_co2_consumption.equalsIgnoreCase("") ? 0 : Double.parseDouble(yeartodateModel.furance_co2_consumption);
        }

        double valueEstimatedGhgAC = 0;
        if (yeartodateModel != null) {
            valueEstimatedGhgAC = yeartodateModel.ac_co2_consumption.equalsIgnoreCase("") ? 0 : Double.parseDouble(yeartodateModel.ac_co2_consumption);
        }

        double averageValue = 0;
        if (yeartodateModel != null) {
            averageValue = yeartodateModel.daily_average_communte_co2_consumption.equalsIgnoreCase("") ? 0 : Double.parseDouble(yeartodateModel.daily_average_communte_co2_consumption);
        }

        double foodValue = 0;
        if (yeartodateModel != null) {
            foodValue = yeartodateModel.food_co2_consumption.equalsIgnoreCase("") ? 0 : Double.parseDouble(yeartodateModel.food_co2_consumption);
        }

        double flightValue = 0;
        if (yeartodateModel != null) {
            flightValue = yeartodateModel.air_travel_co2_consumption.equalsIgnoreCase("") ? 0 : Double.parseDouble(yeartodateModel.air_travel_co2_consumption);
        }

        double totalImpact = getNetImpact();
        if (yeartodateModel != null) {
            netImpact = totalImpact - Double.parseDouble(yeartodateModel.tree_saving);
            netImpactTextView.setText((int) Math.ceil((netImpact)) + getActivity().getString(R.string.kg));
            netImpactValue = (int) Math.ceil((netImpact)) + getActivity().getString(R.string.kg);
        } else {
            netImpactTextView.setText("0.0" + getActivity().getString(R.string.kg));
            netImpactValue = "0.0" + getActivity().getString(R.string.kg);
        }

        if (carbonNeutralModel != null &&
                carbonNeutralModel.footprint != 0) {
            DecimalFormatSymbols symbols = new DecimalFormatSymbols();
            symbols.setDecimalSeparator('.');
            symbols.setGroupingSeparator('\u0000');
            footPrint = carbonNeutralModel.footprint;
            DecimalFormat df = new DecimalFormat("#.##", symbols);
            String formattedValue = df.format(footPrint);
            footPrint = Double.parseDouble(formattedValue);

            if (carbonNeutralModel.averageimpact != 0) {
                String averageImpactValue = df.format(carbonNeutralModel.averageimpact);
                averageimpact = Double.parseDouble(averageImpactValue);
            }
        }
        totalImpactTextView.setText((int) Math.ceil((totalImpact)) + getActivity().getString(R.string.kg));
        totalImpactValue = (int) Math.ceil((totalImpact)) + getActivity().getString(R.string.kg);
        furnaceValueTextView.setText((int) Math.ceil(valueEstimatedGhgFurnace) + getActivity().getString(R.string.kg));
        acValueTextView.setText((int) Math.ceil(valueEstimatedGhgAC) + getActivity().getString(R.string.kg));
        foodValueTextView.setText((int) Math.ceil(foodValue) + getActivity().getString(R.string.kg));
        flightValueTextView.setText((int) Math.ceil(flightValue) + getActivity().getString(R.string.kg));
        dailyValueTextView.setText((int) Math.ceil(averageValue) + getActivity().getString(R.string.kg));
        carbonValueTextView.setText(footPrint + getActivity().getString(R.string.kg));

    }

    private Double getNetImpact() {
        if (yeartodateModel != null) {
            double acSavings = 0;
            double furnaceSavings = 0;
            double treeSavings = 0;
            double foodSavings = 0;
            double flightSavings = 0;

            if (!yeartodateModel.ac_co2_consumption.equalsIgnoreCase("")) {
                acSavings = Math.ceil(Double.parseDouble(yeartodateModel.ac_co2_consumption));
            }

            if (!yeartodateModel.furance_co2_consumption.equalsIgnoreCase("")) {
                furnaceSavings = Math.ceil(Double.parseDouble(yeartodateModel.furance_co2_consumption));
            }

            if (!yeartodateModel.daily_average_communte_co2_consumption.equalsIgnoreCase("")) {
                treeSavings = Math.ceil(Double.parseDouble(yeartodateModel.daily_average_communte_co2_consumption));
            }

            if (!yeartodateModel.food_co2_consumption.equalsIgnoreCase("")) {
                foodSavings = Math.ceil(Double.parseDouble(yeartodateModel.food_co2_consumption));
            }

            if (!yeartodateModel.air_travel_co2_consumption.equalsIgnoreCase("")) {
                flightSavings = Math.ceil(Double.parseDouble(yeartodateModel.air_travel_co2_consumption));
            }

            return acSavings + furnaceSavings + treeSavings + foodSavings + flightSavings;
        }
        return 0.0;
    }

    private void performClick() {

        Intent intent = new Intent(getActivity(), ImpactMyActionsScreen.class);
        intent.putExtra("yeartodateModel", yeartodateModel);
        intent.putExtra("furnaceAuditModel", furnaceAuditModel);
        intent.putExtra("airConditionAuditModel", airConditionAuditModel);
        intent.putExtra("netImpact", netImpact);
        intent.putExtra("userModel", ((RBCHomeScreen) requireActivity()).userModel);
        intent.putExtra("refreshUser", refreshUser);
        intent.putExtra("totalImpactValue", totalImpactValue);
        intent.putExtra("netImpactValue", netImpactValue);
        startActivityForResult(intent, 128);

        refreshUser = false;
    }

    @Override
    public void onChartGestureStart(MotionEvent me, ChartTouchListener.ChartGesture lastPerformedGesture) {

    }

    @Override
    public void onChartGestureEnd(MotionEvent me, ChartTouchListener.ChartGesture lastPerformedGesture) {
        chart.highlightValues(null);
    }

    @Override
    public void onChartLongPressed(MotionEvent me) {

    }

    @Override
    public void onChartDoubleTapped(MotionEvent me) {

    }

    @Override
    public void onChartSingleTapped(MotionEvent me) {

    }

    @Override
    public void onChartFling(MotionEvent me1, MotionEvent me2, float velocityX, float velocityY) {

    }

    @Override
    public void onChartScale(MotionEvent me, float scaleX, float scaleY) {

    }

    @Override
    public void onChartTranslate(MotionEvent me, float dX, float dY) {

    }
}