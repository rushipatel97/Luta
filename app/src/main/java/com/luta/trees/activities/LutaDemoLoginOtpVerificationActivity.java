package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.loginOTPVerify;
import static com.luta.trees.utils.Commons.showSnackbar;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.CustomerModel;
import com.luta.trees.utils.LutaPreferences;

public class LutaDemoLoginOtpVerificationActivity extends BaseActivity implements ResponseInterface {
    EditText etOtp1, etOtp2, etOtp3, etOtp4;
    TextView btnVerifyOtp, tvEmail, lblOTP;
    private CustomerModel selectedCustomer;
    private String userEmail = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_luta_demo_login_otp_verification);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN);

        selectedCustomer = (CustomerModel) getIntent().getSerializableExtra("selectedCustomer");
        userEmail = getIntent().getStringExtra("email");
        LutaPreferences.getInstance().saveCustomer(selectedCustomer); // Save

        etOtp1 = findViewById(R.id.etOtp1);
        etOtp2 = findViewById(R.id.etOtp2);
        etOtp3 = findViewById(R.id.etOtp3);
        etOtp4 = findViewById(R.id.etOtp4);
        tvEmail = findViewById(R.id.tvEmail);
        lblOTP = findViewById(R.id.lblOTP);
        btnVerifyOtp = findViewById(R.id.btnVerifyOtp);
        ImageView backImageView = findViewById(R.id.backImageView2);
        tvEmail.setText("OTP sent to: " + userEmail);
        setupOtpInputs();
        backImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        btnVerifyOtp.setOnClickListener(v -> verifyOtp());
        applyCustomerTheme(selectedCustomer);
    }

    private void setupOtpInputs() {
        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                if (s.length() == 1) {
                    if (etOtp1.isFocused()) etOtp2.requestFocus();
                    else if (etOtp2.isFocused()) etOtp3.requestFocus();
                    else if (etOtp3.isFocused()) etOtp4.requestFocus();

                }
            }
        };

        etOtp1.addTextChangedListener(watcher);
        etOtp2.addTextChangedListener(watcher);
        etOtp3.addTextChangedListener(watcher);
        etOtp4.addTextChangedListener(watcher);
        // Handle Backspace key to move focus backward
        View.OnKeyListener keyListener = (v, keyCode, event) -> {
            if (event.getAction() == KeyEvent.ACTION_DOWN && keyCode == KeyEvent.KEYCODE_DEL) {

                EditText current = (EditText) v;

                if (current.getText().toString().isEmpty()) {
                    if (current == etOtp4) {
                        etOtp3.requestFocus();
                        etOtp3.setText("");
                    } else if (current == etOtp3) {
                        etOtp2.requestFocus();
                        etOtp2.setText("");
                    } else if (current == etOtp2) {
                        etOtp1.requestFocus();
                        etOtp1.setText("");
                    }
                }
            }
            return false;
        };

// Attach OnKeyListener to all EditTexts
        etOtp1.setOnKeyListener(keyListener);
        etOtp2.setOnKeyListener(keyListener);
        etOtp3.setOnKeyListener(keyListener);
        etOtp4.setOnKeyListener(keyListener);
    }

    private void verifyOtp() {
        String enteredOtp =
                etOtp1.getText().toString() +
                        etOtp2.getText().toString() +
                        etOtp3.getText().toString() +
                        etOtp4.getText().toString() ;

        if (enteredOtp.length() < 4) {
            showSnackbar(this,"Please enter full OTP", false);
            return;
        }
        lutaDemoLoginOTPVerifyApiCall(this, userEmail,enteredOtp, String.valueOf(selectedCustomer.id), loginOTPVerify);


    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(loginOTPVerify)) {
            parseLoginSignup(this, jsonElement, true);
            LutaPreferences.getInstance().saveAppColor(selectedCustomer.app_style.primary_color);
            //Toast.makeText(this, jsonElement.toString(), Toast.LENGTH_SHORT).show();
           /* Intent intent = new Intent(this, HomeScreen.class);
            startActivity(intent);
            finish();*/
        }
    }

    private void applyCustomerTheme(CustomerModel customer) {
        if (customer != null && customer.app_style != null && customer.app_style.primary_color != null) {
            try {
                String backgroundColorHex = customer.app_style.primary_color;
                int backgroundColor = Color.parseColor(backgroundColorHex);
                Drawable background = btnVerifyOtp.getBackground().mutate();
                lblOTP.setTextColor(backgroundColor);
                if (background instanceof GradientDrawable) {
                    ((GradientDrawable) background).setColor(backgroundColor);
                    ((GradientDrawable) background).setStroke(3, backgroundColor);
                } else {
                    background.setTint(backgroundColor);
                }
                GradientDrawable drawable = new GradientDrawable();
                drawable.setSize(4, 50);
                drawable.setColor(backgroundColor);

                etOtp1.setTextCursorDrawable(drawable);
                etOtp2.setTextCursorDrawable(drawable);
                etOtp3.setTextCursorDrawable(drawable);
                etOtp4.setTextCursorDrawable(drawable);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}