package com.luta.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.luta.R;
import com.luta.activities.ImpactMyActionsScreen;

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
        myactions.setOnClickListener(view -> {
            Intent intent = new Intent(getActivity(), ImpactMyActionsScreen.class);
            startActivity(intent);
        });
    }
}