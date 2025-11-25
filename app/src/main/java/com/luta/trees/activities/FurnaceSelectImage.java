package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.furancePostApi;
import static com.luta.trees.utils.Commons.furancePutApi;
import static com.luta.trees.utils.Commons.userId;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.AirConditionAuditModel;
import com.luta.trees.models.AutoMobileAuditModel;
import com.luta.trees.models.FurnaceAuditModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

public class FurnaceSelectImage extends BaseActivity implements ResponseInterface {

    private RelativeLayout standardEffeciencyView, midEfficiencyView, hignEfficiencyView;
    private int furanceType = 0;
    private int furanceAge = 0;
    private String stateName;
    private String cityName;
    private boolean isFuranceAdded;
    private boolean isAirConditionAdded;
    private boolean directAddImage;
    private boolean isAutoMobileAdded;
    public AutoMobileAuditModel autoMobileAuditModel;
    public AirConditionAuditModel airConditionAuditModel;
    public FurnaceAuditModel furnaceAuditModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_furnace_select_image);

        stateName = getIntent().getStringExtra("stateName");
        cityName = getIntent().getStringExtra("cityName");
        furanceAge = getIntent().getIntExtra("furanceAge", 0);
        furnaceAuditModel = getIntent().getParcelableExtra("furnaceAuditModel");
        airConditionAuditModel = getIntent().getParcelableExtra("airConditionAuditModel");
        autoMobileAuditModel = getIntent().getParcelableExtra("autoMobileAuditModel");
        isFuranceAdded = getIntent().getBooleanExtra("isFuranceAdded", false);
        isAirConditionAdded = getIntent().getBooleanExtra("isAirConditionAdded", false);
        isAutoMobileAdded = getIntent().getBooleanExtra("isAutoMobileAdded", false);
        directAddImage = getIntent().getBooleanExtra("directAddImage", false);

        setIdsAndClicks();
    }

    private void setIdsAndClicks() {

        ImageView backIcon = findViewById(R.id.backIcon);
        ImageView furnaceInfoIconHigh = findViewById(R.id.furnaceInfoIconHigh);
        ImageView furnaceInfoIconMid = findViewById(R.id.furnaceInfoIconMid);
        ImageView furnaceInfoIconStandard = findViewById(R.id.furnaceInfoIconStandard);
        TextView getReportButton = findViewById(R.id.getReportButton);
        standardEffeciencyView = findViewById(R.id.standardEffeciencyView);
        midEfficiencyView = findViewById(R.id.midEfficiencyView);
        hignEfficiencyView = findViewById(R.id.hignEfficiencyView);

        backIcon.setOnClickListener(view -> finish());

        getReportButton.setOnClickListener(view -> {
            FurnaceAuditModel furnaceAuditModel = new FurnaceAuditModel();
            furnaceAuditModel.fk_user_id = LutaPreferences.getInstance().getPref().getInt(userId, 0);
            furnaceAuditModel.current_furnace_age = String.valueOf(furanceAge);
            furnaceAuditModel.current_furnace_type = String.valueOf(furanceType);
            furnaceAuditModel.state_name = stateName;
            furnaceAuditModel.city_name = cityName;
            furnaceAuditModel.postal_code = "";
            furnaceAuditModel.status = "0";

            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

            if (this.furnaceAuditModel != null) {
                this.furnaceAuditModel.fk_user_id = userId;
                this.furnaceAuditModel.current_furnace_age = String.valueOf(furanceAge);
                this.furnaceAuditModel.current_furnace_type = String.valueOf(furanceType);
                this.furnaceAuditModel.state_name = stateName;
                this.furnaceAuditModel.city_name = cityName;
                this.furnaceAuditModel.postal_code = "";
                this.furnaceAuditModel.status = "0";

                if (userId == 0) {
                    Intent intent = new Intent(this, SignUpScreen.class);
                    intent.putExtra("isFromReportAdd", true);
                    intent.putExtra("isFuranceSignup", true);
                    intent.putExtra("isFromEdit", true);
                    intent.putExtra("furnaceAuditModel", this.furnaceAuditModel);
                    startActivity(intent);
                    return;
                }

                updateFurnaceAuditById(this, this.furnaceAuditModel.id, this.furnaceAuditModel, furancePutApi);
            } else {
                if (userId == 0) {
                    Intent intent = new Intent(this, SignUpScreen.class);
                    intent.putExtra("isFromReportAdd", true);
                    intent.putExtra("isFuranceSignup", true);
                    intent.putExtra("isFromEdit", false);
                    intent.putExtra("furnaceAuditModel", furnaceAuditModel);
                    startActivity(intent);
                    return;
                }
                addFurnaceAudit(this, furnaceAuditModel, Commons.furancePostApi);
            }
        });

        furnaceInfoIconMid.setOnClickListener(view -> showDialog(this, 1));

        furnaceInfoIconHigh.setOnClickListener(view -> showDialog(this, 2));

        furnaceInfoIconStandard.setOnClickListener(view -> showDialog(this, 0));

        standardEffeciencyView.setOnClickListener(view -> setViewBackground(0));

        midEfficiencyView.setOnClickListener(view -> setViewBackground(1));

        hignEfficiencyView.setOnClickListener(view -> setViewBackground(2));

        if (furnaceAuditModel != null) {
            setViewBackground(Integer.parseInt(furnaceAuditModel.current_furnace_type));
        }
    }

    private void setViewBackground(int j) {
        furanceType = j;

        standardEffeciencyView.setBackgroundResource(R.drawable.grey_box);
        midEfficiencyView.setBackgroundResource(R.drawable.grey_box);
        hignEfficiencyView.setBackgroundResource(R.drawable.grey_box);

        if (j == 0) {
            standardEffeciencyView.setBackgroundResource(R.drawable.unselected_button);
            if (Commons.isLutaDemoEnable()) {
                if (LutaPreferences.getInstance().hasCustomAppColor()) {
                    int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                    GradientDrawable background = (GradientDrawable) standardEffeciencyView.getBackground();
                    background.setStroke(2, backgroundColor);
                }
            }
        } else if (j == 1) {
            midEfficiencyView.setBackgroundResource(R.drawable.unselected_button);
            if (Commons.isLutaDemoEnable()) {
                if (LutaPreferences.getInstance().hasCustomAppColor()) {
                    int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                    GradientDrawable background = (GradientDrawable) midEfficiencyView.getBackground();
                    background.setStroke(2, backgroundColor);
                }
            }
        } else if (j == 2) {
            hignEfficiencyView.setBackgroundResource(R.drawable.unselected_button);
            if (Commons.isLutaDemoEnable()) {
                if (LutaPreferences.getInstance().hasCustomAppColor()) {
                    int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                    GradientDrawable background = (GradientDrawable) hignEfficiencyView.getBackground();
                    background.setStroke(2, backgroundColor);
                }
            }
        }
    }

    public void showDialog(Activity activity, int i) {
        final Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(true);
        dialog.setContentView(R.layout.activity_popup_info);

        TextView textView = dialog.findViewById(R.id.textView);
        textView.setVisibility(View.GONE);

        ImageView cancel = dialog.findViewById(R.id.cancelIcon);
        ImageView imageView1 = dialog.findViewById(R.id.imageView);
        imageView1.setVisibility(View.VISIBLE);

        cancel.setOnClickListener(view -> dialog.cancel());

        if (i == 0) {
            imageView1.setImageResource((R.drawable.standard_efficiency_description));
        } else if (i == 1) {
            imageView1.setImageResource((R.drawable.mid_efficiency_description));
        } else if (i == 2) {
            imageView1.setImageResource((R.drawable.high_efficiency_description));
        }
        dialog.show();
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(furancePostApi) ||
                apiTag.equalsIgnoreCase(furancePutApi)) {
            this.furnaceAuditModel = FurnaceAuditModel.furnaceAuditModel(jsonElement);

            LutaPreferences.getInstance().getEditor().putInt(Commons.furanceId, this.furnaceAuditModel.id).apply();

            if (directAddImage) {
                Intent intent = new Intent(this, UploadProofOfPurchase.class);
                intent.putExtra("furanceId", furnaceAuditModel.id);
                intent.putExtra("isFurnace", true);
                startActivity(intent);
            } else {
                Intent intent = new Intent(this, EnergyReport.class);
                intent = getIntent(intent);
                intent.putExtra("furanceshow", true);
                intent.putExtra("isFromEditOrAdd", true);
                startActivity(intent);
            }
        }
    }

    private Intent getIntent(Intent intent) {
        intent.putExtra("isFuranceAdded", isFuranceAdded);
        intent.putExtra("isAirConditionAdded", isAirConditionAdded);
        intent.putExtra("isAutoMobileAdded", isAutoMobileAdded);
        intent.putExtra("autoMobileAuditModel", autoMobileAuditModel);
        intent.putExtra("airConditionAuditModel", airConditionAuditModel);
        intent.putExtra("furnaceAuditModel", furnaceAuditModel);
        return intent;
    }
}