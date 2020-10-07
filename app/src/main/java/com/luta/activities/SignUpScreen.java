package com.luta.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.luta.R;
import com.luta.adapters.SlidingImage_Adapter;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;

import java.util.ArrayList;

import pl.pzienowicz.autoscrollviewpager.AutoScrollViewPager;

public class SignUpScreen extends AppCompatActivity {
    ArrayList<Integer> ImagesArray = new ArrayList<Integer>();
    final Integer[] IMAGES = {R.drawable.icon_one, R.drawable.icon_two};
    private AutoScrollViewPager viewPager;
    private DotsIndicator dotsIndicator;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup_screen);

        getWindow().setSoftInputMode(
                WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN
        );
        setIds();
    }
    private void setIds(){

        TextView dontHaveAnAccount = findViewById(R.id.dontHaveAnAccount);
        TextView termsAndConditionsText = findViewById(R.id.termsAndConditionsText);
        viewPager = findViewById(R.id.topImageView);
        dotsIndicator = findViewById(R.id.dots_indicator);

        String textDontHave = "<font color=#C3C3C3>Already have an account? </font><font color=#61D486>Login Now!</font>";
        dontHaveAnAccount.setText(Html.fromHtml(textDontHave));

        String termsAndCondi = "<font color=#C3C3C3>By signing up you agree to our </font><font color=#61D486>Terms & Conditions</font>";
        termsAndConditionsText.setText(Html.fromHtml(termsAndCondi));

        viewPager.startAutoScroll();
        viewPager.setInterval(4000);

        for (int i = 0; i < IMAGES.length; i++)
            ImagesArray.add(IMAGES[i]);

        viewPager.setAdapter(new SlidingImage_Adapter(SignUpScreen.this,ImagesArray));
        dotsIndicator.setViewPager(viewPager);

        dontHaveAnAccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SignUpScreen.this,LoginScreen.class);
                startActivity(intent);
            }
        });

        termsAndConditionsText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SignUpScreen.this, WebViewActivity.class);
                intent.putExtra("webview",2);
                startActivity(intent);

            }
        });

    }
}
