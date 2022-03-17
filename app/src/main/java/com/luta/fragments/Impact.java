package com.luta.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.luta.R;
import com.luta.activities.EnergyReport;
import com.luta.activities.ImpactMyActionsScreen;
import com.luta.activities.RBCHomeScreen;

public class Impact extends Fragment {

    private View view;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_impact_v1, container, false);

        setIds();

        return view;
    }

    private void setIds() {
        ImageView myactions = view.findViewById(R.id.myactions);
        RelativeLayout rel1 = view.findViewById(R.id.rel1);
        RelativeLayout rel2 = view.findViewById(R.id.rel2);

        rel2.setOnClickListener(view -> {
            if (getActivity() instanceof RBCHomeScreen) {
                if (((RBCHomeScreen) getActivity()).airConditionAuditModel != null) {
                    Intent intent = new Intent(getActivity(), EnergyReport.class);
                    intent.putExtra("isFuranceAdded", false);
                    intent.putExtra("isAirConditionAdded", true);
                    intent.putExtra("airConditionAuditModel", ((RBCHomeScreen) getActivity()).airConditionAuditModel);
                    intent.putExtra("acaudit", true);
                    startActivity(intent);
                }
            }
        });

        rel1.setOnClickListener(view -> {
            if (getActivity() instanceof RBCHomeScreen) {
                if (((RBCHomeScreen) getActivity()).furnaceAuditModel != null) {
                    Intent intent = new Intent(getActivity(), EnergyReport.class);
                    intent.putExtra("isFuranceAdded", true);
                    intent.putExtra("isAirConditionAdded", false);
                    intent.putExtra("furnaceAuditModel", ((RBCHomeScreen) getActivity()).furnaceAuditModel);
                    intent.putExtra("furanceshow", true);
                    startActivity(intent);
                }
            }
        });


        myactions.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), ImpactMyActionsScreen.class);
            startActivity(intent);
        });
    }
}