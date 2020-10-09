package com.luta.fragments;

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
import com.luta.activities.AccountActivityRewards;
import com.luta.activities.AddCar;
import com.luta.activities.EquivalentTreesPlanted;
import com.luta.activities.RedeemGHGCoins;
import com.luta.activities.UploadProofOfPurchase;
import com.luta.activities.WebViewActivity;
import com.luta.models.AirConditionAuditModel;
import com.luta.models.FurnaceAuditModel;
import com.luta.models.NrCanAutoMobileAuditModel;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;

import java.util.ArrayList;

public class Rewards extends Fragment {

    private View view;
    private TextView rewardsTotalAmount;
    private ArrayList<Integer> strings = new ArrayList<>();
    private ArrayList<String> stringsNames = new ArrayList<>();
    private FurnaceAuditModel furnaceAuditModel;
    private NrCanAutoMobileAuditModel nrCanAutoMobileAuditModel;
    private AirConditionAuditModel airConditionAuditModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_rewards, container, false);

        setIds();
        return view;
    }

    private void setIds() {
        RelativeLayout furnaceView = view.findViewById(R.id.furnaceView);
        RelativeLayout centralAcView = view.findViewById(R.id.centralAcView);
        RelativeLayout automobileView = view.findViewById(R.id.automobileView);
        TextView treePlantedTrackerButton = view.findViewById(R.id.treePlantedTrackerButton);
        TextView redeemButton = view.findViewById(R.id.redeemButton);
        TextView accountActivityButton = view.findViewById(R.id.accountActivityButton);
        TextView termsAndCondiText = view.findViewById(R.id.termsAndCondiText);
        rewardsTotalAmount = view.findViewById(R.id.rewardsTotalAmount);

        furnaceView.setOnClickListener(view -> {
            if (this.furnaceAuditModel != null && this.furnaceAuditModel.status.equalsIgnoreCase("0")){
                Intent intent = new Intent(getActivity(), UploadProofOfPurchase.class);
                intent.putExtra("furnaceAuditModel", furnaceAuditModel);
                intent.putExtra("isFurnace", true);
                startActivity(intent);
            }
        });

        centralAcView.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), UploadProofOfPurchase.class);
            startActivity(intent);
        });

        automobileView.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), AddCar.class);
            intent.putExtra("isFromRewards", true);
            startActivity(intent);
        });

        treePlantedTrackerButton.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), EquivalentTreesPlanted.class);
            intent.putExtra("strings", strings);
            intent.putExtra("stringsNames", stringsNames);
            startActivity(intent);
        });

        redeemButton.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), RedeemGHGCoins.class);
            startActivity(intent);
        });

        accountActivityButton.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), AccountActivityRewards.class);
            startActivity(intent);
        });

        termsAndCondiText.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), WebViewActivity.class);
            intent.putExtra("webview", 4);
            startActivity(intent);
        });
    }

    public void setView(FurnaceAuditModel furnaceAuditModel, AirConditionAuditModel airConditionAuditModel,
                        NrCanAutoMobileAuditModel nrCanAutoMobileAuditModel) {

        this.airConditionAuditModel = airConditionAuditModel;
        this.furnaceAuditModel = furnaceAuditModel;
        this.nrCanAutoMobileAuditModel = nrCanAutoMobileAuditModel;

        if (furnaceAuditModel != null) {
            if (furnaceAuditModel.furnaceAuditReportModel.equivalent_to_number_of_trees > 0) {
                strings.add(furnaceAuditModel.furnaceAuditReportModel.equivalent_to_number_of_trees);
                stringsNames.add("Furance\nAudit");
            }
        }

        if (airConditionAuditModel != null) {
            if (airConditionAuditModel.acAuditReportModel.equivalent_to_number_of_trees > 0) {
                strings.add(airConditionAuditModel.acAuditReportModel.equivalent_to_number_of_trees);
                stringsNames.add("AC\nAudit");
            }
        }

        if (nrCanAutoMobileAuditModel != null) {
            if (nrCanAutoMobileAuditModel.equivalent_trees_planted > 0) {
                strings.add(nrCanAutoMobileAuditModel.equivalent_trees_planted);
                stringsNames.add("Automobile\nAudit");
            }
        }
    }

    @Override
    public void setMenuVisibility(boolean menuVisible) {
        super.setMenuVisibility(menuVisible);

        if (menuVisible && isVisible()) {
            int coins = LutaPreferences.getInstance().getPref().getInt(Commons.coins, 0);
            if (rewardsTotalAmount != null) {
                rewardsTotalAmount.setText(String.valueOf(coins));
            }
        }
    }
}

