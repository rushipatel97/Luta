package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.furancePutApi;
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

public class FurnaceHeatPump extends BaseActivity implements ResponseInterface {
    ImageView backIcon;
    ImageView gasBackupIv;
    ImageView electricBackupIv;
    TextView skipTextView;
    TextView nextButton;
    private int whichIndex = 0;
    boolean isUpdateIntro = false;
    FurnaceAuditModel furnaceUpdateModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_furnace_heat_pump);

        isUpdateIntro = getIntent().getBooleanExtra("isUpdateIntro", false);

        if (isUpdateIntro) {
            furnaceUpdateModel = getIntent().getParcelableExtra("furnaceUpdateModel");
        }

        setIds();
        setClickListener();
    }

    private void setClickListener() {
        backIcon.setOnClickListener(v -> finish());

        skipTextView.setOnClickListener(view -> {
            Intent intent = new Intent(this, HomeScreen.class);
            intent.putExtra("isFromSkipInterView", true);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        gasBackupIv.setOnClickListener(view -> {
            whichIndex = 0;
            setView();
        });

        electricBackupIv.setOnClickListener(view -> {
            whichIndex = 1;
            setView();
        });

        if (isUpdateIntro) {
            if (furnaceUpdateModel != null) {
                if (furnaceUpdateModel.pump_type.equalsIgnoreCase("0")) {
                    gasBackupIv.performClick();
                } else if (furnaceUpdateModel.pump_type.equalsIgnoreCase("1")) {
                    electricBackupIv.performClick();
                }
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
            furnaceAuditModel.user_control_furnace = "1";
            furnaceAuditModel.user_building_livein = String.valueOf(whichIndex);
            furnaceAuditModel.furance_type = "3";
            furnaceAuditModel.pump_type = String.valueOf(whichIndex);

            if (isUpdateIntro) {
                furnaceAuditModel.id = furnaceUpdateModel.id;
                updateFurnaceAuditById(this, this.furnaceUpdateModel.id, furnaceAuditModel, furancePutApi);
            } else {
                addFurnaceAudit(this, furnaceAuditModel, Commons.furancePostApi);
            }
        });
    }

    private void setIds() {
        backIcon = findViewById(R.id.backIcon);
        gasBackupIv = findViewById(R.id.gasBackupIv);
        electricBackupIv = findViewById(R.id.electricBackupIv);
        skipTextView = findViewById(R.id.skipTextView);
        nextButton = findViewById(R.id.nextButton);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                nextButton.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
            }
        }
    }

    private void setView() {
        gasBackupIv.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
        electricBackupIv.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
        if (whichIndex == 0) {
            gasBackupIv.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        } else {
            electricBackupIv.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        }
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

        if (apiTag.equalsIgnoreCase(Commons.furancePostApi) || apiTag.equalsIgnoreCase(furancePutApi)) {

            FurnaceAuditModel furnaceAuditModel = FurnaceAuditModel.furnaceAuditModel(jsonElement);
            LutaPreferences.getInstance().getEditor().putInt(Commons.furanceId, furnaceAuditModel.id).apply();
            LutaPreferences.getInstance().getEditor().putBoolean(Commons.furnaceAdded, true).apply();

            LutaPreferences.getInstance().getEditor().putBoolean(Commons.acAdded, true).apply();
            LutaPreferences.getInstance().getEditor().putInt(Commons.airConditionId, 0).apply();

            if (isUpdateIntro) {
                setResult(RESULT_OK);
                finish();
                return;
            }

            Intent intent = new Intent(this, DailyGHGV1.class);
            startActivity(intent);
        }
    }
}