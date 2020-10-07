package com.luta.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.WindowManager;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.luta.R;
import com.luta.adapters.SlidingImage_Adapter;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;

import java.util.ArrayList;
import java.util.Arrays;

import pl.pzienowicz.autoscrollviewpager.AutoScrollViewPager;

public class SignUpScreen extends AppCompatActivity {

    private ArrayList<Integer> ImagesArray = new ArrayList<>();
    private Integer[] IMAGES = {R.drawable.icon_one, R.drawable.icon_two};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup_screen);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN);

        setIds();
    }

    private void setIds() {

        TextView dontHaveAnAccount = findViewById(R.id.dontHaveAnAccount);
        TextView termsAndConditionsText = findViewById(R.id.termsAndConditionsText);
        AutoScrollViewPager viewPager = findViewById(R.id.topImageView);
        DotsIndicator dotsIndicator = findViewById(R.id.dots_indicator);

        String textDontHave = "<font color=#C3C3C3>Already have an account? </font><font color=#61D486>Login Now!</font>";
        dontHaveAnAccount.setText(Html.fromHtml(textDontHave));

        String termsAndCondi = "<font color=#C3C3C3>By signing up you agree to our </font><font color=#61D486>Terms & Conditions</font>";
        termsAndConditionsText.setText(Html.fromHtml(termsAndCondi));

        viewPager.startAutoScroll();
        viewPager.setInterval(4000);

        ImagesArray.addAll(Arrays.asList(IMAGES));

        viewPager.setAdapter(new SlidingImage_Adapter(this, ImagesArray));
        dotsIndicator.setViewPager(viewPager);

        dontHaveAnAccount.setOnClickListener(view -> {
            Intent intent = new Intent(this, LoginScreen.class);
            startActivity(intent);
        });

        termsAndConditionsText.setOnClickListener(view -> {
            Intent intent = new Intent(this, WebViewActivity.class);
            intent.putExtra("webview", 2);
            startActivity(intent);
        });
    }
}