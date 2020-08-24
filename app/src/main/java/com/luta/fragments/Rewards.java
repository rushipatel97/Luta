package com.luta.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.R;
import com.luta.activities.AccountActivityRewards;
import com.luta.adapters.AdapterRewardsAccount;

public class Rewards extends Fragment {
    private View view;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.activity_account_rewards, container, false);

        setIds();
        return view;

    }

    private void setIds(){
        RecyclerView recyclerView = view.findViewById(R.id.rewardsAccountActivityRecyclerView);
        AdapterRewardsAccount adapterRewardsAccount = new AdapterRewardsAccount(getContext());
        final LinearLayoutManager layoutManager = new  LinearLayoutManager(getContext());
        layoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapterRewardsAccount);

        recyclerView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });

    }
}

