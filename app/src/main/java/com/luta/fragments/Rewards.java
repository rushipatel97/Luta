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

public class Rewards extends Fragment {
    private View view;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_rewards, container, false);

        setIds();
        return view;

    }

    private void setIds(){

        RelativeLayout furnaceView = view.findViewById(R.id.furnaceView);
        RelativeLayout centralAcView = view.findViewById(R.id.centralAcView);
        RelativeLayout automobileView = view.findViewById(R.id.automobileView);
        TextView treePlantedTrackerButton = view.findViewById(R.id.treePlantedTrackerButton);
        TextView redeemButton = view.findViewById(R.id.redeemButton);
        TextView accountActivityButton = view.findViewById(R.id.accountActivityButton);
        TextView termsAndCondiText = view.findViewById(R.id.termsAndCondiText);

        furnaceView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), UploadProofOfPurchase.class);
                startActivity(intent);
            }
        });

        centralAcView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), UploadProofOfPurchase.class);
                startActivity(intent);
            }
        });

        automobileView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), AddCar.class);
                startActivity(intent);
            }
        });

        treePlantedTrackerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), EquivalentTreesPlanted.class);
                startActivity(intent);
            }
        });

        redeemButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), RedeemGHGCoins.class);
                startActivity(intent);
            }
        });

        accountActivityButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), AccountActivityRewards.class);
                startActivity(intent);
            }
        });

        termsAndCondiText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), WebViewActivity.class);
                intent.putExtra("webview",4);
                startActivity(intent);
            }
        });
    }
}

