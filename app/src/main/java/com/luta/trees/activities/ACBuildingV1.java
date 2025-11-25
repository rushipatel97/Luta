package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.airPostApi;
import static com.luta.trees.utils.Commons.userId;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.AirConditionAuditModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

public class ACBuildingV1 extends BaseActivity implements ResponseInterface {

    private int whichIndex = 1;
    private ImageView oneTo5TextView;
    private ImageView sixTo10TextView;
    private ImageView elevenTo15TextView;
    private UserModel userModel;
    boolean notGranted = false;
    boolean isUpdateIntro = false;
    private AirConditionAuditModel acUpdateModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        isUpdateIntro = getIntent().getBooleanExtra("isUpdateIntro", isUpdateIntro);
        if (isUpdateIntro) {
            acUpdateModel = getIntent().getParcelableExtra("acUpdateModel");
            setTheme(R.style.LoginAppTheme);
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ac_building_type_v1);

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

        if (isUpdateIntro && acUpdateModel != null) {
            if (acUpdateModel.user_building_livein.equalsIgnoreCase("2")) {
                elevenTo15TextView.performClick();
            }else if (acUpdateModel.user_building_livein.equalsIgnoreCase("1")) {
                sixTo10TextView.performClick();
            } else {
                oneTo5TextView.performClick();
            }
        }

        nextButton.setOnClickListener(view -> {
            AirConditionAuditModel airConditionAuditModel = new AirConditionAuditModel();

            airConditionAuditModel.fk_user_id = LutaPreferences.getInstance().getPref().getInt(userId, 0);
            airConditionAuditModel.current_furnace_age = "";
            airConditionAuditModel.state_name = "";
            airConditionAuditModel.city_name = "";
            airConditionAuditModel.postal_code = "";
            airConditionAuditModel.status = "0";
            airConditionAuditModel.user_control_ac = "0";
            airConditionAuditModel.user_building_livein = String.valueOf(whichIndex);

            if (isUpdateIntro && acUpdateModel != null){
                updateAirConditionAuditById(this, acUpdateModel.id, airConditionAuditModel, airPostApi);
            }else {
                addAirConditionAudit(this, airConditionAuditModel, airPostApi);
            }
        });

        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        getUserDetailsById(this, userId, "getProfile");
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getProfile")) {
            userModel = UserModel.getUserModel(jsonElement);
        } else if (apiTag.equalsIgnoreCase(Commons.airPostApi)) {
            if (isUpdateIntro){
                setResult(RESULT_OK);
                finish();
                return;
            }

            AirConditionAuditModel airConditionAuditModel = AirConditionAuditModel.airConditionAuditModel(jsonElement);
            LutaPreferences.getInstance().getEditor().putInt(Commons.airConditionId, airConditionAuditModel.id).apply();
            LutaPreferences.getInstance().getEditor().putBoolean(Commons.acAdded, true).apply();

            Intent intent = new Intent(this, DailyGHGV1.class);
            startActivity(intent);
            finish();

            /*if (!Commons.checkLocationPermission(this)) {
                showlocation();
            } else {
                notGranted = false;
                userModel.location_permission_give = "1";
                updateUser(this, userModel, "updateUser");
            }*/
        } else if (apiTag.equalsIgnoreCase("updateUser")) {
            if (notGranted) {
                Intent intent = new Intent(this, DailyGHGV1.class);
                startActivity(intent);
            } else {
                LutaPreferences.getInstance().getEditor().putBoolean(Commons.dailyGhgAdded, true).apply();

                Intent intent = new Intent(this, AddCar.class);
                intent.putExtra("isOnBoarding", true);
                startActivity(intent);
            }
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

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == 1) {
            for (int grantResult : grantResults) {
                if (grantResult != PackageManager.PERMISSION_GRANTED) {
                    notGranted = true;
                    break;
                }
            }

            if (notGranted) {
                userModel.location_permission_give = "0";
                updateUser(this, userModel, "updateUser");
            } else {
                Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                Uri uri = Uri.fromParts("package", getPackageName(), null);
                intent.setData(uri);
                startActivityForResult(intent, 121);
            }
        }
    }

    private void showlocation() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(getString(R.string.confirm_location))
                .setCancelable(false)
                .setPositiveButton(getResources().getString(R.string.str_yes), (dialog, id) -> {
                    dialog.dismiss();

                    requestPermission();
                })
                .setNegativeButton(getResources().getString(R.string.str_no), (dialog, id) -> {
                    dialog.dismiss();

                    notGranted = true;
                    userModel.location_permission_give = "0";
                    updateUser(this, userModel, "updateUser");
                });
        AlertDialog alert = builder.create();
        alert.show();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 121) {
            if (!Commons.checkLocationPermission(this)) {
                notGranted = true;
                userModel.location_permission_give = "0";
                updateUser(this, userModel, "updateUser");
            } else {
                notGranted = false;
                userModel.location_permission_give = "1";
                updateUser(this, userModel, "updateUser");
            }
        }
    }
}