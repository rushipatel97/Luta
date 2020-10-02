package com.luta.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.luta.R;
import com.luta.activities.BottomNavigation;
import com.luta.activities.CentralAcAudit;
import com.luta.activities.FurnaceAddress;
import com.luta.activities.SelectYourCar;

public class Home extends Fragment {
    private View view;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_home, container, false);

        setIds();

        return view;
    }

    private void setIds(){
        RelativeLayout furnaceView = view.findViewById(R.id.furnaceView);
        RelativeLayout centralAcView = view.findViewById(R.id.centralAcView);
        RelativeLayout automobileView = view.findViewById(R.id.automobileView);
        RelativeLayout dailyGHGView = view.findViewById(R.id.dailyGHGView);
        RelativeLayout viewGHGCoinsView = view.findViewById(R.id.viewGHGCoinsView);

        furnaceView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), FurnaceAddress.class);
                startActivity(intent);
            }
        });

        centralAcView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), CentralAcAudit.class);
                startActivity(intent);
            }
        });

        automobileView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), SelectYourCar.class);
                startActivity(intent);
            }
        });

        dailyGHGView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (getActivity() instanceof BottomNavigation) {
                    ((BottomNavigation) getActivity()).setTab(2);
                    ((BottomNavigation) getActivity()).setTitleTextAndIcons(2);
                }
            }
        });

        viewGHGCoinsView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (getActivity() instanceof BottomNavigation) {
                    ((BottomNavigation) getActivity()).setTab(3);
                    ((BottomNavigation) getActivity()).setTitleTextAndIcons(3);
                }
            }
        });

    }


    }

