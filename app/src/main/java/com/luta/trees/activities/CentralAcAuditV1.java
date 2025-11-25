package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.airPostApi;
import static com.luta.trees.utils.Commons.airconditionPutApi;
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

public class CentralAcAuditV1 extends BaseActivity implements ResponseInterface {

    private ImageView oneTo5TextView, sixTo10TextView, elevenTo15TextView, fifteenPlusText;
    private int furanceAge = 0;
    private String stateName;
    private String cityName;
    private UserModel userModel;
    boolean notGranted = false;
    boolean isUpdateIntro = false;
    private AirConditionAuditModel acUpdateModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        isUpdateIntro = getIntent().getBooleanExtra("isUpdateIntro", false);
        if (isUpdateIntro) {
            acUpdateModel = getIntent().getParcelableExtra("acUpdateModel");
            setTheme(R.style.LoginAppTheme);
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ac_audit_age_v1);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        stateName = getIntent().getStringExtra("stateName");
        cityName = getIntent().getStringExtra("cityName");

        setIds();
    }

    private void setIds() {
        oneTo5TextView = findViewById(R.id.oneTo5TextView);
        sixTo10TextView = findViewById(R.id.sixTo10TextView);
        elevenTo15TextView = findViewById(R.id.elevenTo15TextView);
        fifteenPlusText = findViewById(R.id.fifteenPlusText);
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
        nextButton.setOnClickListener(view -> {

            AirConditionAuditModel airConditionAuditModel = new AirConditionAuditModel();

            airConditionAuditModel.fk_user_id = LutaPreferences.getInstance().getPref().getInt(userId, 0);
            airConditionAuditModel.current_furnace_age = String.valueOf(furanceAge);
            airConditionAuditModel.state_name = stateName;
            airConditionAuditModel.city_name = cityName;
            airConditionAuditModel.postal_code = "";
            airConditionAuditModel.status = "0";
            airConditionAuditModel.user_control_ac = "1";
            airConditionAuditModel.user_building_livein = "";

            if (isUpdateIntro && acUpdateModel != null) {
                updateAirConditionAuditById(this, acUpdateModel.id, airConditionAuditModel, airPostApi);
            } else {
                addAirConditionAudit(this, airConditionAuditModel, airPostApi);
            }
        });

        oneTo5TextView.setOnClickListener(view -> setRadioButtons(0));

        sixTo10TextView.setOnClickListener(view -> setRadioButtons(1));

        elevenTo15TextView.setOnClickListener(view -> setRadioButtons(2));

        fifteenPlusText.setOnClickListener(view -> setRadioButtons(3));

        if (isUpdateIntro && acUpdateModel != null) {
            setRadioButtons(acUpdateModel.current_furnace_age.equalsIgnoreCase("") ? 0 : Integer.parseInt(acUpdateModel.current_furnace_age));
        }

        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        getUserDetailsById(this, userId, "getProfile");
    }

    private void setRadioButtons(int i) {
        furanceAge = i;

        oneTo5TextView.setImageResource(R.drawable.unselected_radio_button);
        sixTo10TextView.setImageResource(R.drawable.unselected_radio_button);
        elevenTo15TextView.setImageResource(R.drawable.unselected_radio_button);
        fifteenPlusText.setImageResource(R.drawable.unselected_radio_button);

        if (i == 0) {
            oneTo5TextView.setImageResource(R.drawable.selected_radio_button);
        } else if (i == 1) {
            sixTo10TextView.setImageResource(R.drawable.selected_radio_button);
        } else if (i == 2) {
            elevenTo15TextView.setImageResource(R.drawable.selected_radio_button);
        } else if (i == 3) {
            fifteenPlusText.setImageResource(R.drawable.selected_radio_button);
        }
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getProfile")) {
            userModel = UserModel.getUserModel(jsonElement);
        } else if (apiTag.equalsIgnoreCase(airPostApi) || apiTag.equalsIgnoreCase(airconditionPutApi)) {

            if (isUpdateIntro) {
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