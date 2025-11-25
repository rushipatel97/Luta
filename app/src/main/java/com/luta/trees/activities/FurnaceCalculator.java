package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.furancePutApi;
import static com.luta.trees.utils.Commons.userId;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.FurnaceAuditModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

public class FurnaceCalculator extends BaseActivity implements ResponseInterface {
    private int whichIndex = 0;
    ImageView naturalGasFurnaceIV;
    ImageView electricFurnaceIv;
    ImageView electricBaseBoardIv;
    ImageView heatPumpIv;
    ImageView oliFurnaceIv;
    ImageView backIcon;
    ImageView dontControlHeatingIv;
    TextView skipTextView;
    TextView nextButton;
    boolean isUpdateIntro = false;
    FurnaceAuditModel furnaceUpdateModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_furnace_calculator);

        isUpdateIntro = getIntent().getBooleanExtra("isUpdateIntro", false);

        if (isUpdateIntro) {
            furnaceUpdateModel = getIntent().getParcelableExtra("furnaceUpdateModel");
        }

        setId();
        clickListenerOfButtons();
    }

    private void clickListenerOfButtons() {
        backIcon.setOnClickListener(v -> finish());

        skipTextView.setOnClickListener(view -> {
            Intent intent = new Intent(this, HomeScreen.class);
            intent.putExtra("isFromSkipInterView", true);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        naturalGasFurnaceIV.setOnClickListener(view -> {
            whichIndex = 0;
            setView();
        });

        electricFurnaceIv.setOnClickListener(view -> {
            whichIndex = 1;
            setView();
        });

        electricBaseBoardIv.setOnClickListener(view -> {
            whichIndex = 2;
            setView();
        });

        heatPumpIv.setOnClickListener(view -> {
            whichIndex = 3;
            setView();
        });

        oliFurnaceIv.setOnClickListener(view -> {
            whichIndex = 4;
            setView();
        });

        dontControlHeatingIv.setOnClickListener(view -> {
            whichIndex = 5;
            setView();
        });

        if (isUpdateIntro) {
            if (furnaceUpdateModel != null){
                if (furnaceUpdateModel.furance_type.equalsIgnoreCase("0")){
                    naturalGasFurnaceIV.performClick();
                }else if (furnaceUpdateModel.furance_type.equalsIgnoreCase("1")){
                    electricFurnaceIv.performClick();
                }else if (furnaceUpdateModel.furance_type.equalsIgnoreCase("2")){
                    electricBaseBoardIv.performClick();
                }else if (furnaceUpdateModel.furance_type.equalsIgnoreCase("3")){
                    heatPumpIv.performClick();
                }else if (furnaceUpdateModel.furance_type.equalsIgnoreCase("4")){
                    oliFurnaceIv.performClick();
                }else if (furnaceUpdateModel.furance_type.equalsIgnoreCase("5")){
                    dontControlHeatingIv.performClick();
                }
            }
        }
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                nextButton.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
            }
        }
        nextButton.setOnClickListener(view -> {

            String furnaceType = "1";

            if (whichIndex == 0) {
                Intent intent = new Intent(this, FurnaceControlV1.class);
                if(furnaceUpdateModel!=null){
                    intent.putExtra("isUpdateIntro", true);
                }
                intent.putExtra("furnaceUpdateModel", furnaceUpdateModel);
                startActivityForResult(intent, 122);
                return;
            } else if (whichIndex == 1) {
                furnaceType = "1";
            } else if (whichIndex == 2) {
                furnaceType = "2";
            } else if (whichIndex == 3) {
                Intent intent = new Intent(this, FurnaceHeatPump.class);
                intent.putExtra("isUpdateIntro", isUpdateIntro);
                intent.putExtra("furnaceUpdateModel", furnaceUpdateModel);
                startActivityForResult(intent, 122);
                return;
            } else if (whichIndex == 4) {
                furnaceType = "4";
            } else if (whichIndex == 5) {
                Intent intent = new Intent(this, FurnaceBuildingV1.class);
                if (furnaceUpdateModel != null) {
                    intent.putExtra("isUpdateIntro", true);
                }
                intent.putExtra("furnaceUpdateModel", furnaceUpdateModel);
                startActivityForResult(intent, 122);
                return;
            }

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
            furnaceAuditModel.furance_type = furnaceType;

            if (isUpdateIntro) {
                furnaceAuditModel.id = furnaceUpdateModel.id;
                updateFurnaceAuditById(this, this.furnaceUpdateModel.id, furnaceAuditModel, furancePutApi);
            }else {
                addFurnaceAudit(this, furnaceAuditModel, Commons.furancePostApi);
            }
        });
    }

    private void setView() {
        naturalGasFurnaceIV.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
        electricFurnaceIv.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
        electricBaseBoardIv.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
        heatPumpIv.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
        oliFurnaceIv.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
        dontControlHeatingIv.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));

        if (whichIndex == 0) {
            naturalGasFurnaceIV.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        } else if (whichIndex == 1) {
            electricFurnaceIv.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        } else if (whichIndex == 2) {
            electricBaseBoardIv.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        } else if (whichIndex == 3) {
            heatPumpIv.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        } else if (whichIndex == 4) {
            oliFurnaceIv.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        } else if (whichIndex == 5) {
            dontControlHeatingIv.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        }
    }

    private void setId() {
        naturalGasFurnaceIV = findViewById(R.id.naturalGasFurnaceIV);
        electricFurnaceIv = findViewById(R.id.electricFurnaceIv);
        electricBaseBoardIv = findViewById(R.id.electricBaseBoardIv);
        heatPumpIv = findViewById(R.id.heatPumpIv);
        oliFurnaceIv = findViewById(R.id.oliFurnaceIv);
        dontControlHeatingIv = findViewById(R.id.dontControlHeatingIv);
        skipTextView = findViewById(R.id.skipTextView);
        nextButton = findViewById(R.id.nextButton);
        backIcon = findViewById(R.id.backIcon);
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(Commons.furancePostApi) ||
                apiTag.equalsIgnoreCase(furancePutApi)){
            FurnaceAuditModel furnaceAuditModel = FurnaceAuditModel.furnaceAuditModel(jsonElement);
            LutaPreferences.getInstance().getEditor().putInt(Commons.furanceId, furnaceAuditModel.id).apply();
            LutaPreferences.getInstance().getEditor().putBoolean(Commons.furnaceAdded, true).apply();

            LutaPreferences.getInstance().getEditor().putInt(Commons.airConditionId, -1).apply();

            if (isUpdateIntro){
                setResult(RESULT_OK);
                finish();
                return;
            }

            Intent intent = new Intent(this, ACControlV1.class);
            startActivityForResult(intent, 122);
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 122 && resultCode == RESULT_OK) {
            setResult(RESULT_OK);
            finish();
        }
    }
}