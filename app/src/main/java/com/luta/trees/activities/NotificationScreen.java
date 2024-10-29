package com.luta.trees.activities;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterNotifications;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.AirConditionAuditModel;
import com.luta.trees.models.ConnectWithHydroModel;
import com.luta.trees.models.FurnaceAuditModel;
import com.luta.trees.models.NotificationsModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.models.YeartodateModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

import java.util.ArrayList;

public class NotificationScreen extends BaseActivity implements ResponseInterface {

    private RecyclerView recyclerView;
    private TextView text;
    private Boolean isVacationOn = false;
    public YeartodateModel yeartodateModel;
    public AirConditionAuditModel airConditionAuditModel;
    public FurnaceAuditModel furnaceAuditModel;
    public UserModel userModel;
    public double netImpact = 0.0;
    private Switch vacationSwitchToggle;
    private Switch energySpikeSwitchToggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notification);

        ImageView backIcon = findViewById(R.id.backIcon);
        ImageView infoVacationIcon = findViewById(R.id.infoVacationIcon);
        ImageView infoEnergySpikeIcon = findViewById(R.id.infoEnergySpikeIcon);
        vacationSwitchToggle = findViewById(R.id.vacationSwitchToggle);
        energySpikeSwitchToggle = findViewById(R.id.energySpikeSwitchToggle);
        RelativeLayout topOptionLayout = findViewById(R.id.topOptionLayout);
        backIcon.setOnClickListener(view -> finish());

        recyclerView = findViewById(R.id.recyclerView);
        text = findViewById(R.id.text);
        boolean isFromMyEnergyAlert = getIntent().getBooleanExtra("isFromMyEnergyAlert", false);

        if (isFromMyEnergyAlert) {
            TextView headerTextView = findViewById(R.id.headerTextView);
            headerTextView.setText(getResources().getString(R.string.str_my_energy_alert2));
            listAlertV1(this, Commons.listAlerts);
            topOptionLayout.setVisibility(View.VISIBLE);
            userModel = getIntent().getParcelableExtra("userModel");
        } else {
            yeartodateModel = getIntent().getParcelableExtra("yeartodateModel");
            furnaceAuditModel = getIntent().getParcelableExtra("furnaceAuditModel");
            airConditionAuditModel = getIntent().getParcelableExtra("airConditionAuditModel");
            userModel = getIntent().getParcelableExtra("userModel");
            netImpact = getIntent().getDoubleExtra("netImpact", 0);
            listAlert(this, Commons.listAlerts);
        }

        vacationSwitchToggle.setOnCheckedChangeListener((buttonView, isChecked) -> {
            // Additional actions can be performed here when the switch is toggled
            if (buttonView.isPressed()) {
                if (userModel.hasHydroPermission.equals("0") && isChecked) {
                    vacationSwitchToggle.setChecked(false);
                    openHydroPermissionDialog();
                } else {
                    String mode = isChecked ? "1" : "0";
                    getVacationMode(this, mode, "getVacationMode");
                    if (isChecked) {
                        isVacationOn = true;
                    } else {
                        isVacationOn = false;
                    }
                }


            }
        });
        energySpikeSwitchToggle.setOnCheckedChangeListener((buttonView, isChecked) -> {
            // Additional actions can be performed here when the switch is toggled
            if (buttonView.isPressed()) {
                if (userModel.hasHydroPermission.equals("0") && isChecked) {
                    energySpikeSwitchToggle.setChecked(false);
                    openHydroPermissionDialog();
                } else {
                    String mode = isChecked ? "1" : "0";
                    getEnergySpike(this, mode, "getEnergySpike");
                }

            }
        });

        infoVacationIcon.setOnClickListener(v -> {
            showAlertMessage(getResources().getString(R.string.str_vacation_mode_info));
        });

        infoEnergySpikeIcon.setOnClickListener(v -> {
            showAlertMessage(getResources().getString(R.string.str_energy_spike_info));
        });

        readallmessages(this, "");
    }

    private void openHydroPermissionDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        String message = getResources().getString(R.string.str_hydro_permission_asking);
        String buttonText = getResources().getString(R.string.str_yes);
        String buttonText2 = getResources().getString(R.string.no);

        builder.setMessage(message)
                .setCancelable(false)
                .setPositiveButton(buttonText, (dialog, id) -> {
                    dialog.dismiss();
                    setResult(RESULT_OK);
                    finish();
                })
                .setNegativeButton(buttonText2, (dialog, id) -> dialog.dismiss());
        AlertDialog alert = builder.create();
        alert.show();
    }

    private void setModeBaseOnStatus() {
        if (userModel.vacationmode_status.equals("1")) {
            vacationSwitchToggle.setChecked(true);
        } else {
            vacationSwitchToggle.setChecked(false);
        }

        if (userModel.energy_spike_alerts_status.equals("1")) {
            energySpikeSwitchToggle.setChecked(true);
        } else {
            energySpikeSwitchToggle.setChecked(false);
        }
    }

    private void showAlertMessage(String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(message)
                .setCancelable(false)
                .setPositiveButton(getResources().getString(R.string.ok), (dialog, id) -> {
                    dialog.dismiss();
                });
        AlertDialog alert = builder.create();
        alert.show();
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(Commons.listAlerts)) {
            ArrayList<NotificationsModel> notificationsModels = NotificationsModel.getNotifications(jsonElement);
            AdapterNotifications adapterNotifications = new AdapterNotifications(this, notificationsModels);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapterNotifications);

            if (notificationsModels.size() == 0) {
                text.setVisibility(View.VISIBLE);
            }
            boolean isFromMyEnergyAlert = getIntent().getBooleanExtra("isFromMyEnergyAlert", false);
            if (isFromMyEnergyAlert) {
                int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
                getUserDetailsById(this, userId, "getProfile");
            }
        } else if (apiTag.equalsIgnoreCase("getProfile")) {
            userModel = UserModel.getUserModel(jsonElement);
            setModeBaseOnStatus();
        } else if (apiTag.equalsIgnoreCase("getVacationMode")) {
            if (isVacationOn) {
                Intent intent = new Intent(this, WebViewActivity.class);
                intent.putExtra("webview", 10);
                startActivity(intent);
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        NotificationManager nMgr = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        if (nMgr != null) {
            nMgr.cancelAll();
        }
    }
}