package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.UserPutApi;
import static com.luta.trees.utils.Commons.UsergetApi;
import static com.luta.trees.utils.Commons.isLutaDemoEnable;
import static com.luta.trees.utils.Commons.redeemEcoChampPosApi;
import static com.luta.trees.utils.Commons.redeemPosApi;
import static com.luta.trees.utils.Commons.showSnackbar;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterEcoChampionRedeem;
import com.luta.trees.adapters.AdapterRedeem;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.RedemEcoChampRequestModel;
import com.luta.trees.models.RedemOptionModel;
import com.luta.trees.models.RedemRequestModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;

public class RedeemGHGCoins extends BaseActivity implements ResponseInterface, AdapterRedeem.RedeemCoins, AdapterEcoChampionRedeem.RedeemEcoChampionCoins {

    private RecyclerView recyclerView;
    private TextView rewardsTotalAmount;
    private TextView planted;
    private TextView titleTv;
    private int numberOfTrees = 0;
    private boolean isRedeemTrees = false;
    private boolean isFirst = false;
    private RelativeLayout greenRelativeLayout;
    private RelativeLayout rewardsRelativeLayout;
    private ImageView treeImage;
    private boolean isFromEcoChampion = false;
    private boolean isFromPlantTrees = false;
    private int totalPoints = 0;
    private String typeOfRedemption = "";
    private ArrayList<RedemOptionModel> redemEcoChampModels = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_redeem_g_h_g_coins);
        setIds();
    }

    private void setIds() {
        ImageView backIcon = findViewById(R.id.backIcon);
        planted = findViewById(R.id.planted);
        titleTv = findViewById(R.id.titleTv);
        treeImage = findViewById(R.id.treeImage);
        backIcon.setOnClickListener(view -> finish());

        greenRelativeLayout = findViewById(R.id.greenRelativeLayout);
        rewardsRelativeLayout = findViewById(R.id.rewardsRelativeLayout);
        recyclerView = findViewById(R.id.recyclerView);
        TextView termsAndCondiText = findViewById(R.id.termsAndCondiText);
        isFromEcoChampion = getIntent().getBooleanExtra("isFromEcoChampion", false);
        isFromPlantTrees = getIntent().getBooleanExtra("isFromPlantTrees", false);

        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        if (userId == 0) {
            greenRelativeLayout.setVisibility(View.GONE);
            rewardsRelativeLayout.setVisibility(View.GONE);
        }
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                greenRelativeLayout.setBackgroundColor(backgroundColor);
            }
        }

        termsAndCondiText.setOnClickListener(view -> {
            if (!isFromEcoChampion) {
                Intent intent = new Intent(this, WebViewActivity.class);
                intent.putExtra("webview", 4);
                startActivity(intent);
            }

        });

        int coins = LutaPreferences.getInstance().getPref().getInt(Commons.coins, 0);


        rewardsTotalAmount = findViewById(R.id.rewardsTotalAmount);
        if (isFromEcoChampion) {
            if (isLutaDemoEnable()) {
                planted.setText(getResources().getString(R.string.str_csr_champion_points));
                titleTv.setText(getResources().getString(R.string.str_redeem_csr_champ_point));

            } else {
                planted.setText(getResources().getString(R.string.str_eco_champion_points));
                titleTv.setText(getResources().getString(R.string.str_redeem_eco_champ_point));

            }
            getUserDetailsById(this, userId, "getProfile");
            treeImage.setImageDrawable(getResources().getDrawable(R.drawable.eco_champ_points_ic));

            int goldenColor = Color.parseColor("#FFD700");
            treeImage.setColorFilter(goldenColor);
            termsAndCondiText.setVisibility(View.GONE);
        } else {
            rewardsTotalAmount.setText(String.valueOf(coins));
            getRedemOption(this, Commons.redeemApi);
            titleTv.setText(getResources().getString(R.string.redeem_ghg_coins));
        }


    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(Commons.redeemApi)) {
            ArrayList<RedemOptionModel> redemOptionModels = RedemOptionModel.redemOptionModels(jsonElement);

            AdapterRedeem adapterRedeem = new AdapterRedeem(this, redemOptionModels);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapterRedeem);
        } else if (apiTag.equalsIgnoreCase(Commons.redeemEcoChampApi)) {
            ArrayList<RedemOptionModel> redemOptionModels = RedemOptionModel.redemOptionModels(jsonElement);
            redemEcoChampModels.clear();
            redemEcoChampModels.addAll(redemOptionModels);

            AdapterEcoChampionRedeem adapterRedeem = new AdapterEcoChampionRedeem(this, redemEcoChampModels, isFromPlantTrees);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapterRedeem);
        } else if (apiTag.equalsIgnoreCase(redeemPosApi)) {
            if (isRedeemTrees) {
                Intent intent = new Intent(RedeemGHGCoins.this, ThankYouScreen.class);
                intent.putExtra("isFromRedemption", true);
                intent.putExtra("isRedeemTrees", isRedeemTrees);
                intent.putExtra("numberOfTrees", numberOfTrees);
                startActivity(intent);
                finish();
            } else {
                int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
                getUserDetailsById(this, userId, UsergetApi);
            }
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
            intent.putExtra("isRedeemTrees", isRedeemTrees);
            intent.putExtra("numberOfTrees", numberOfTrees);
            startActivity(intent);
            finish();
        } else if (apiTag.equalsIgnoreCase(redeemEcoChampPosApi)) {
           /* Intent intent = new Intent(RedeemGHGCoins.this, ThankYouScreen.class);
            intent.putExtra("isFromEcoChampRedemption", true);
            startActivity(intent);
            finish();*/
            if (typeOfRedemption.equals("1")) {
                RedemEcoChampRequestModel redemEcoChampRequestModel = RedemEcoChampRequestModel.redemOptionModel(jsonElement);
                for (RedemOptionModel model : redemEcoChampModels) {
                    if (model.type.equalsIgnoreCase("1") && model.id == redemEcoChampRequestModel.fk_redem_id) {
                        model.didYouParticipateInDraw = 1;
                    }
                }
                recyclerView.getAdapter().notifyDataSetChanged();

                showSnackbar(this, getResources().getString(R.string.str_redeem_success_msg_for_draw), true);
            } else {
                if (typeOfRedemption.equals("2")) {
                    showMessage(getResources().getString(R.string.str_redeem_success_msg));
                    setResult(RESULT_OK);
                    finish();
                } else {
                    showSnackbar(this, getResources().getString(R.string.str_redeem_success_msg), true);
                }
            }

        } else if (apiTag.equalsIgnoreCase("getProfile")) {
            UserModel userModel = UserModel.getUserModel(jsonElement);
            if (userModel != null) {
                totalPoints = userModel.total_score;
                NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
                String formattedTotalScore = numberFormat.format(userModel.total_score);
                rewardsTotalAmount.setText(formattedTotalScore);
                getRedemOption(this, Commons.redeemEcoChampApi);
            }
        }
    }

    @Override
    public void redeem(RedemOptionModel redemOptionModel) {
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        if (userId == 0) {
            showSnackbar(RedeemGHGCoins.this, getString(R.string.login_first_te), false);
            return;
        }
        /*int coins = LutaPreferences.getInstance().getPref().getInt(Commons.coins, 0);
        if (coins < redemOptionModel.third_party_coins) {
            showMessage("You do not have enough coins");
            return;
        }*/

        if (redemOptionModel.type.equalsIgnoreCase("0")) {
            showRedeemDialog(redemOptionModel);
        } else {
            isRedeemTrees = true;
            showOneTreePlantedDialog(redemOptionModel);
        }
    }

    public void showRedeemDialog(RedemOptionModel redemOptionModel) {
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.popup_rdeem);

        TextView redeemTextView = dialog.findViewById(R.id.redeemTextView);
        TextView cancelTextView = dialog.findViewById(R.id.cancelTextView);
        EditText kmsEditText = dialog.findViewById(R.id.kmsEditText);
        ImageView plusImageView = dialog.findViewById(R.id.plusImageView);
        ImageView minusImageView = dialog.findViewById(R.id.minusImageView);
        TextView coinsTextView = dialog.findViewById(R.id.coinsTextView);

        int counterValue = redemOptionModel.ghg_coins;

        coinsTextView.setText(String.valueOf(counterValue));

        plusImageView.setOnClickListener(view -> {
            int value = Integer.parseInt(coinsTextView.getText().toString().trim());
            value = value + counterValue;
            coinsTextView.setText(String.valueOf(value));
        });

        minusImageView.setOnClickListener(view -> {
            int value = Integer.parseInt(coinsTextView.getText().toString().trim());
            value = value - counterValue;
            if (value < counterValue) {
                return;
            }
            coinsTextView.setText(String.valueOf(value));
        });

        cancelTextView.setOnClickListener(view -> dialog.cancel());

        kmsEditText.setText(LutaPreferences.getInstance().getPref().getString(Commons.air_mile_collector_number, ""));

        redeemTextView.setOnClickListener(view -> {
            int coins = LutaPreferences.getInstance().getPref().getInt(Commons.coins, 0);

            String coinsValue = coinsTextView.getText().toString().trim();

            if (Integer.parseInt(coinsValue) < 25) {
                showMessage(getString(R.string.no_enough_text_min));
                return;
            }

            if (coins < Integer.parseInt(coinsValue)) {
                showMessage(getString(R.string.no_enough_text));
                return;
            }

            String kmsEditTextStr = kmsEditText.getText().toString().trim();
            if (kmsEditTextStr.equalsIgnoreCase("")) {
                showMessage(getString(R.string.enter_email_tex));
                return;
            }

            int tpc = (Integer.parseInt(coinsValue) * redemOptionModel.third_party_coins) / redemOptionModel.ghg_coins;

            LutaPreferences.getInstance().getEditor().putString(Commons.air_mile_collector_number, kmsEditTextStr).apply();

            coins = coins - redemOptionModel.third_party_coins;
            LutaPreferences.getInstance().getEditor().putInt(Commons.coins, coins).apply();
            rewardsTotalAmount.setText(String.valueOf(coins));

            RedemRequestModel redemRequestModel = new RedemRequestModel();
            redemRequestModel.fk_user_id = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            redemRequestModel.transaction_type = "1";
            redemRequestModel.rewards_type = "1";
            redemRequestModel.ghg_coins = Integer.parseInt(coinsValue);
            redemRequestModel.third_party_coins = tpc;
            redemRequestModel.redem_type = "0";
            redemRequestModel.air_mile_collector_number = kmsEditTextStr;
            addRedemRequest(this, redemRequestModel, redeemPosApi);

            dialog.cancel();
        });

        dialog.getWindow().setLayout(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
        dialog.show();
    }

    public void showOneTreePlantedDialog(RedemOptionModel redemOptionModel) {

        ArrayList<String> cities = new ArrayList<>();
        cities.add(getString(R.string.britishcolumbia));
        cities.add(getString(R.string.ontario));
        cities.add(getString(R.string.quebec));
        cities.add(getString(R.string.newbrunswick));

        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.popup_redeem_plants);

        ImageView plusImageView = dialog.findViewById(R.id.plusImageView);
        ImageView minusImageView = dialog.findViewById(R.id.minusImageView);
        TextView coinsTextView = dialog.findViewById(R.id.coinsTextView);
        TextView redeemTextView = dialog.findViewById(R.id.redeemTextView);
        TextView cancelTextView = dialog.findViewById(R.id.cancelTextView);
        /*EditText provinceEditText = dialog.findViewById(R.id.provinceEditText);
        NDSpinner citySpinner = dialog.findViewById(R.id.citySpinner);

        ArrayAdapter<String> cityAdapter = new ArrayAdapter<>(this, R.layout.activity_spinner, cities);
        cityAdapter.setDropDownViewResource(R.layout.activity_spinner);
        citySpinner.setAdapter(cityAdapter);

        citySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (isFirst) {
                    isFirst = false;
                    return;
                }
                provinceEditText.setText(cities.get(i));
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        provinceEditText.setOnClickListener(view -> citySpinner.performClick());*/

        int counterValue = redemOptionModel.ghg_coins;

        coinsTextView.setText(String.valueOf(counterValue));

        plusImageView.setOnClickListener(view -> {
            int value = Integer.parseInt(coinsTextView.getText().toString().trim());
            value = value + counterValue;
            coinsTextView.setText(String.valueOf(value));
        });

        minusImageView.setOnClickListener(view -> {
            int value = Integer.parseInt(coinsTextView.getText().toString().trim());
            value = value - counterValue;
            if (value < counterValue) {
                return;
            }
            coinsTextView.setText(String.valueOf(value));
        });

        cancelTextView.setOnClickListener(view -> dialog.cancel());

        redeemTextView.setOnClickListener(view -> {

            String coinsValue = coinsTextView.getText().toString().trim();
            //String province = provinceEditText.getText().toString().trim();

            /*if (Integer.parseInt(coinsValue) < 25) {
                showMessage(getString(R.string.no_enough_text_min));
                return;
            }*/

            int coins = LutaPreferences.getInstance().getPref().getInt(Commons.coins, 0);
            if (coins < Integer.parseInt(coinsValue)) {
                showMessage(getString(R.string.have_no_t));
                return;
            }

            /*if (province.equalsIgnoreCase("")) {
                showMessage(getString(R.string.select_pro_text));
                return;
            }*/

            coins = coins - Integer.parseInt(coinsValue);
            LutaPreferences.getInstance().getEditor().putInt(Commons.coins, coins).apply();
            rewardsTotalAmount.setText(String.valueOf(coins));

            numberOfTrees = (Integer.parseInt(coinsValue) * redemOptionModel.third_party_coins) / redemOptionModel.ghg_coins;

            RedemRequestModel redemRequestModel = new RedemRequestModel();
            redemRequestModel.fk_user_id = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            redemRequestModel.transaction_type = "1";
            redemRequestModel.rewards_type = "1";
            redemRequestModel.ghg_coins = Integer.parseInt(coinsValue);
            redemRequestModel.third_party_coins = numberOfTrees;
            redemRequestModel.redem_type = "1";
            //redemRequestModel.air_mile_collector_number = province;
            redemRequestModel.air_mile_collector_number = "0";
            addRedemRequest(this, redemRequestModel, redeemPosApi);

            dialog.cancel();
        });

        dialog.getWindow().setLayout(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
        dialog.show();
    }

    @Override
    public void redeemCoin(RedemOptionModel redemOptionModel) {
        if (totalPoints >= redemOptionModel.ghg_coins) {
            if (redemOptionModel.type.equalsIgnoreCase("1") && redemOptionModel.didYouParticipateInDraw == 1) {
                showSnackbar(this, getResources().getString(R.string.str_already_participated_msg), false);
            } else {
                showAlert(redemOptionModel, getResources().getString(R.string.str_alert_msg_for_redeem) + " " + redemOptionModel.title + "?");
            }
        } else {
            if (isLutaDemoEnable()) {
                showSnackbar(this, getResources().getString(R.string.str_error_redeem_points_csr) + " " + redemOptionModel.title, false);
            } else {
                showSnackbar(this, getResources().getString(R.string.str_error_redeem_points) + " " + redemOptionModel.title, false);
            }
        }
    }

    private void showAlert(RedemOptionModel redemOptionModel, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(message)
                .setCancelable(false)
                .setPositiveButton(getResources().getString(R.string.str_yes), (dialog, id) -> {
                    dialog.dismiss();

                    RedemEcoChampRequestModel redemEcoChampRequestModel = new RedemEcoChampRequestModel();
                    int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

                    redemEcoChampRequestModel.fk_redem_id = redemOptionModel.id;
                    redemEcoChampRequestModel.fk_user_id = String.valueOf(userId);
                    redemEcoChampRequestModel.ghg_coins = redemOptionModel.ghg_coins;

                    if (redemOptionModel.fk_post_id != 0) {
                        redemEcoChampRequestModel.fk_monthly_draw_id = redemOptionModel.fk_post_id;
                    }
                    typeOfRedemption = redemOptionModel.type;

                    addEcoChampRedemRequest(this, redemEcoChampRequestModel, redeemEcoChampPosApi);
                })
                .setNegativeButton(getResources().getString(R.string.str_no), (dialog, id) -> dialog.dismiss());
        AlertDialog alert = builder.create();
        alert.show();
    }
}