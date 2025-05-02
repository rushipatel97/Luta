package com.luta.trees.activities;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.util.Patterns;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.trees.BuildConfig;
import com.luta.trees.R;
import com.luta.trees.adapters.SlidingImage_Adapter;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import pl.pzienowicz.autoscrollviewpager.AutoScrollViewPager;

import static com.luta.trees.utils.Commons.forgetApi;
import static com.luta.trees.utils.Commons.loginApi;
import static com.luta.trees.utils.Commons.loginApiCallForOakVilleHydro;
import static com.luta.trees.utils.Commons.showSnackbar;

import org.json.JSONObject;

public class LoginScreen extends BaseActivity implements ResponseInterface {

    private ArrayList<Integer> ImagesArray = new ArrayList<>();
    private final Integer[] IMAGES = {R.drawable.icon_one, R.drawable.icon_two};
    private Integer[] IMAGESForEcoShift = {R.drawable.solar_login_ic, R.drawable.icon_two};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_screen);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN);

        setIds();
    }

    private void setIds() {

        TextView loginButton = findViewById(R.id.signUpButtonButton);
        TextView forgotPasswordText = findViewById(R.id.forgotPasswordTextView);
        EditText emailEditText = findViewById(R.id.emailEditText);
        EditText passwordEditText = findViewById(R.id.passwordEditText);
        RelativeLayout bottomView = findViewById(R.id.bottomView);
        ImageView backImageView = findViewById(R.id.backImageView);
        ImageView passwordImageView = findViewById(R.id.passwordImageView);

        AutoScrollViewPager viewPager = findViewById(R.id.topImageView);
        DotsIndicator dotsIndicator = findViewById(R.id.dots_indicator);

        viewPager.startAutoScroll();
        viewPager.setInterval(4000);

        passwordImageView.setOnClickListener(view -> {
            if (passwordEditText.getTransformationMethod() == null) {
                passwordEditText.setTransformationMethod(new PasswordTransformationMethod());
                passwordImageView.setImageDrawable(getResources().getDrawable(R.drawable.hide_password));
            } else {
                passwordEditText.setTransformationMethod(null);
                passwordImageView.setImageDrawable(getResources().getDrawable(R.drawable.show_password));
            }
            passwordEditText.setSelection(passwordEditText.getText().toString().trim().length());
        });

        backImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        if (Commons.isEcoShiftEnable()) {
            ImagesArray.addAll(Arrays.asList(IMAGESForEcoShift));
        } else {
            ImagesArray.addAll(Arrays.asList(IMAGES));
        }


        viewPager.setAdapter(new SlidingImage_Adapter(LoginScreen.this, ImagesArray));
        dotsIndicator.setViewPager(viewPager);

        bottomView.setOnClickListener(view -> {
            if (Commons.isEcoShiftEnable()) {
                Intent intent = new Intent(this, WebViewActivity.class);
                intent.putExtra("isSignupForEcoShift", true);
                startActivity(intent);
            } else {
                Intent intent = new Intent(this, SignUpScreen.class);
                startActivity(intent);
            }


        });

        loginButton.setOnClickListener(view -> {
            String emailStr = emailEditText.getText().toString().trim();
            String passwordStr = passwordEditText.getText().toString().trim();

            if (emailStr.equalsIgnoreCase("")) {
                showSnackbar(LoginScreen.this, getString(R.string.ent_email_t), false);
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(emailStr).matches()) {
                showSnackbar(LoginScreen.this, getString(R.string.valid_email_t), false);
                return;
            }

            if (passwordStr.equalsIgnoreCase("")) {
                showSnackbar(LoginScreen.this, getString(R.string.enter_pass_text), false);
                return;
            }

            if (passwordStr.length() < 6) {
                showSnackbar(LoginScreen.this, getString(R.string.password_validation2), false);
                return;
            }

            Pattern regex = Pattern.compile("[^a-z0-9 ]", Pattern.CASE_INSENSITIVE);
            Matcher matcher = regex.matcher(passwordStr);
            if (!matcher.find()) {
                showSnackbar(LoginScreen.this, getString(R.string.password_validation), false);
                return;
            }
            if (Commons.isEcoShiftEnable()) {
                System.out.println(BuildConfig.BASE_URL);
                //signInForOakVilleHydro(this, "login_success@test.com", "Tester1234!", "oebApp", loginApiCallForOakVilleHydro);
                signInForOakVilleHydro(this, emailStr, passwordStr, "ecoshift", loginApiCallForOakVilleHydro);

               /* UserModel userModel = new UserModel();
                userModel.email_address = emailStr;
                userModel.password = String.valueOf(Math.random());
                userModel.refer_user_id = 0;
                userModel.is_verified = "1";

                signUpNewApiCall(this, userModel, "SignupApiCall");*/
            } else {
                loginApiCall(this, emailStr, passwordStr, loginApi);
            }

        });

        forgotPasswordText.setOnClickListener(v -> {
            if (Commons.isEcoShiftEnable()) {
                Intent intent = new Intent(this, WebViewActivity.class);
                intent.putExtra("isForgotPassword", true);
                startActivity(intent);
            } else {
                showDialog(this);
            }

        });

        //emailEditText.setText("nihar.patel@weisetech.com");
        //passwordEditText.setText("111111");
    }

    public void showDialog(Activity activity) {
        final Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.popup_forgot_password);

        TextView submit = dialog.findViewById(R.id.updateProfileText);
        TextView cancel = dialog.findViewById(R.id.cancelText);
        EditText emailEditText = dialog.findViewById(R.id.emailEditText);

        cancel.setOnClickListener(view -> dialog.cancel());

        submit.setOnClickListener(view -> {

            String emailEditTextStr = emailEditText.getText().toString().trim();

            if (emailEditTextStr.equalsIgnoreCase("")) {
                showSnackbar(LoginScreen.this,
                        getString(R.string.enter_email_te),
                        false);
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(emailEditTextStr).matches()) {
                showSnackbar(LoginScreen.this, getString(R.string.enter_valid_email), false);
                return;
            }

            forgotPasswordApiCall(this, emailEditTextStr, forgetApi);
            dialog.cancel();
        });

        dialog.show();
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(loginApi)) {
            parseLoginSignup(this, jsonElement, true);
        } else if (apiTag.equalsIgnoreCase(forgetApi)) {
            //String msg = Commons.getJsonString(jsonElement.getAsJsonObject(), "msg");
            Commons.showSnackbar(LoginScreen.this, getString(R.string.password_reset), true);
        } else if (apiTag.equalsIgnoreCase("resendEmail")) {
            Commons.showSnackbar(LoginScreen.this, getString(R.string.str_verification_email_has_been_resent), true);
        } else if (apiTag.equalsIgnoreCase("SignupApiCall")) {
            parseLoginSignup(this, jsonElement, true);
        } else if (apiTag.equalsIgnoreCase(loginApiCallForOakVilleHydro)) {
            try {
                // Parse the JSON string
                JSONObject jsonObject = new JSONObject(jsonElement.toString());

                // Get the user object
                JSONObject userObject = jsonObject.getJSONObject("user");
                if (!userObject.has("customerId")) {
                    showSnackbar(this, "The activation of this account is still pending, please check your email for activation link.", false);
                    return;
                }

                // Extract username and firstName
                String emailString = userObject.getString("username");
                String fullName = userObject.getString("firstName");
                String customerId = userObject.getString("customerId");

                if (emailString.contains("#")) {
                    emailString = emailString.split("#")[0];
                }
                LutaPreferences.getInstance().getEditor().putString(Commons.userName, fullName).apply();
                LutaPreferences.getInstance().getEditor().putString(Commons.fullName, fullName).apply();
                LutaPreferences.getInstance().getEditor().putString(Commons.email, emailString).apply();

                UserModel userModel = new UserModel();
                userModel.email_address = emailString;
                userModel.username = fullName;
                userModel.full_name = fullName;
                userModel.password = String.valueOf(Math.random());
                userModel.refer_user_id = 0;
                userModel.is_verified = "1";
                userModel.hydro_customer_id = customerId;

                signUpNewApiCall(this, userModel, "SignupApiCall");

            } catch (Exception e) {
                e.printStackTrace();
            }
            Log.e("getLoginResponse", "success: " + jsonElement);
        }
    }
}