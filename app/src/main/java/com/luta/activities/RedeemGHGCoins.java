package com.luta.activities;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.adapters.AdapterRedeem;
import com.luta.baseclass.BaseActivity;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.RedemOptionModel;
import com.luta.models.RedemRequestModel;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;

import java.util.ArrayList;

import static com.luta.utils.Commons.redeemPosApi;

public class RedeemGHGCoins extends BaseActivity implements ResponseInterface, AdapterRedeem.RedeemCoins {

    private RecyclerView recyclerView;
    private TextView rewardsTotalAmount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_redeem_g_h_g_coins);
        setIds();
    }

    private void setIds() {
        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        recyclerView = findViewById(R.id.recyclerView);

        int coins = LutaPreferences.getInstance().getPref().getInt(Commons.coins, 0);

        rewardsTotalAmount = findViewById(R.id.rewardsTotalAmount);
        rewardsTotalAmount.setText(String.valueOf(coins));
        getRedemOption(this, Commons.redeemApi);
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(Commons.redeemApi)) {
            ArrayList<RedemOptionModel> redemOptionModels = RedemOptionModel.redemOptionModels(jsonElement);

            AdapterRedeem adapterRedeem = new AdapterRedeem(this, redemOptionModels);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapterRedeem);
        } else if (apiTag.equalsIgnoreCase(redeemPosApi)) {
            showMessage("Redeemed");
        }
    }

    @Override
    public void redeem(RedemOptionModel redemOptionModel) {
        int coins = LutaPreferences.getInstance().getPref().getInt(Commons.coins, 0);

        if (coins < redemOptionModel.third_party_coins) {
            showMessage("You do not have enough coins");
            return;
        }
        coins = coins - redemOptionModel.third_party_coins;
        LutaPreferences.getInstance().getEditor().putInt(Commons.coins, coins).apply();
        rewardsTotalAmount.setText(String.valueOf(coins));

        RedemRequestModel redemRequestModel = new RedemRequestModel();
        redemRequestModel.fk_user_id = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        redemRequestModel.transaction_type = "1";
        redemRequestModel.rewards_type = "1";
        redemRequestModel.ghg_coins = redemOptionModel.ghg_coins;
        redemRequestModel.third_party_coins = redemOptionModel.third_party_coins;
        redemRequestModel.redem_type = "0";
        redemRequestModel.air_mile_collector_number = String.valueOf(redemOptionModel.id);
        addRedemRequest(this, redemRequestModel, redeemPosApi);
    }
}