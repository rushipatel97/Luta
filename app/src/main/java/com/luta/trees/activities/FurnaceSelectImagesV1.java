package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.userId;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.content.res.ColorStateList;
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
import com.luta.trees.models.FurnaceAuditModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

public class FurnaceSelectImagesV1 extends BaseActivity implements ResponseInterface {

    private RelativeLayout standardEffeciencyView, midEfficiencyView, hignEfficiencyView;
    private int furanceType = 0;
    private int furanceAge = 0;
    boolean isUpdateIntro = false;
    FurnaceAuditModel furnaceUpdateModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        isUpdateIntro = getIntent().getBooleanExtra("isUpdateIntro", isUpdateIntro);
        if (isUpdateIntro) {
            furnaceUpdateModel = getIntent().getParcelableExtra("furnaceUpdateModel");
            setTheme(R.style.LoginAppTheme);
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.furnace_select_image_v1);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        ImageView furnaceInfoIconHigh = findViewById(R.id.furnaceInfoIconHigh);
        ImageView furnaceInfoIconMid = findViewById(R.id.furnaceInfoIconMid);
        ImageView furnaceInfoIconStandard = findViewById(R.id.furnaceInfoIconStandard);
        TextView getReportButton = findViewById(R.id.getReportButton);
        standardEffeciencyView = findViewById(R.id.standardEffeciencyView);
        midEfficiencyView = findViewById(R.id.midEfficiencyView);
        hignEfficiencyView = findViewById(R.id.hignEfficiencyView);
        furanceAge = getIntent().getIntExtra("furanceAge", 0);
        TextView skipTextView = findViewById(R.id.skipTextView);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                getReportButton.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
            }
        }
        skipTextView.setOnClickListener(view -> {
            Intent intent = new Intent(this, HomeScreen.class);
            intent.putExtra("isFromSkipInterView", true);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
        furnaceInfoIconMid.setOnClickListener(view -> showDialog(this, 1));

        furnaceInfoIconHigh.setOnClickListener(view -> showDialog(this, 2));

        furnaceInfoIconStandard.setOnClickListener(view -> showDialog(this, 0));

        standardEffeciencyView.setOnClickListener(view -> setViewBackground(0));

        midEfficiencyView.setOnClickListener(view -> setViewBackground(1));

        hignEfficiencyView.setOnClickListener(view -> setViewBackground(2));

        if (isUpdateIntro) {
            setViewBackground(furnaceUpdateModel.current_furnace_type.equalsIgnoreCase("") ? 0 : Integer.parseInt(furnaceUpdateModel.current_furnace_type));
        }

        getReportButton.setOnClickListener(view -> {

            FurnaceAuditModel furnaceAuditModel = new FurnaceAuditModel();
            furnaceAuditModel.fk_user_id = LutaPreferences.getInstance().getPref().getInt(userId, 0);
            furnaceAuditModel.current_furnace_age = String.valueOf(furanceAge);
            furnaceAuditModel.current_furnace_type = String.valueOf(furanceType);
            furnaceAuditModel.state_name = "";
            furnaceAuditModel.city_name = "";
            furnaceAuditModel.postal_code = "";
            furnaceAuditModel.status = "0";
            furnaceAuditModel.user_control_furnace = "1";
            furnaceAuditModel.user_building_livein = "";
            furnaceAuditModel.furance_type = "0";

            if (isUpdateIntro) {
                updateFurnaceAuditById(this, furnaceUpdateModel.id, furnaceAuditModel, Commons.furancePostApi);
            } else {
                addFurnaceAudit(this, furnaceAuditModel, Commons.furancePostApi);
            }
        });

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
        if (apiTag.equalsIgnoreCase(Commons.furancePostApi)) {

            if (isUpdateIntro) {
                setResult(RESULT_OK);
                finish();
                return;
            }

            FurnaceAuditModel furnaceAuditModel = FurnaceAuditModel.furnaceAuditModel(jsonElement);
            LutaPreferences.getInstance().getEditor().putInt(Commons.furanceId, furnaceAuditModel.id).apply();
            LutaPreferences.getInstance().getEditor().putBoolean(Commons.furnaceAdded, true).apply();

            Intent intent = new Intent(this, ACControlV1.class);
            startActivity(intent);
        }
    }
}