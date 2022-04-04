package com.luta.carbon.calculator.fragments;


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

import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.activities.DailyGHGAutomated;
import com.luta.carbon.calculator.activities.LeaderboardV1;
import com.luta.carbon.calculator.activities.RBCHomeScreen;
import com.luta.carbon.calculator.activities.WebViewActivity;
import com.luta.carbon.calculator.models.UserModel;
import com.luta.carbon.calculator.models.YeartodateModel;

import java.util.ArrayList;

public class HomeV1 extends Fragment {

    private View view;
    private YeartodateModel yeartodateModel;
    private TextView valueTextView;
    private TextView valueTextView1;
    private UserModel userModel;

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

        rell1.setOnClickListener(view -> ((RBCHomeScreen) requireActivity()).showDialogForPopUp());

        rell2.setOnClickListener(view -> ((RBCHomeScreen) requireActivity()).showReducedDialogForPopUp());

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
            intent.putExtra("userModel", userModel);
            startActivity(intent);
        });

    }

    public void setData(ArrayList<YeartodateModel> yeartodateModels, UserModel userModel) {
        if (yeartodateModels.size() > 0) {
            yeartodateModel = yeartodateModels.get(0);
        }
        if (userModel != null) {
            this.userModel = userModel;
        }
        setData();
    }

    public void setData(YeartodateModel yeartodateModel, UserModel userModel) {
        if (yeartodateModel != null) {
            this.yeartodateModel = yeartodateModel;
        }
        if (userModel != null) {
            this.userModel = userModel;
        }
        setData();
    }

    private void setData() {
        double totalImpact = getNetImpact();

        double acSavings = 0;
        double furnaceSavings = 0;
        double treeSavings = 0;

        if (yeartodateModel != null) {
            /*if (!yeartodateModel.ac_saving.equalsIgnoreCase("")) {
                acSavings = Double.parseDouble(yeartodateModel.ac_saving);
            }

            if (!yeartodateModel.furnace_saving.equalsIgnoreCase("")) {
                furnaceSavings = Double.parseDouble(yeartodateModel.furnace_saving);
            }*/

            if (!yeartodateModel.tree_saving.equalsIgnoreCase("")) {
                treeSavings = Double.parseDouble(yeartodateModel.tree_saving);
            }
        }

        double impactReduced = acSavings + furnaceSavings + treeSavings;

        valueTextView.setText((int) Math.ceil((totalImpact)) + getActivity().getString(R.string.kg));
        valueTextView1.setText((int) Math.ceil(impactReduced) + getActivity().getString(R.string.kg));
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
}