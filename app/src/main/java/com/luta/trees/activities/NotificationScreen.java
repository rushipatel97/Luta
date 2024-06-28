package com.luta.trees.activities;

import android.app.NotificationManager;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterNotifications;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.AirConditionAuditModel;
import com.luta.trees.models.FurnaceAuditModel;
import com.luta.trees.models.NotificationsModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.models.YeartodateModel;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class NotificationScreen extends BaseActivity implements ResponseInterface {

    private RecyclerView recyclerView;
    private TextView text;
    public YeartodateModel yeartodateModel;
    public AirConditionAuditModel airConditionAuditModel;
    public FurnaceAuditModel furnaceAuditModel;
    public UserModel userModel;
    public double netImpact = 0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notification);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        recyclerView = findViewById(R.id.recyclerView);
        text = findViewById(R.id.text);
        boolean isFromMyEnergyAlert = getIntent().getBooleanExtra("isFromMyEnergyAlert", false);

        if (isFromMyEnergyAlert) {
            TextView headerTextView = findViewById(R.id.headerTextView);
            headerTextView.setText(getResources().getString(R.string.str_my_energy_alert2));
            listAlertV1(this, Commons.listAlerts);
        } else {
            yeartodateModel = getIntent().getParcelableExtra("yeartodateModel");
            furnaceAuditModel = getIntent().getParcelableExtra("furnaceAuditModel");
            airConditionAuditModel = getIntent().getParcelableExtra("airConditionAuditModel");
            userModel = getIntent().getParcelableExtra("userModel");
            netImpact = getIntent().getDoubleExtra("netImpact", 0);
            listAlert(this, Commons.listAlerts);
        }

        readallmessages(this, "");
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