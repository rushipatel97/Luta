package com.luta.trees.activities;

import android.os.Bundle;
import android.widget.ImageView;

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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_campaigns);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        recyclerView = findViewById(R.id.recyclerView);

        currentcampaign(this, "currentCampaign");
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("currentCampaign")) {

            ArrayList<CampaignModel> campaignModels = CampaignModel.getCampaigns(jsonElement);

            AdapterCampaign adapterCampaign = new AdapterCampaign(this, campaignModels);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapterCampaign);
        }
    }
}