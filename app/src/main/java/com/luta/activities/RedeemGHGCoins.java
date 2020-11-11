package com.luta.activities;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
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
import com.luta.models.UserModel;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;

import java.util.ArrayList;

import static com.luta.utils.Commons.UserPutApi;
import static com.luta.utils.Commons.UsergetApi;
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
        TextView termsAndCondiText = findViewById(R.id.termsAndCondiText);

        termsAndCondiText.setOnClickListener(view -> {
            Intent intent = new Intent(this, WebViewActivity.class);
            intent.putExtra("webview", 4);
            startActivity(intent);
        });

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
            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            getUserDetailsById(this, userId, UsergetApi);
        } else if (apiTag.equalsIgnoreCase(UsergetApi)) {
            UserModel userModel = UserModel.getUserModel(jsonElement);
            if (userModel != null) {
                userModel.air_mile_collector_number = LutaPreferences.getInstance().getPref().getString(Commons.air_mile_collector_number, "");
                updateUser(this, userModel, UserPutApi);
            }
        } else if (apiTag.equalsIgnoreCase(UserPutApi)) {
            showMessage("Redeemed");

            Intent intent = new Intent(RedeemGHGCoins.this, ThankYouScreen.class);
            intent.putExtra("isFromRedemption", true);
            startActivity(intent);
            finish();
        }
    }

    @Override
    public void redeem(RedemOptionModel redemOptionModel) {
        int coins = LutaPreferences.getInstance().getPref().getInt(Commons.coins, 0);

        if (coins < redemOptionModel.third_party_coins) {
            showMessage("You do not have enough coins");
            return;
        }
        showRedeemDialog(redemOptionModel);
    }


    public void showRedeemDialog(RedemOptionModel redemOptionModel) {
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.popup_rdeem);

        TextView redeemTextView = dialog.findViewById(R.id.redeemTextView);
        TextView cancelTextView = dialog.findViewById(R.id.cancelTextView);
        EditText kmsEditText = dialog.findViewById(R.id.kmsEditText);

        cancelTextView.setOnClickListener(view -> dialog.cancel());

        kmsEditText.setText(LutaPreferences.getInstance().getPref().getString(Commons.air_mile_collector_number, ""));

        redeemTextView.setOnClickListener(view -> {

            String kmsEditTextStr = kmsEditText.getText().toString().trim();
            if (kmsEditTextStr.equalsIgnoreCase("")) {
                showMessage("Please enter your airmiles collector number");
                return;
            }

            LutaPreferences.getInstance().getEditor().putString(Commons.air_mile_collector_number, kmsEditTextStr).apply();

            int coins = LutaPreferences.getInstance().getPref().getInt(Commons.coins, 0);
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
            redemRequestModel.air_mile_collector_number = kmsEditTextStr;
            addRedemRequest(this, redemRequestModel, redeemPosApi);

            dialog.cancel();
        });

        dialog.show();
    }
}