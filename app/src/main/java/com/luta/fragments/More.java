package com.luta.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.luta.R;
import com.luta.activities.AddCar;
import com.luta.activities.UpdateProfile;

public class More extends Fragment {
    private View view;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_more, container, false);

        setIds();
        return view;
    }

    private void setIds(){
        TextView updateProfileText = view.findViewById(R.id.updateProfileText);
        TextView addCarText = view.findViewById(R.id.addCarText);
        TextView privacyPolicyText = view.findViewById(R.id.privacyPolicyText);
        TextView termsAndCondiText = view.findViewById(R.id.termsAndCondiText);
        TextView faqsText = view.findViewById(R.id.faqsText);
        TextView contactUsText = view.findViewById(R.id.contactUsText);
        TextView logoutText = view.findViewById(R.id.logoutText);

        updateProfileText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), UpdateProfile.class);
                startActivity(intent);
            }
        });

        addCarText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), AddCar.class);
                intent.putExtra("updateCar",false);
                startActivity(intent);
            }
        });

        privacyPolicyText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });

        termsAndCondiText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });

        faqsText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });

        contactUsText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });

        logoutText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });

    }


    }

