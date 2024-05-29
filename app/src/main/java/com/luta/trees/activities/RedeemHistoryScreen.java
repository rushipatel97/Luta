package com.luta.trees.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterRedeemHistory;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.RedemHistoryModel;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class RedeemHistoryScreen extends BaseActivity implements ResponseInterface {
    private RecyclerView redeemHistoryRv;
    private TextView noDataFound;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_redeem_history_screen);
        init();
        getRedemHistory(this, Commons.redeemHistory);

    }

    private void init() {
        ImageView backIcon = findViewById(R.id.backIcon);
        redeemHistoryRv = findViewById(R.id.redeemHistoryRv);
        noDataFound = findViewById(R.id.noDataFound);
        backIcon.setOnClickListener(v -> {
            finish();
        });
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(Commons.redeemHistory)) {
            ArrayList<RedemHistoryModel> redemHistoryModelList = RedemHistoryModel.redemOptionModels(jsonElement);
            if (!redemHistoryModelList.isEmpty()) {
                noDataFound.setVisibility(View.GONE);
                AdapterRedeemHistory adapterRedeemHistory = new AdapterRedeemHistory(this, redemHistoryModelList);
                redeemHistoryRv.setLayoutManager(new LinearLayoutManager(this));
                redeemHistoryRv.setAdapter(adapterRedeemHistory);
            } else {
                noDataFound.setVisibility(View.VISIBLE);
            }

        }
    }
}