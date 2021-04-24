package com.luta.activities;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Window;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.baseclass.BaseActivity;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.AirConditionAuditModel;
import com.luta.models.AutoMobileAuditModel;
import com.luta.models.FurnaceAuditModel;
import com.luta.models.NrCanAutoMobileAuditModel;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;

import java.util.ArrayList;

import static com.luta.utils.Commons.showSnackbar;

public class RewardsScreen extends BaseActivity implements ResponseInterface {

    private TextView rewardsTotalAmount;
    private ArrayList<Integer> strings = new ArrayList<>();
    private ArrayList<String> stringsNames = new ArrayList<>();
    private FurnaceAuditModel furnaceAuditModel;
    private NrCanAutoMobileAuditModel nrCanAutoMobileAuditModel;
    private AirConditionAuditModel airConditionAuditModel;
    private AutoMobileAuditModel autoMobileAuditModel;
    private ImageView infoImageView1;
    private ImageView infoImageView2;
    private ImageView infoImageView3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_rewards);

        furnaceAuditModel = getIntent().getParcelableExtra("furnaceAuditModel");
        airConditionAuditModel = getIntent().getParcelableExtra("airConditionAuditModel");
        nrCanAutoMobileAuditModel = getIntent().getParcelableExtra("nrCanAutoMobileAuditModel");
        autoMobileAuditModel = getIntent().getParcelableExtra("autoMobileAuditModel");

        setIds();
        setView(furnaceAuditModel, airConditionAuditModel, nrCanAutoMobileAuditModel, autoMobileAuditModel);
    }

    private void setIds() {
        RelativeLayout furnaceView = findViewById(R.id.furnaceView);
        RelativeLayout centralAcView = findViewById(R.id.centralAcView);
        RelativeLayout automobileView = findViewById(R.id.automobileView);
        RelativeLayout greenShoppingView = findViewById(R.id.greenShoppingView);
        ImageView backIcon = findViewById(R.id.backIcon);

        TextView treePlantedTrackerButton = findViewById(R.id.treePlantedTrackerButton);
        TextView redeemButton = findViewById(R.id.redeemButton);
        TextView accountActivityButton = findViewById(R.id.accountActivityButton);
        TextView termsAndCondiText = findViewById(R.id.termsAndCondiText);
        rewardsTotalAmount = findViewById(R.id.rewardsTotalAmount);
        infoImageView1 = findViewById(R.id.infoImageView1);
        infoImageView2 = findViewById(R.id.infoImageView2);
        infoImageView3 = findViewById(R.id.infoImageView3);

        backIcon.setOnClickListener(view -> finish());

        furnaceView.setOnClickListener(view -> {
            int furanceId = LutaPreferences.getInstance().getPref().getInt(Commons.furanceId, 0);
            if (furanceId != 0 && this.furnaceAuditModel == null) {
                getFurnaceAudit(this, Commons.furanceGetRewardsApi);
            } else if (this.furnaceAuditModel != null && this.furnaceAuditModel.status.equalsIgnoreCase("0")) {
                Intent intent = new Intent(this, UploadProofOfPurchase.class);
                intent.putExtra("furanceId", furnaceAuditModel.id);
                intent.putExtra("isFurnace", true);
                startActivity(intent);
            } else if (this.furnaceAuditModel == null) {
                Intent intent = new Intent(this, FurnaceAddress.class);
                intent = getIntent(intent);
                intent.putExtra("directAddImage", true);
                startActivity(intent);
            }
        });

        centralAcView.setOnClickListener(view -> {
            int airConditionId = LutaPreferences.getInstance().getPref().getInt(Commons.airConditionId, 0);
            if (airConditionId != 0 && this.airConditionAuditModel == null) {
                getAirConditionAudit(this, Commons.airGetRewardsApi);
            } else if (this.airConditionAuditModel != null && this.airConditionAuditModel.status.equalsIgnoreCase("0")) {
                Intent intent = new Intent(this, UploadProofOfPurchase.class);
                intent.putExtra("airConditionId", airConditionAuditModel.id);
                intent.putExtra("isAC", true);
                startActivity(intent);
            } else if (this.airConditionAuditModel == null) {
                Intent intent = new Intent(this, FurnaceAddress.class);
                intent = getIntent(intent);
                intent.putExtra("isAcAudit", true);
                intent.putExtra("directAddImage", true);
                startActivity(intent);
            }
        });

        automobileView.setOnClickListener(view -> {
            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            if (userId == 0) {
                showSnackbar(this, "Please login first", false);
                return;
            }
            if (nrCanAutoMobileAuditModel == null) {
                Intent intent = new Intent(this, AddCar.class);
                intent.putExtra("isFromRewards", true);
                startActivity(intent);
            }
        });

        greenShoppingView.setOnClickListener(view -> {
            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            if (userId == 0) {
                showSnackbar(this, "Please login first", false);
                return;
            }
            Intent intent = new Intent(this, UploadProofOfPurchase.class);
            intent.putExtra("isOnlyRewards", true);
            startActivity(intent);
        });

        treePlantedTrackerButton.setOnClickListener(view -> {
            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            if (userId == 0) {
                showSnackbar(this, "Please login first", false);
                return;
            }
            Intent intent = new Intent(this, EquivalentTreesPlanted.class);
            intent.putExtra("strings", strings);
            intent.putExtra("stringsNames", stringsNames);
            startActivity(intent);
        });

        redeemButton.setOnClickListener(view -> {
            Intent intent = new Intent(this, RedeemGHGCoins.class);
            startActivity(intent);
        });

        accountActivityButton.setOnClickListener(view -> {
            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            if (userId == 0) {
                showSnackbar(this, "Please login first", false);
                return;
            }
            Intent intent = new Intent(this, AccountActivityRewards.class);
            startActivity(intent);
        });

        termsAndCondiText.setOnClickListener(view -> {
            Intent intent = new Intent(this, WebViewActivity.class);
            intent.putExtra("webview", 4);
            startActivity(intent);
        });
    }

    public void setView(FurnaceAuditModel furnaceAuditModel, AirConditionAuditModel airConditionAuditModel,
                        NrCanAutoMobileAuditModel nrCanAutoMobileAuditModel,
                        AutoMobileAuditModel autoMobileAuditModel) {

        this.airConditionAuditModel = airConditionAuditModel;
        this.furnaceAuditModel = furnaceAuditModel;
        this.nrCanAutoMobileAuditModel = nrCanAutoMobileAuditModel;
        this.autoMobileAuditModel = autoMobileAuditModel;

        if (furnaceAuditModel != null && furnaceAuditModel.status.equalsIgnoreCase("1")) {
            infoImageView1.setImageTintList(ColorStateList.valueOf(Color.parseColor("#F5A641")));
        } else if (furnaceAuditModel != null && furnaceAuditModel.status.equalsIgnoreCase("2")) {
            infoImageView1.setImageTintList(ColorStateList.valueOf(Color.parseColor("#54D180")));
        } else if (furnaceAuditModel != null && furnaceAuditModel.status.equalsIgnoreCase("3")) {
            infoImageView1.setImageTintList(ColorStateList.valueOf(Color.parseColor("#ED3833")));
        }

        if (airConditionAuditModel != null && airConditionAuditModel.status.equalsIgnoreCase("1")) {
            infoImageView2.setImageTintList(ColorStateList.valueOf(Color.parseColor("#F5A641")));
        } else if (airConditionAuditModel != null && airConditionAuditModel.status.equalsIgnoreCase("2")) {
            infoImageView2.setImageTintList(ColorStateList.valueOf(Color.parseColor("#54D180")));
        } else if (airConditionAuditModel != null && airConditionAuditModel.status.equalsIgnoreCase("3")) {
            infoImageView2.setImageTintList(ColorStateList.valueOf(Color.parseColor("#ED3833")));
        }

        if (nrCanAutoMobileAuditModel != null && nrCanAutoMobileAuditModel.status.equalsIgnoreCase("1")) {
            infoImageView3.setImageTintList(ColorStateList.valueOf(Color.parseColor("#F5A641")));
        } else if (nrCanAutoMobileAuditModel != null && nrCanAutoMobileAuditModel.status.equalsIgnoreCase("2")) {
            infoImageView3.setImageTintList(ColorStateList.valueOf(Color.parseColor("#54D180")));
        } else if (nrCanAutoMobileAuditModel != null && nrCanAutoMobileAuditModel.status.equalsIgnoreCase("3")) {
            infoImageView3.setImageTintList(ColorStateList.valueOf(Color.parseColor("#ED3833")));
        }

        infoImageView1.setOnClickListener(view -> {
            if (furnaceAuditModel != null) {
                if (furnaceAuditModel.status.equalsIgnoreCase("1")) {
                    showDialogs(1);
                } else if (furnaceAuditModel.status.equalsIgnoreCase("2")) {
                    showDialogs(2);
                } else if (furnaceAuditModel.status.equalsIgnoreCase("3")) {
                    showDialogs(3);
                }
            }
        });

        infoImageView2.setOnClickListener(view -> {
            if (airConditionAuditModel != null) {
                if (airConditionAuditModel.status.equalsIgnoreCase("1")) {
                    showDialogs(1);
                } else if (airConditionAuditModel.status.equalsIgnoreCase("2")) {
                    showDialogs(2);
                } else if (airConditionAuditModel.status.equalsIgnoreCase("3")) {
                    showDialogs(3);
                }
            }
        });

        infoImageView3.setOnClickListener(view -> {
            if (nrCanAutoMobileAuditModel != null) {
                if (nrCanAutoMobileAuditModel.status.equalsIgnoreCase("1")) {
                    showDialogs(1);
                } else if (nrCanAutoMobileAuditModel.status.equalsIgnoreCase("2")) {
                    showDialogs(2);
                } else if (nrCanAutoMobileAuditModel.status.equalsIgnoreCase("3")) {
                    showDialogs(3);
                }
            }
        });

        if (furnaceAuditModel != null) {
            if (furnaceAuditModel.equivalent_trees_planted > 0
                    && furnaceAuditModel.status.equalsIgnoreCase("2")) {
                strings.add(furnaceAuditModel.equivalent_trees_planted);
                stringsNames.add("Furnace");
            }
        }

        if (airConditionAuditModel != null) {
            if (airConditionAuditModel.equivalent_trees_planted > 0
                    && airConditionAuditModel.status.equalsIgnoreCase("2")) {
                strings.add(airConditionAuditModel.equivalent_trees_planted);
                stringsNames.add("Air Conditioning");
            }
        }

        if (nrCanAutoMobileAuditModel != null) {
            if (nrCanAutoMobileAuditModel.equivalent_trees_planted > 0 &&
                    nrCanAutoMobileAuditModel.status.equalsIgnoreCase("2")) {
                strings.add(nrCanAutoMobileAuditModel.equivalent_trees_planted);
                stringsNames.add("Automobile");
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        int coins = LutaPreferences.getInstance().getPref().getInt(Commons.coins, 0);
        if (rewardsTotalAmount != null) {
            rewardsTotalAmount.setText(String.valueOf(coins));
        }
    }

    private Intent getIntent(Intent intent) {
        boolean isFuranceAdded = false;
        boolean isAirConditionAdded = false;
        boolean isAutoMobileAdded = false;
        if (furnaceAuditModel != null) {
            isFuranceAdded = true;
        }

        if (airConditionAuditModel != null) {
            isAirConditionAdded = true;
        }

        if (autoMobileAuditModel != null) {
            isAutoMobileAdded = true;
        }

        intent.putExtra("isFuranceAdded", isFuranceAdded);
        intent.putExtra("isAirConditionAdded", isAirConditionAdded);
        intent.putExtra("isAutoMobileAdded", isAutoMobileAdded);
        intent.putExtra("autoMobileAuditModel", autoMobileAuditModel);
        intent.putExtra("airConditionAuditModel", airConditionAuditModel);
        intent.putExtra("furnaceAuditModel", furnaceAuditModel);
        return intent;
    }

    private void showDialogs(int i) {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.activity_popup_info);

        TextView textView = dialog.findViewById(R.id.textView);
        ImageView cancelIcon = dialog.findViewById(R.id.cancelIcon);
        String show = "Thanks for uploading the Proof of Purchase, it is under review.";

        if (i == 2) {
            show = "Thanks for uploading the Proof of Purchase. Congratulations!! Your rewards for the new purchase have been credited to your account";
        } else if (i == 3) {
            show = "Thanks for uploading the Proof of Purchase. Unfortunately, it could not qualify for rewards. Please check your email/notifications to learn more.";
        }
        textView.setText(show);

        cancelIcon.setOnClickListener(view -> dialog.dismiss());

        dialog.getWindow().setLayout(RelativeLayout.LayoutParams.MATCH_PARENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT);
        dialog.show();
    }

    public void setFurance(FurnaceAuditModel furnaceAuditModel) {
        this.furnaceAuditModel = furnaceAuditModel;

        if (this.furnaceAuditModel != null && this.furnaceAuditModel.status.equalsIgnoreCase("0")) {
            Intent intent = new Intent(this, UploadProofOfPurchase.class);
            intent.putExtra("furanceId", furnaceAuditModel.id);
            intent.putExtra("isFurnace", true);
            startActivity(intent);
        }
    }

    public void setAcAudit(AirConditionAuditModel airConditionAuditModel) {
        this.airConditionAuditModel = airConditionAuditModel;

        if (this.airConditionAuditModel != null && this.airConditionAuditModel.status.equalsIgnoreCase("0")) {
            Intent intent = new Intent(this, UploadProofOfPurchase.class);
            intent.putExtra("airConditionId", airConditionAuditModel.id);
            intent.putExtra("isAC", true);
            startActivity(intent);
        }
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(Commons.furanceGetRewardsApi)) {
            ArrayList<FurnaceAuditModel> furnaceAuditModels = FurnaceAuditModel.furnaceAuditModels(jsonElement);
            if (furnaceAuditModels.size() > 0) {
                furnaceAuditModel = furnaceAuditModels.get(furnaceAuditModels.size() - 1);
            }
            setFurance(furnaceAuditModel);
        } else if (apiTag.equalsIgnoreCase(Commons.airGetRewardsApi)) {
            ArrayList<AirConditionAuditModel> airConditionAuditModels = AirConditionAuditModel.airConditionAuditModels(jsonElement);
            if (airConditionAuditModels.size() > 0) {
                airConditionAuditModel = airConditionAuditModels.get(airConditionAuditModels.size() - 1);
            }
            setAcAudit(airConditionAuditModel);
        }
    }
}