package com.luta.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.luta.R;
import com.luta.adapters.SlidingImage_Adapter;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;

import java.util.ArrayList;

import pl.pzienowicz.autoscrollviewpager.AutoScrollViewPager;

public class WelcomeScreen extends AppCompatActivity {
    private static int currentPage = 0;
    private static int NUM_PAGES = 0;
    ArrayList<Integer> ImagesArray = new ArrayList<Integer>();
    final Integer[] IMAGES = {R.mipmap.top, R.mipmap.top};
    private AutoScrollViewPager viewPager;
    private DotsIndicator dotsIndicator;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome_screen);

        setIds();
    }

    private void setIds() {
        Button newUserButton = findViewById(R.id.newUserButton);
        Button exitingUserButton = findViewById(R.id.existingUserButton);
        dotsIndicator = findViewById(R.id.dots_indicator);
        TextView footprintText = findViewById(R.id.footprintText);
        viewPager = findViewById(R.id.topImageView);

        String text = "<font color=#61D486>Energy</font> <font color=#000000>&</font> <font color=#61D486>GHG footprint</font>";
        footprintText.setText(Html.fromHtml(text));

        newUserButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(WelcomeScreen.this, SignUpScreen.class);
                startActivity(intent);
            }
        });

        exitingUserButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(WelcomeScreen.this, LoginScreen.class);
                startActivity(intent);
            }
        });

        viewPager.startAutoScroll();
        viewPager.setInterval(4000);

        for (int i = 0; i < IMAGES.length; i++)
            ImagesArray.add(IMAGES[i]);

        viewPager.setAdapter(new SlidingImage_Adapter(WelcomeScreen.this,ImagesArray));
        dotsIndicator.setViewPager(viewPager);
    }

}
