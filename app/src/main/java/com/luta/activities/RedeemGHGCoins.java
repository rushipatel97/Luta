package com.luta.activities;

import android.os.Bundle;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.View;
import android.widget.LinearLayout;

import com.luta.R;
import com.luta.adapters.AdapterRedeemGHGCoins;

public class RedeemGHGCoins extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_redeem_g_h_g_coins);
        setIds();

    }

    private void setIds(){
        RecyclerView recyclerView = findViewById(R.id.redeemGHGCoinsRecyclerView);
        AdapterRedeemGHGCoins adapterRedeemGHGCoins = new AdapterRedeemGHGCoins(RedeemGHGCoins.this);
        final LinearLayoutManager layoutManager = new  LinearLayoutManager(RedeemGHGCoins.this);
        layoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapterRedeemGHGCoins);

    }
}