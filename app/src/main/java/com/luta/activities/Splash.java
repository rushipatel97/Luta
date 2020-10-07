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
                startActivity(intent);
                finish();
                return;
            }
            Intent intent = new Intent(Splash.this, WelcomeScreen.class);
            startActivity(intent);
            finish();
        }, 2000);
    }
}