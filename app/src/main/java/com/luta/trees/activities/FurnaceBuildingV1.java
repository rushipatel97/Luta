package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.userId;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.FurnaceAuditModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

public class FurnaceBuildingV1 extends BaseActivity implements ResponseInterface {

    private int whichIndex = 1;
    private ImageView oneTo5TextView;
    private ImageView sixTo10TextView;
    private ImageView elevenTo15TextView;
    boolean isUpdateIntro = false;
    FurnaceAuditModel furnaceUpdateModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        isUpdateIntro = getIntent().getBooleanExtra("isUpdateIntro", false);
        if (isUpdateIntro) {
            furnaceUpdateModel = getIntent().getParcelableExtra("furnaceUpdateModel");
            setTheme(R.style.LoginAppTheme);
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.furnace_building_type_v1);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        oneTo5TextView = findViewById(R.id.oneTo5TextView);
        sixTo10TextView = findViewById(R.id.sixTo10TextView);
        elevenTo15TextView = findViewById(R.id.elevenTo15TextView);
        TextView nextButton = findViewById(R.id.nextButton);
        TextView skipTextView = findViewById(R.id.skipTextView);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                nextButton.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
            }
        }
        skipTextView.setOnClickListener(view -> {
            Intent intent = new Intent(this, HomeScreen.class);
            intent.putExtra("isFromSkipInterView", true);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
        oneTo5TextView.setOnClickListener(view -> {
            whichIndex = 0;
            setView();
        });

        sixTo10TextView.setOnClickListener(view -> {
            whichIndex = 1;
            setView();
        });

        elevenTo15TextView.setOnClickListener(view -> {
            whichIndex = 2;
            setView();
        });

        if (isUpdateIntro) {
            if (furnaceUpdateModel.user_building_livein.equalsIgnoreCase("0")) {
                oneTo5TextView.performClick();
            }else if (furnaceUpdateModel.user_building_livein.equalsIgnoreCase("1")) {
                sixTo10TextView.performClick();
            } else {
                elevenTo15TextView.performClick();
            }
        }

        nextButton.setOnClickListener(view -> {

            FurnaceAuditModel furnaceAuditModel = new FurnaceAuditModel();
            furnaceAuditModel.fk_user_id = LutaPreferences.getInstance().getPref().getInt(userId, 0);
            furnaceAuditModel.current_furnace_age = "0";
            furnaceAuditModel.current_furnace_type = "0";
            furnaceAuditModel.state_name = "";
            furnaceAuditModel.city_name = "";
            furnaceAuditModel.postal_code = "";
            furnaceAuditModel.status = "0";
            furnaceAuditModel.user_control_furnace = "0";
            furnaceAuditModel.user_building_livein = String.valueOf(whichIndex);
            furnaceAuditModel.furance_type = "5";

            if (isUpdateIntro) {
                updateFurnaceAuditById(this, furnaceUpdateModel.id, furnaceAuditModel, Commons.furancePostApi);
            } else {
                addFurnaceAudit(this, furnaceAuditModel, Commons.furancePostApi);
            }
        });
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
            LutaPreferences.getInstance().getEditor().putBoolean(Commons.furnaceBuilding, true).apply();
            LutaPreferences.getInstance().getEditor().putInt(Commons.furnaceBuildingIndex, whichIndex).apply();

            Intent intent = new Intent(this, ACControlV1.class);
            startActivity(intent);
        }
    }

    private void setView() {
        oneTo5TextView.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
        sixTo10TextView.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
        elevenTo15TextView.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));

        if (whichIndex == 0) {
            oneTo5TextView.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        } else if (whichIndex == 1) {
            sixTo10TextView.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        } else {
            elevenTo15TextView.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        }
    }
}