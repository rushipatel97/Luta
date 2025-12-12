package com.luta.trees.fragments;


import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.luta.trees.R;
import com.luta.trees.activities.CampaignsScreen;
import com.luta.trees.activities.ChallengesScreen;
import com.luta.trees.activities.CommunityLeaderboard;
import com.luta.trees.activities.ContestsScreen;
import com.luta.trees.activities.DailyGHGAutomated;
import com.luta.trees.activities.DonationsScreen;
import com.luta.trees.activities.EcoChampionPointsScreen;
import com.luta.trees.activities.LeaderboardV1;
import com.luta.trees.activities.WebViewActivity;
import com.luta.trees.models.UserModel;
import com.luta.trees.models.YeartodateModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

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
        RelativeLayout rel222 = view.findViewById(R.id.rel222);
        RelativeLayout rel22 = view.findViewById(R.id.rel22);
        RelativeLayout rel2 = view.findViewById(R.id.rel2);
        RelativeLayout rel3 = view.findViewById(R.id.rel3);
        RelativeLayout rel4 = view.findViewById(R.id.rel4);
        RelativeLayout rel111 = view.findViewById(R.id.rel111);
        RelativeLayout rel5 = view.findViewById(R.id.rel5);
        RelativeLayout rel6 = view.findViewById(R.id.rel6);
        RelativeLayout relEcoChampionPoints = view.findViewById(R.id.relEcoChampionPoints);
        RelativeLayout mainHomeScreen = view.findViewById(R.id.mainHomeScreen);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(requireActivity());
                rel1.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
                rel5.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
                rel111.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
                relEcoChampionPoints.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
                rel222.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
                rel6.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
                rel22.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
                rel2.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
                rel3.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
                rel4.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));

            }
        }
        mainHomeScreen.setVisibility(View.VISIBLE);
        if (Commons.isRogersEnable() || Commons.isLutaDemoEnable()) {
            rel3.setVisibility(View.GONE);
            rel6.setVisibility(View.VISIBLE);
            rel6.setOnClickListener(v -> {
                Intent intent = new Intent(getActivity(), ChallengesScreen.class);
                startActivity(intent);
            });
        }
        if (Commons.isLutaDemoEnable()) {
            rel3.setVisibility(View.GONE);
            rel6.setVisibility(View.VISIBLE);
            rel6.setOnClickListener(v -> {
                Intent intent = new Intent(getActivity(), ChallengesScreen.class);
                startActivity(intent);
            });
        }

        rel1.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), DailyGHGAutomated.class);
            startActivity(intent);
        });

        rel22.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), CampaignsScreen.class);
            startActivity(intent);
        });

        if (Commons.isRogersEnable() || Commons.isLutaDemoEnable()) {
            rel222.setVisibility(View.GONE);
        }
        if (Commons.isLutaDemoEnable()) {
            rel222.setVisibility(View.GONE);
        }

        rel222.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), DonationsScreen.class);
            getActivity().startActivityForResult(intent, 127);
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

        rel4.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), CommunityLeaderboard.class);
            intent.putExtra("userModel", userModel);
            startActivity(intent);
        });

        rel111.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), ContestsScreen.class);
            startActivity(intent);
        });

        relEcoChampionPoints.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), EcoChampionPointsScreen.class);
            getActivity().startActivityForResult(intent, 114);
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
        /*double totalImpact = getNetImpact();

        double acSavings = 0;
        double furnaceSavings = 0;
        double treeSavings = 0;

        if (yeartodateModel != null) {
            *//*if (!yeartodateModel.ac_saving.equalsIgnoreCase("")) {
                acSavings = Double.parseDouble(yeartodateModel.ac_saving);
            }

            if (!yeartodateModel.furnace_saving.equalsIgnoreCase("")) {
                furnaceSavings = Double.parseDouble(yeartodateModel.furnace_saving);
            }*//*

            if (!yeartodateModel.tree_saving.equalsIgnoreCase("")) {
                treeSavings = Double.parseDouble(yeartodateModel.tree_saving);
            }
        }

        double impactReduced = acSavings + furnaceSavings + treeSavings;

        valueTextView.setText((int) Math.ceil((totalImpact)) + getActivity().getString(R.string.kg));
        valueTextView1.setText((int) Math.ceil(impactReduced) + getActivity().getString(R.string.kg));*/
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