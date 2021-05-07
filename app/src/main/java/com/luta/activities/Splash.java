package com.luta.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

import com.luta.R;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;

public class Splash extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        new Handler().postDelayed(() -> {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");


            if (authToken != null && !authToken.equalsIgnoreCase("")) {
                Intent intent = new Intent(this, BottomNavigation.class);
                if (getIntent().getExtras() != null && getIntent().getExtras().containsKey("notification_id")) {
                    intent = getHomeIntent(intent);
                } else if (getIntent().getExtras() != null && getIntent().getStringExtra("notification_id") != null) {
                    intent = getHomeIntent(intent);
                }
                startActivity(intent);
                finish();
                return;
            }
            Intent intent = new Intent(Splash.this, WelcomeScreen.class);
            startActivity(intent);
            finish();
        }, 2000);
    }

    private Intent getHomeIntent(Intent home) {
        home.putExtra("fromNotification", true);
        home.putExtra("notification_id", getIntent().getExtras().get("notification_id").toString());
        home.putExtra("alert_id", getIntent().getExtras().get("alert_id").toString());
        home.putExtra("notifyType", isQuestion());
        return home;
    }

    private boolean isQuestion() {
        if (getIntent().getExtras() != null && (getIntent().hasExtra("notification_type"))) {
            String nType = getIntent().getExtras().getString("notification_type");
            if (nType != null) {
                return nType.equalsIgnoreCase("9") ||
                        nType.equalsIgnoreCase("10") ||
                        nType.equalsIgnoreCase("11") ||
                        nType.equalsIgnoreCase("12");
            }
        } else if (getIntent().getExtras().containsKey("notifyType")) {
            return getIntent().getBooleanExtra("notifyType", false);
        }
        return false;
    }
}