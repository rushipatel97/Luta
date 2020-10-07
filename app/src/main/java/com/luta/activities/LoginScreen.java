package com.luta.activities;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.luta.R;
import com.luta.adapters.SlidingImage_Adapter;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;

import java.util.ArrayList;

import pl.pzienowicz.autoscrollviewpager.AutoScrollViewPager;

public class LoginScreen extends AppCompatActivity {
    ArrayList<Integer> ImagesArray = new ArrayList<Integer>();
    final Integer[] IMAGES = {R.drawable.icon_one, R.drawable.icon_two};
    private AutoScrollViewPager viewPager;
    private DotsIndicator dotsIndicator;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_screen);

        getWindow().setSoftInputMode(
                WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN
        );

        setIds();
    }

    private void setIds() {

        TextView loginButton = findViewById(R.id.signUpButtonButton);
        TextView forgotPasswordText = findViewById(R.id.forgotPasswordTextView);
        EditText emailEditText = findViewById(R.id.emailEditText);
        EditText passwordEditText = findViewById(R.id.passwordEditText);
        RelativeLayout bottomView = findViewById(R.id.bottomView);
        viewPager = findViewById(R.id.topImageView);
        dotsIndicator = findViewById(R.id.dots_indicator);

        viewPager.startAutoScroll();
        viewPager.setInterval(4000);

        for (int i = 0; i < IMAGES.length; i++)
            ImagesArray.add(IMAGES[i]);

        viewPager.setAdapter(new SlidingImage_Adapter(LoginScreen.this, ImagesArray));
        dotsIndicator.setViewPager(viewPager);

        bottomView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(LoginScreen.this, SignUpScreen.class);
                startActivity(intent);
            }
        });

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(LoginScreen.this, BottomNavigation.class);
                startActivity(intent);
            }
        });

        forgotPasswordText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showDialog(LoginScreen.this);
            }
        });

    }

    public void showDialog(Activity activity) {
        final Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.popup_forgot_password);

        TextView submit = dialog.findViewById(R.id.updateProfileText);
        final TextView cancel = dialog.findViewById(R.id.cancelText);

        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.cancel();
            }
        });

        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.cancel();
            }
        });

        dialog.show();
    }
}

