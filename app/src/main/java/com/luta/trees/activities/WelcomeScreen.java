package com.luta.trees.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.dynamiclinks.FirebaseDynamicLinks;
import com.luta.trees.R;
import com.luta.trees.adapters.SlidingImage_Adapter;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;

import java.util.ArrayList;
import java.util.Arrays;

import pl.pzienowicz.autoscrollviewpager.AutoScrollViewPager;

public class WelcomeScreen extends AppCompatActivity {

    private ArrayList<Integer> ImagesArray = new ArrayList<>();
    private Integer[] IMAGES = {R.drawable.icon_one, R.drawable.icon_two};
    private Integer[] IMAGESForEcoShift = {R.drawable.solar_login_ic, R.drawable.icon_two};
    private String deepLinkStr = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome_screen);

        FirebaseDynamicLinks.getInstance()
                .getDynamicLink(getIntent())
                .addOnSuccessListener(this, pendingDynamicLinkData -> {
                    // Get deep link from result (may be null if no link is found)
                    if (pendingDynamicLinkData != null) {
                        deepLinkStr = pendingDynamicLinkData.getLink().toString();

                        if (deepLinkStr.contains("uid=")) {
                            int userId = Integer.parseInt(deepLinkStr.split("uid=", 2)[1]);
                            LutaPreferences.getInstance().getEditor().putInt(Commons.deepLink, userId).apply();
                        } else if (deepLinkStr.contains("questionId=")) {
                            String questionId = deepLinkStr.split("questionId=", 2)[1].split("&answerId=", 2)[0];

                            Intent intent = new Intent(WelcomeScreen.this, AnswersScreen.class);
                            intent.putExtra("isDynamicLink", true);
                            intent.putExtra("questionId", Integer.parseInt(questionId));
                            startActivity(intent);
                        } else if (deepLinkStr.contains("certificate_url=")) {
                            String questionId = deepLinkStr.split("certificate_url=", 2)[1];

                            Intent intent = new Intent(WelcomeScreen.this, WebViewActivity.class);
                            intent.putExtra("webview", 22);
                            intent.putExtra("url", questionId);
                            intent.putExtra("isDynamicLink", true);
                            startActivity(intent);
                        }

                    }
                })
                .addOnFailureListener(this, e -> {

                });

        setIds();
    }

    private void setIds() {
        TextView newUserButton = findViewById(R.id.newUserButton);
        TextView exitingUserButton = findViewById(R.id.existingUserButton);
        DotsIndicator dotsIndicator = findViewById(R.id.dots_indicator);
        TextView footprintText = findViewById(R.id.footprintText);
        TextView yourToolTextView = findViewById(R.id.yourToolTextView);
        TextView esgEngager = findViewById(R.id.esgEngager);
        ImageView lutaText = findViewById(R.id.lutaText);
        AutoScrollViewPager viewPager = findViewById(R.id.topImageView);

        String text = "<font color=#0150A5>" + getString(R.string.energy) + "</font> <font color=#000000>&</font> <font color=#0150A5>" + getString(R.string.ghg_footprint) + "</font>";
        footprintText.setText(Html.fromHtml(text));

        if (!Commons.isRogersEnable()) {
            esgEngager.setVisibility(View.GONE);
        }
        if (!Commons.isRogersEnable() && !Commons.isEcoShiftEnable()) {
            exitingUserButton.setVisibility(View.VISIBLE);
            yourToolTextView.setVisibility(View.VISIBLE);
        }

        lutaText.setImageDrawable(getResources().getDrawable(R.drawable.treecanada_logo));

        if (Commons.getSystemLanguage().equalsIgnoreCase("fr")) {
            lutaText.setImageDrawable(getResources().getDrawable(R.drawable.treecanada_logoforfrench));
        }
        newUserButton.setOnClickListener(view -> {
            if (Commons.isRogersEnable()) {
                Intent intent = new Intent(this, WebViewActivity.class);
                intent.putExtra("isSSOLogin", true);
                startActivity(intent);
            } else if (Commons.isEcoShiftEnable()) {
               /* LutaPreferences.getInstance().getEditor().putString(Commons.authToken, "7d3d756ea1b107aace2618eae2750e98").apply();
                Intent intent = new Intent(this, OnBoardingIntroActivity.class);
                startActivity(intent);*/
                Intent intent = new Intent(this, LoginScreen.class);
                startActivity(intent);
            } else {
                Intent intent = new Intent(this, SignUpScreen.class);
                startActivity(intent);
            }
            /*Intent intent = new Intent(this, SignUpScreen.class);
            startActivity(intent);*/
        });

        exitingUserButton.setOnClickListener(view -> {
            if (Commons.isEcoShiftEnable()) {
                Intent intent = new Intent(this, WebViewActivity.class);
                intent.putExtra("isSignupForEcoShift", true);
                startActivity(intent);
            } else if (Commons.isRogersEnable()) {
                Intent intent = new Intent(this, SignUpScreen.class);
                startActivity(intent);
            } else {
                Intent intent = new Intent(this, LoginScreen.class);
                startActivity(intent);
            }

           /* Intent intent = new Intent(this, LoginScreen.class);
            startActivity(intent);*/
        });

        if (Commons.isEcoShiftEnable()) {
            viewPager.startAutoScroll();
            viewPager.setInterval(4000);

            ImagesArray.addAll(Arrays.asList(IMAGESForEcoShift));

            viewPager.setAdapter(new SlidingImage_Adapter(this, ImagesArray));
            dotsIndicator.setViewPager(viewPager);
        }


    }
}