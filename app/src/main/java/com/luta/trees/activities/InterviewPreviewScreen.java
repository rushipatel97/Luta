package com.luta.trees.activities;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

public class InterviewPreviewScreen extends BaseActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.interview_preview_screens);

        TextView startTextView = findViewById(R.id.startTextView);
        TextView skipTextView = findViewById(R.id.skipTextView);
        ImageView imageView = findViewById(R.id.imageView);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                startTextView.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
            }
        }
        imageView.setImageDrawable(getResources().getDrawable(R.drawable.treecanada_logo));

        if (Commons.getSystemLanguage().equalsIgnoreCase("fr")) {
            imageView.setImageDrawable(getResources().getDrawable(R.drawable.treecanada_logoforfrench));
        }
        if (Commons.isRogersEnable() || Commons.isLutaDemoEnable()) {
            skipTextView.setOnClickListener(view ->
                    finish());

            startTextView.setOnClickListener(view -> {
                //Intent intent = new Intent(this, FurnaceControlV1.class);
                Intent intent = new Intent(this, FurnaceCalculator.class);
                startActivity(intent);
                finish();
           /* Intent intent = new Intent(this, RBCHomeScreen.class);
            if (getIntent().getExtras() != null && getIntent().getExtras().containsKey("notification_id")) {
                intent = getHomeIntent(intent);
            } else if (getIntent().getExtras() != null && getIntent().getStringExtra("notification_id") != null) {
                intent = getHomeIntent(intent);
            }
            startActivity(intent);
            finish();*/
                return;
                // comment by Parth
           /* Intent intent = new Intent(InterviewPreviewScreen.this, UserInformationScreen.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();*/
            });
        } else {
            skipTextView.setOnClickListener(view -> {
                Intent intent = new Intent(this, FurnaceCalculator.class);
                startActivity(intent);
                finish();
            });
        }
    }

    public Intent getHomeIntent(Intent home) {
        home.putExtra("fromNotification", true);
        home.putExtra("notification_id", getIntent().getExtras().get("notification_id").toString());
        if (getIntent().getExtras().get("alert_id") != null) {
            home.putExtra("alert_id", getIntent().getExtras().get("alert_id").toString());
        }
        home.putExtra("notifyType", isQuestion());
        if (getIntent().getExtras() != null && (getIntent().hasExtra("notification_type"))) {
            String nType = getIntent().getExtras().getString("notification_type");
            if (nType != null) {
                home.putExtra("type", nType);
            } else {
                home.putExtra("type", "");
            }
        } else {
            home.putExtra("type", "");
        }
        home.putExtra("followUser", isFollowUser());
        return home;
    }

    private boolean isQuestion() {
        if (getIntent().getExtras() != null && (getIntent().hasExtra("notification_type"))) {
            String nType = getIntent().getExtras().getString("notification_type");
            if (nType != null) {
                return nType.equalsIgnoreCase("9") || nType.equalsIgnoreCase("10") || nType.equalsIgnoreCase("11") || nType.equalsIgnoreCase("12") || nType.equalsIgnoreCase("13") || nType.equalsIgnoreCase("17") || nType.equalsIgnoreCase("18") || nType.equalsIgnoreCase("19") || nType.equalsIgnoreCase("20") || nType.equalsIgnoreCase("21")
                        || nType.equalsIgnoreCase("26") || nType.equalsIgnoreCase("27") || nType.equalsIgnoreCase("28");
            }
        } else if (getIntent().getExtras().containsKey("notifyType")) {
            return getIntent().getBooleanExtra("notifyType", false);
        }
        return false;
    }

    private boolean isFollowUser() {
        if (getIntent().getExtras() != null && (getIntent().hasExtra("notification_type"))) {
            String nType = getIntent().getExtras().getString("notification_type");
            if (nType != null) {
                return nType.equalsIgnoreCase("13");
            }
        }
        return false;
    }
}