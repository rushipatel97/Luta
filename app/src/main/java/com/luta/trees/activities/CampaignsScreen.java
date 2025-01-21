package com.luta.trees.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterCampaign;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.CampaignModel;

import java.util.ArrayList;

public class CampaignsScreen extends BaseActivity implements ResponseInterface {

    private RecyclerView recyclerView;
    private TextView noDataFound;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_campaigns);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        recyclerView = findViewById(R.id.recyclerView);
        noDataFound = findViewById(R.id.noDataFound);

        currentcampaign(this, "currentCampaign");
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("currentCampaign")) {

            ArrayList<CampaignModel> campaignModels = CampaignModel.getCampaigns(jsonElement);

            if (!campaignModels.isEmpty()) {
                noDataFound.setVisibility(View.GONE);
                recyclerView.setVisibility(View.VISIBLE);

                AdapterCampaign adapterCampaign = new AdapterCampaign(this, campaignModels);
                recyclerView.setLayoutManager(new LinearLayoutManager(this));
                recyclerView.setAdapter(adapterCampaign);
            } else {
                noDataFound.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);
            }


        }
    }
}