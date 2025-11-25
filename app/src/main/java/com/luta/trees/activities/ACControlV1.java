package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.airPostApi;
import static com.luta.trees.utils.Commons.userId;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.AirConditionAuditModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

public class ACControlV1 extends BaseActivity implements ResponseInterface {

    private int whichIndex = 1;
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
        setContentView(R.layout.ac_control_v1);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        ImageView oneTo5TextView = findViewById(R.id.oneTo5TextView);
        ImageView sixTo10TextView = findViewById(R.id.sixTo10TextView);
        ImageView sixTo11TextView = findViewById(R.id.sixTo11TextView);
        TextView nextButton = findViewById(R.id.nextButton);
        ImageView infoTextView = findViewById(R.id.infoTextView);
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
            whichIndex = 1;
            setView(oneTo5TextView, sixTo10TextView, sixTo11TextView);
        });

        sixTo10TextView.setOnClickListener(view -> {
            whichIndex = 0;
            setView(sixTo10TextView, oneTo5TextView, sixTo11TextView);
        });

        sixTo11TextView.setOnClickListener(view -> {
            whichIndex = 2;
            setView(sixTo11TextView, sixTo10TextView, oneTo5TextView);
        });

        infoTextView.setOnClickListener(view -> {
            showDialogForNo();
        });

        if (isUpdateIntro && acUpdateModel != null) {
            if (acUpdateModel.user_control_ac.equalsIgnoreCase("2")) {
                sixTo11TextView.performClick();
            } else if (acUpdateModel.user_control_ac.equalsIgnoreCase("1")) {
                oneTo5TextView.performClick();
            } else {
                sixTo10TextView.performClick();
            }
        }

        nextButton.setOnClickListener(view -> {
            if (whichIndex == 2) {
                AirConditionAuditModel airConditionAuditModel = new AirConditionAuditModel();

                airConditionAuditModel.fk_user_id = LutaPreferences.getInstance().getPref().getInt(userId, 0);
                airConditionAuditModel.current_furnace_age = "";
                airConditionAuditModel.state_name = "";
                airConditionAuditModel.city_name = "";
                airConditionAuditModel.postal_code = "";
                airConditionAuditModel.status = "0";
                airConditionAuditModel.user_control_ac = "2";
                airConditionAuditModel.user_building_livein = "";

                if (isUpdateIntro && acUpdateModel != null) {
                    updateAirConditionAuditById(this, acUpdateModel.id, airConditionAuditModel, airPostApi);
                } else {
                    addAirConditionAudit(this, airConditionAuditModel, airPostApi);
                }
            } else if (whichIndex == 1) {
                String province = LutaPreferences.getInstance().getPref().getString(Commons.province, "");

                Intent intent = new Intent(this, CentralAcAuditV1.class);
                //Intent intent = new Intent(this, ACAddressV1.class);
                intent.putExtra("stateName", province);
                intent.putExtra("cityName", "");
                intent.putExtra("isUpdateIntro", isUpdateIntro);
                intent.putExtra("acUpdateModel", acUpdateModel);
                startActivityForResult(intent, 122);
            } else {
                boolean furnaceBuilding = LutaPreferences.getInstance().getPref().getBoolean(Commons.furnaceBuilding, false);

                if (furnaceBuilding && !isUpdateIntro) {
                    int index = LutaPreferences.getInstance().getPref().getInt(Commons.furnaceBuildingIndex, 0);
                    AirConditionAuditModel airConditionAuditModel = new AirConditionAuditModel();

                    airConditionAuditModel.fk_user_id = LutaPreferences.getInstance().getPref().getInt(userId, 0);
                    airConditionAuditModel.current_furnace_age = "";
                    airConditionAuditModel.state_name = "";
                    airConditionAuditModel.city_name = "";
                    airConditionAuditModel.postal_code = "";
                    airConditionAuditModel.status = "0";
                    airConditionAuditModel.user_control_ac = "0";
                    airConditionAuditModel.user_building_livein = String.valueOf(index);

                    addAirConditionAudit(this, airConditionAuditModel, airPostApi);
                } else {
                    Intent intent = new Intent(this, ACBuildingV1.class);
                    intent.putExtra("isUpdateIntro", isUpdateIntro);
                    intent.putExtra("acUpdateModel", acUpdateModel);
                    startActivityForResult(intent, 122);
                }
            }
        });

        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        getUserDetailsById(this, userId, "getProfile");
    }

    private void setView(ImageView imageView, ImageView unselected, ImageView unselected2) {
        imageView.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        unselected.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
        unselected2.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
    }

    public void showDialogForNo() {
        BottomSheetDialog changePwBottomSheet = new BottomSheetDialog(this, R.style.DialogStyle);
        changePwBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);

        View bottomSheetView = getLayoutInflater().inflate(R.layout.dialog_info_no, null);
        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        closeImageView.setOnClickListener(view -> {
            changePwBottomSheet.dismiss();
        });

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getProfile")) {
            userModel = UserModel.getUserModel(jsonElement);
        } else if (apiTag.equalsIgnoreCase(Commons.airPostApi)) {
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
        } else if (requestCode == 122 && resultCode == RESULT_OK) {
            setResult(RESULT_OK);
            finish();
        }
    }
}