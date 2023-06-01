package com.luta.trees.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterCampaign;
import com.luta.trees.adapters.AdapterDonations;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.CampaignModel;
import com.luta.trees.models.DonationsModel;

import java.util.ArrayList;

public class DonationsScreen extends BaseActivity implements ResponseInterface {

    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donations);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        recyclerView = findViewById(R.id.recyclerView);
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getAllDonationOptions")) {

            ArrayList<DonationsModel> donations = DonationsModel.getDonations(jsonElement);

            AdapterDonations adapterCampaign = new AdapterDonations(this, donations);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapterCampaign);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        getAllDonationOptions(this, "getAllDonationOptions");
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 121 && resultCode ==RESULT_OK) {
            setResult(RESULT_OK);
            finish();
        }
    }
}