package com.luta.fragments;

import static com.luta.utils.Commons.round;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.luta.R;
import com.luta.activities.DailyGHGAutomated;
import com.luta.activities.LeaderboardV1;
import com.luta.activities.RBCHomeScreen;
import com.luta.activities.WebViewActivity;
import com.luta.models.AirConditionAuditModel;
import com.luta.models.AverageEngagementModel;
import com.luta.models.FlightModel;
import com.luta.models.FoodModel;
import com.luta.models.FurnaceAuditModel;
import com.luta.models.YeartodateModel;

import java.util.ArrayList;

public class HomeV1 extends Fragment {

    private View view;
    private YeartodateModel yeartodateModel;
    private AverageEngagementModel averageEngagementModel;
    private FurnaceAuditModel furnaceAuditModel;
    private AirConditionAuditModel airConditionAuditModel;
    private FoodModel foodModel;
    private FlightModel flightModel;
    private TextView valueTextView;
    private TextView valueTextView1;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_home_v1, container, false);

        setIds();

        return view;
    }

    private void setIds() {

        RelativeLayout rel1 = view.findViewById(R.id.rel1);
        RelativeLayout rel2 = view.findViewById(R.id.rel2);
        RelativeLayout rel3 = view.findViewById(R.id.rel3);
        valueTextView = view.findViewById(R.id.totalImpactTextView);
        valueTextView1 = view.findViewById(R.id.netImpactTextView);

        RelativeLayout rell1 = view.findViewById(R.id.rell1);
        RelativeLayout rell2 = view.findViewById(R.id.rell2);

        rell1.setOnClickListener(view -> {
            ((RBCHomeScreen) requireActivity()).showDialogForPopUp();
        });

        rell2.setOnClickListener(view -> {
            ((RBCHomeScreen) requireActivity()).showReducedDialogForPopUp();
        });

        rel1.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), DailyGHGAutomated.class);
            startActivity(intent);
        });

        rel2.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), WebViewActivity.class);
            intent.putExtra("webview", 21);
            startActivity(intent);
        });

        rel3.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), LeaderboardV1.class);
            startActivity(intent);
        });

    }

    public void setData(ArrayList<YeartodateModel> yeartodateModels) {
        if (yeartodateModels.size() > 0) {
            yeartodateModel = yeartodateModels.get(0);
        }
        setData();
    }

    public void setFurnace(FurnaceAuditModel furnaceAuditModel) {
        this.furnaceAuditModel = furnaceAuditModel;
        setData();
    }

    public void setAc(AirConditionAuditModel airConditionAuditModel) {
        this.airConditionAuditModel = airConditionAuditModel;
        setData();
    }

    public void setdaily(AverageEngagementModel averageEngagementModel) {
        this.averageEngagementModel = averageEngagementModel;
        setData();
    }

    public void setVisibilityForFoodFLight(boolean isFood, long createTimeStamp, FoodModel foodModel, FlightModel flightModel) {
        if (isFood) {
            this.foodModel = foodModel;
        } else {
            this.flightModel = flightModel;
        }
        setData();
    }

    private void setData() {
        double valueEstimatedGhgFurnace = 0;
        if (furnaceAuditModel != null) {
            valueEstimatedGhgFurnace = furnaceAuditModel.annual_ghg_emmision.equalsIgnoreCase("") ? 0 : Double.parseDouble(furnaceAuditModel.annual_ghg_emmision);
        }

        double valueEstimatedGhgAC = 0;
        if (airConditionAuditModel != null) {
            valueEstimatedGhgAC = airConditionAuditModel.annual_ghg_emmision.equalsIgnoreCase("") ? 0 : Double.parseDouble(airConditionAuditModel.annual_ghg_emmision);
        }

        double averageValue = 0;
        if (averageEngagementModel != null) {
            averageValue = averageEngagementModel.co2consumption.equalsIgnoreCase("") ? 0 : Double.parseDouble(averageEngagementModel.co2consumption);
        }

        double foodValue = 0;
        if (foodModel != null) {
            foodValue = foodModel.ghg_emission.equalsIgnoreCase("") ? 0 : Double.parseDouble(foodModel.ghg_emission);
        }

        double flightValue = 0;
        if (flightModel != null) {
            flightValue = flightModel.ghg_emission.equalsIgnoreCase("") ? 0 : Double.parseDouble(flightModel.ghg_emission);
        }

        //double totalImpact = valueEstimatedGhgFurnace + valueEstimatedGhgAC + averageValue + foodValue + flightValue;

        double totalImpact = getNetImpact();

        double acSavings = 0;
        double furnaceSavings = 0;
        double treeSavings = 0;

        if (yeartodateModel != null) {
            if (!yeartodateModel.ac_saving.equalsIgnoreCase("")) {
                acSavings = Double.parseDouble(yeartodateModel.ac_saving);
            }

            if (!yeartodateModel.furnace_saving.equalsIgnoreCase("")) {
                furnaceSavings = Double.parseDouble(yeartodateModel.furnace_saving);
            }


            if (!yeartodateModel.tree_saving.equalsIgnoreCase("")) {
                treeSavings = Double.parseDouble(yeartodateModel.tree_saving);
            }
        }

        double impactReduced = acSavings + furnaceSavings + treeSavings;

        valueTextView.setText(round(totalImpact, 2) + getActivity().getString(R.string.kg));
        valueTextView1.setText(round(impactReduced, 2) + getActivity().getString(R.string.kg));
    }

    private Double getNetImpact() {
        if (yeartodateModel != null) {
            double acSavings = 0;
            double furnaceSavings = 0;
            double treeSavings = 0;
            double foodSavings = 0;
            double flightSavings = 0;

            if (!yeartodateModel.ac_co2_consumption.equalsIgnoreCase("")) {
                acSavings = Double.parseDouble(yeartodateModel.ac_co2_consumption);
            }

            if (!yeartodateModel.furance_co2_consumption.equalsIgnoreCase("")) {
                furnaceSavings = Double.parseDouble(yeartodateModel.furance_co2_consumption);
            }

            if (!yeartodateModel.daily_average_communte_co2_consumption.equalsIgnoreCase("")) {
                treeSavings = Double.parseDouble(yeartodateModel.daily_average_communte_co2_consumption);
            }

            if (!yeartodateModel.food_co2_consumption.equalsIgnoreCase("")) {
                foodSavings = Double.parseDouble(yeartodateModel.food_co2_consumption);
            }

            if (!yeartodateModel.air_travel_co2_consumption.equalsIgnoreCase("")) {
                flightSavings = Double.parseDouble(yeartodateModel.air_travel_co2_consumption);
            }

            return acSavings + furnaceSavings + treeSavings + foodSavings + flightSavings;
        }
        return 0.0;
    }
}