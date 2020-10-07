package com.luta.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.R;
import com.luta.activities.BottomNavigation;
import com.luta.adapters.AdapterAccountActivity;
import com.luta.adapters.AdapterDailyGHGChallenge;

public class Challenge extends Fragment {
    private View view;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_challenge, container, false);

        setId();

        return view;
    }

    private void setId() {
        TextView addDataButton = view.findViewById(R.id.addDataButton);
        RecyclerView recyclerView = view.findViewById(R.id.ghgChallengeRecyclerView);

        AdapterDailyGHGChallenge adapterDailyGHGChallenge = new AdapterDailyGHGChallenge(getActivity());
        final LinearLayoutManager layoutManager = new  LinearLayoutManager(getActivity());
        layoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapterDailyGHGChallenge);

        addDataButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (getActivity() instanceof BottomNavigation) {
                    ((BottomNavigation) getActivity()).showDialog(getActivity());
                }
            }
        });
    }
}

