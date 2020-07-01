package com.luta.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import com.luta.R;
import com.luta.adapters.AdapterRedeemGHGCoins;
import com.luta.adapters.AdapterRewardsAccount;

public class AccountActivityRewards extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_account_rewards);
        setIds();

    }

    private void setIds(){
        RecyclerView recyclerView = findViewById(R.id.rewardsAccountActivityRecyclerView);
        AdapterRewardsAccount adapterRewardsAccount = new AdapterRewardsAccount(AccountActivityRewards.this);
        final LinearLayoutManager layoutManager = new  LinearLayoutManager(AccountActivityRewards.this);
        layoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapterRewardsAccount);

    }
}