package com.luta.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.luta.R;
import com.luta.adapters.SlidingImage_Adapter;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;

import java.util.ArrayList;
import java.util.Arrays;

import pl.pzienowicz.autoscrollviewpager.AutoScrollViewPager;

public class WelcomeScreen extends AppCompatActivity {

    private ArrayList<Integer> ImagesArray = new ArrayList<>();
    private Integer[] IMAGES = {R.drawable.icon_one, R.drawable.icon_two};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome_screen);

        String authToken = LutaPreferences.getInstance().getPref().getString(Commons.authToken, "");

        if (authToken != null && !authToken.equalsIgnoreCase("")) {
            Intent intent = new Intent(WelcomeScreen.this, BottomNavigation.class);
            startActivity(intent);
            finish();
            return;
        }

        setIds();
    }

    private void setIds() {
        TextView newUserButton = findViewById(R.id.newUserButton);
        TextView exitingUserButton = findViewById(R.id.existingUserButton);
        DotsIndicator dotsIndicator = findViewById(R.id.dots_indicator);
        TextView footprintText = findViewById(R.id.footprintText);
        AutoScrollViewPager viewPager = findViewById(R.id.topImageView);

        String text = "<font color=#61D486>Energy</font> <font color=#000000>&</font> <font color=#61D486>GHG footprint</font>";
        footprintText.setText(Html.fromHtml(text));

        newUserButton.setOnClickListener(view -> {
            Intent intent = new Intent(this, SignUpScreen.class);
            startActivity(intent);
        });

        exitingUserButton.setOnClickListener(view -> {
            Intent intent = new Intent(this, LoginScreen.class);
            startActivity(intent);
        });

        viewPager.startAutoScroll();
        viewPager.setInterval(4000);

        ImagesArray.addAll(Arrays.asList(IMAGES));

        viewPager.setAdapter(new SlidingImage_Adapter(this, ImagesArray));
        dotsIndicator.setViewPager(viewPager);
    }
}