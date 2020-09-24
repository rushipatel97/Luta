package com.luta.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Html;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.asksira.loopingviewpager.LoopingViewPager;
import com.luta.R;
import com.luta.adapters.SlidingImage_Adapter;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;
import com.tmall.ultraviewpager.UltraViewPager;

import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

public class WelcomeScreen extends AppCompatActivity {
    private static int currentPage = 0;
    private static int NUM_PAGES = 0;
    ArrayList<Integer> ImagesArray = new ArrayList<Integer>();
    final Integer[] IMAGES= {R.mipmap.top,R.mipmap.top};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome_screen);

        setIds();
    }

    private void setIds(){
        Button newUserButton = findViewById(R.id.newUserButton);
        Button exitingUserButton = findViewById(R.id.existingUserButton);
        DotsIndicator dotsIndicator =findViewById(R.id.dots_indicator);
        TextView footprintText = findViewById(R.id.footprintText);
        final ViewPager viewPager = findViewById(R.id.topImageView);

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

        for(int i=0;i<IMAGES.length;i++)
            ImagesArray.add(IMAGES[i]);

        viewPager.setAdapter(new SlidingImage_Adapter(WelcomeScreen.this,ImagesArray));

        final Handler handler = new Handler();
        final Runnable Update = new Runnable() {
            public void run() {
                if (currentPage == NUM_PAGES) {
                    currentPage = 0;
                }
                viewPager.setCurrentItem(currentPage++, true);

            }
        };
        Timer swipeTimer = new Timer();
        swipeTimer.schedule(new TimerTask() {
            @Override
            public void run() {
                handler.post(Update);
            }
        }, 1000, 1000);

        dotsIndicator.setViewPager(viewPager);
    }


}
