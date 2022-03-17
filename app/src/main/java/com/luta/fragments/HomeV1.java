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
import com.luta.activities.DailyGHGAutomated;
import com.luta.activities.LeaderboardV1;
import com.luta.activities.WebViewActivity;

public class HomeV1 extends Fragment {

    private View view;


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
}