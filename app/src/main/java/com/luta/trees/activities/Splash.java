package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.demoVideoUrl;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.luta.trees.BuildConfig;
import com.luta.trees.R;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

public class Splash extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        ImageView logoIv = findViewById(R.id.logoIv);

        logoIv.setImageDrawable(getResources().getDrawable(R.drawable.treecanada_logo));
        if (Commons.getSystemLanguage().equalsIgnoreCase("fr")) {
            logoIv.setImageDrawable(getResources().getDrawable(R.drawable.treecanada_logoforfrench));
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
                if (BuildConfig.FLAVOR.equals("Rogers")) {
                    boolean isOnBoardingVideoComplete = LutaPreferences.getInstance().getPref().getBoolean(Commons.isOnBoardingVideoComplete, false);
                    if (!isOnBoardingVideoComplete) {
                        Intent intent = new Intent(this, VideoScreen.class);
                        intent.putExtra("url", demoVideoUrl);
                        intent.putExtra("isFromOnBoarding", true);
                        startActivity(intent);
                        finish();
                        return;
                    }

                    boolean isOnBoardingQuestionComplete = LutaPreferences.getInstance().getPref().getBoolean(Commons.isOnBoardingQuestionComplete, false);
                    if (!isOnBoardingQuestionComplete) {
                        Intent intent = new Intent(this, OnBoardingQuestionsScreen.class);
                        startActivity(intent);
                        finish();
                        return;
                    }
                } else {
                    boolean userInfoAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.userInfoAdded, false);
                    if (!userInfoAdded) {
                        Intent intent = new Intent(this, UserInformationScreen.class);
                        startActivity(intent);
                        finish();
                        return;
                    }
                }

                // comment by Parth

                /*boolean furnaceAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.furnaceAdded, false);
                boolean acAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.acAdded, false);
                boolean dailyGhgAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.dailyGhgAdded, false);
                boolean flightAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.flightAdded, false);
                boolean foodAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.foodAdded, false);
                boolean userInfoAdded = LutaPreferences.getInstance().getPref().getBoolean(Commons.userInfoAdded, false);

                if (!userInfoAdded) {
                    Intent intent = new Intent(this, UserInformationScreen.class);
                    startActivity(intent);
                    finish();
                    return;
                }

                if (!furnaceAdded) {
                    Intent intent = new Intent(this, FurnaceControlV1.class);
                    startActivity(intent);
                    finish();
                    return;
                }

                if (!acAdded) {
                    Intent intent = new Intent(this, ACControlV1.class);
                    startActivity(intent);
                    finish();
                    return;
                }

                if (!dailyGhgAdded) {
                    Intent intent = new Intent(this, DailyGHGV1.class);
                    startActivity(intent);
                    finish();
                    return;
                }

                if (!foodAdded) {
                    Intent intent = new Intent(this, FoodControlV1.class);
                    startActivity(intent);
                    finish();
                    return;
                }*/
                /*if (!flightAdded) {
                    Intent intent = new Intent(this, FlightControlV1.class);
                    startActivity(intent);
                    finish();
                    return;
                }*/

                Intent intent = new Intent(this, RBCHomeScreen.class);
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
        return home;
    }

    private boolean isQuestion() {
        if (getIntent().getExtras() != null && (getIntent().hasExtra("notification_type"))) {
            String nType = getIntent().getExtras().getString("notification_type");
            if (nType != null) {
                return nType.equalsIgnoreCase("9") || nType.equalsIgnoreCase("10") || nType.equalsIgnoreCase("11") || nType.equalsIgnoreCase("12") || nType.equalsIgnoreCase("13") || nType.equalsIgnoreCase("17") || nType.equalsIgnoreCase("18") || nType.equalsIgnoreCase("19") || nType.equalsIgnoreCase("20") || nType.equalsIgnoreCase("21") || nType.equalsIgnoreCase("26") || nType.equalsIgnoreCase("27") || nType.equalsIgnoreCase("28");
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