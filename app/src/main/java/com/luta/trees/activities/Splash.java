package com.luta.trees.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.luta.trees.R;
import com.luta.trees.models.CustomerModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

public class Splash extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        ImageView logoIv = findViewById(R.id.logoIv);

        LutaPreferences.getInstance().getEditor().putBoolean(Commons.isOnBoardingVideoComplete, true);
        logoIv.setImageDrawable(getResources().getDrawable(R.drawable.treecanada_logo));
        if (Commons.getSystemLanguage().equalsIgnoreCase("fr")) {
            logoIv.setImageDrawable(getResources().getDrawable(R.drawable.treecanada_logoforfrench));
        }
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                CustomerModel saved = LutaPreferences.getInstance().getCustomer();
                Glide.with(this)
                        .load(saved.app_style.branding_logo)
                        .diskCacheStrategy(DiskCacheStrategy.ALL)
                        .into(logoIv);
            } else {
                // ⚠️ No customer data saved yet
                Log.d("Prefs", "No valid customer data found");
            }
        }
        new Handler().postDelayed(() -> {
            String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");

            boolean isIntroScreenSeen = LutaPreferences.getInstance().getPref().getBoolean(Commons.isIntroScreenSeen, false);

            if (!isIntroScreenSeen) {
                Intent intent = new Intent(this, IntroScreens.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
                return;
            } else if (authToken != null && !authToken.equalsIgnoreCase("")) {
                if (Commons.isRogersEnable()) {
                    boolean isOnBoardingQuestionComplete = LutaPreferences.getInstance().getPref().getBoolean(Commons.isOnBoardingQuestionComplete, false);
                    if (!isOnBoardingQuestionComplete) {
                        Intent intent = new Intent(this, OnBoardingQuestionsScreen.class);
                        startActivity(intent);
                        finish();
                        return;
                    }
                }

                Intent intent = new Intent(this, HomeScreen.class);
                if (getIntent().getExtras() != null && getIntent().getExtras().containsKey("notification_id")) {
                    intent = getHomeIntent(intent);
                } else if (getIntent().getExtras() != null && getIntent().getStringExtra("notification_id") != null) {
                    intent = getHomeIntent(intent);
                }
                startActivity(intent);
                finish();
                return;
            }
            if (Commons.isLutaDemoEnable()) {
                Intent intent = new Intent(Splash.this, LutaDemoSplashActivity.class);
                startActivity(intent);
                finish();
                return;

            }
            Intent intent = new Intent(Splash.this, WelcomeScreen.class);
            startActivity(intent);
            finish();
        }, 2000);
        // bellow code for get Key Hashes
       /* try {
            PackageInfo info = getPackageManager().getPackageInfo(
                    "com.luta.trees",
                    PackageManager.GET_SIGNATURES);
            for (Signature signature : info.signatures) {
                MessageDigest md = MessageDigest.getInstance("SHA");
                md.update(signature.toByteArray());
                String hashkey=Base64.encodeToString(md.digest(), Base64.DEFAULT);
                Log.d("KeyHash:", Base64.encodeToString(md.digest(), Base64.DEFAULT));
            }
        } catch (PackageManager.NameNotFoundException e) {

        } catch (NoSuchAlgorithmException e) {

        }*/
    }

    private Intent getHomeIntent(Intent home) {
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
        home.putExtra("isChallenge", isChallenge());
        return home;
    }

    private boolean isQuestion() {
        if (getIntent().getExtras() != null && (getIntent().hasExtra("notification_type"))) {
            String nType = getIntent().getExtras().getString("notification_type");
            if (nType != null) {
                return nType.equalsIgnoreCase("9") || nType.equalsIgnoreCase("10") || nType.equalsIgnoreCase("11") || nType.equalsIgnoreCase("12") || nType.equalsIgnoreCase("13") || nType.equalsIgnoreCase("16")|| nType.equalsIgnoreCase("17") || nType.equalsIgnoreCase("18") || nType.equalsIgnoreCase("19") || nType.equalsIgnoreCase("20") || nType.equalsIgnoreCase("21") || nType.equalsIgnoreCase("26") || nType.equalsIgnoreCase("27") || nType.equalsIgnoreCase("28");
            }
        } else if (getIntent().getExtras().containsKey("notifyType")) {
            return getIntent().getBooleanExtra("notifyType", false);
        }
        return false;
    }

    private boolean isChallenge() {
        if (getIntent().getExtras() != null && (getIntent().hasExtra("isChallenge"))) {
            return getIntent().getBooleanExtra("isChallenge", false);
        } else {
            return false;
        }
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