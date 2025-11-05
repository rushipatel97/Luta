package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.loginOTP;
import static com.luta.trees.utils.Commons.loginOTPVerify;
import static com.luta.trees.utils.Commons.showSnackbar;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.CustomerModel;

public class LutaDemoLoginOtpVerificationActivity extends BaseActivity implements ResponseInterface {
    EditText etOtp1, etOtp2, etOtp3, etOtp4;
    TextView btnVerifyOtp, tvEmail;
    private CustomerModel selectedCustomer;
    private String userEmail = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_luta_demo_login_otp_verification);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN);

        selectedCustomer = (CustomerModel) getIntent().getSerializableExtra("selectedCustomer");
        userEmail = getIntent().getStringExtra("email");


        etOtp1 = findViewById(R.id.etOtp1);
        etOtp2 = findViewById(R.id.etOtp2);
        etOtp3 = findViewById(R.id.etOtp3);
        etOtp4 = findViewById(R.id.etOtp4);
        tvEmail = findViewById(R.id.tvEmail);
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
            //Toast.makeText(this, jsonElement.toString(), Toast.LENGTH_SHORT).show();
           /* Intent intent = new Intent(this, HomeScreen.class);
            startActivity(intent);
            finish();*/
        }
    }
}