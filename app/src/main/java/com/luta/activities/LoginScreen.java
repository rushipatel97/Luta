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

import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.adapters.SlidingImage_Adapter;
import com.luta.baseclass.BaseActivity;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.UserModel;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;

import java.util.ArrayList;
import java.util.Arrays;

import pl.pzienowicz.autoscrollviewpager.AutoScrollViewPager;

import static com.luta.utils.Commons.loginApi;

public class LoginScreen extends BaseActivity implements ResponseInterface {

    private ArrayList<Integer> ImagesArray = new ArrayList<>();
    private final Integer[] IMAGES = {R.drawable.icon_one, R.drawable.icon_two};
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
        EditText emailEditText = findViewById(R.id.emailEditText);
        EditText passwordEditText = findViewById(R.id.passwordEditText);

        viewPager = findViewById(R.id.topImageView);
        dotsIndicator = findViewById(R.id.dots_indicator);

        viewPager.startAutoScroll();
        viewPager.setInterval(4000);

        ImagesArray.addAll(Arrays.asList(IMAGES));

        viewPager.setAdapter(new SlidingImage_Adapter(LoginScreen.this, ImagesArray));
        dotsIndicator.setViewPager(viewPager);

        bottomView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(LoginScreen.this, SignUpScreen.class);
                startActivity(intent);
            }
        });

        loginButton.setOnClickListener(view -> {
            String emailStr = emailEditText.getText().toString().trim();
            String passwordStr = passwordEditText.getText().toString().trim();

            loginApiCall(this, emailStr, passwordStr, loginApi);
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

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(loginApi)){

            String authToken = Commons.getJsonString(jsonElement.getAsJsonObject(), "authenticationToken");

            if (authToken == null || authToken.equalsIgnoreCase("")){
                showMessage("Username and password do not match");
                return;
            }
            LutaPreferences.getInstance().getEditor().putString(Commons.authToken, authToken).apply();

            UserModel userModel = UserModel.getUserModel(jsonElement.getAsJsonObject().get("user").getAsJsonObject());

            Intent intent = new Intent(LoginScreen.this, BottomNavigation.class);
            startActivity(intent);
        }
    }
}

