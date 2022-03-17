package com.luta.activities;

import static com.luta.utils.Commons.airPostApi;
import static com.luta.utils.Commons.userId;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.adapters.AdapterLeaderboardUsers;
import com.luta.baseclass.BaseActivity;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.AirConditionAuditModel;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;

import java.util.ArrayList;

public class LeaderboardV1 extends BaseActivity implements ResponseInterface {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.leaderboard_v1);


        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> {
            finish();
        });

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        AdapterLeaderboardUsers adapterLeaderboardUsers = new AdapterLeaderboardUsers(this, new ArrayList<>());
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapterLeaderboardUsers);
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

    }
}