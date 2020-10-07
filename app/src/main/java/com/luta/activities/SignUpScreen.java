package com.luta.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.util.Patterns;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;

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

import static com.luta.utils.Commons.signupApi;

public class SignUpScreen extends BaseActivity implements ResponseInterface {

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
        TextView signUpButtonButton = findViewById(R.id.signUpButtonButton);
        EditText userNameEditText = findViewById(R.id.userNameEditText);
        EditText emailEditText = findViewById(R.id.emailEditText);
        EditText passwordEditText = findViewById(R.id.passwordEditText);
        EditText postalCodeEditText = findViewById(R.id.postalCodeEditText);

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

        signUpButtonButton.setOnClickListener(view -> {

            String userNameStr = userNameEditText.getText().toString().trim();
            String emailStr = emailEditText.getText().toString().trim();
            String passwordStr = passwordEditText.getText().toString().trim();
            String postalStr = postalCodeEditText.getText().toString().trim();

            if (userNameStr.equalsIgnoreCase("")) {
                showMessage("Please enter username");
                return;
            }

            if (emailStr.equalsIgnoreCase("")) {
                showMessage("Please enter email address");
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(emailStr).matches()) {
                showMessage("Please enter valid email address");
                return;
            }

            if (passwordStr.equalsIgnoreCase("")) {
                showMessage("Please enter password");
                return;
            }

            if (postalStr.equalsIgnoreCase("")) {
                showMessage("Please enter postal code");
                return;
            }

            UserModel userModel = new UserModel();
            userModel.full_name = userNameStr;
            userModel.profile_image = "";
            userModel.email_address = emailStr;
            userModel.postalcode = postalStr;
            userModel.password = passwordStr;

            signUpApiCall(this, userModel, signupApi);
        });
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(signupApi)) {
            String authToken = Commons.getJsonString(jsonElement.getAsJsonObject(), "authenticationToken");

            if (authToken == null || authToken.equalsIgnoreCase("")) {
                showMessage("Something went wrong");
                return;
            }

            UserModel userModel = UserModel.getUserModel(jsonElement.getAsJsonObject().get("user").getAsJsonObject());
            LutaPreferences.getInstance().getEditor().putString(Commons.authToken, authToken).apply();
            LutaPreferences.getInstance().getEditor().putString(Commons.userName, userModel.username).apply();

            Intent intent = new Intent(this, BottomNavigation.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        }
    }
}