package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.getCustomerbyprefix;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.widget.EditText;
import android.widget.TextView;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.CustomerModel;

public class LutaDemoSplashActivity extends BaseActivity implements ResponseInterface {
    EditText inputUrl;
    TextView btnContinue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_luta_demo_splash);

        intiUI();

    }

    private void intiUI() {
        inputUrl = findViewById(R.id.inputUrl);
        btnContinue = findViewById(R.id.btnContinue);
        btnContinue.setEnabled(false);
        btnContinue.setAlpha(0.4f);
        inputUrl.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                int textLength = (s != null) ? s.length() : 0;

                if (textLength >= 3) {
                    // Active state
                    btnContinue.setEnabled(true);
                    btnContinue.setAlpha(1.0f);   // fully visible
                } else {
                    // Inactive state
                    btnContinue.setEnabled(false);
                    btnContinue.setAlpha(0.4f);

                }
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });
        btnContinue.setOnClickListener(v -> {
            String addOrg = inputUrl.getText().toString();
            if (!addOrg.isEmpty()) {
                lutaDemoCustomerPrefixApiCall(this, getCustomerbyprefix, addOrg);
            }
        });
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(getCustomerbyprefix)) {
            if (jsonElement != null) {
                Gson gson = new Gson();

                Log.e("getCustomerbyprefix", jsonElement.toString());

                // Convert jsonElement to model
                CustomerModel customerModel = gson.fromJson(jsonElement, CustomerModel.class);
                if (customerModel.app_style != null) {
                // Now you can access values:
                Log.e("CustomerName", customerModel.customer_name);
                Log.e("PrimaryColor", customerModel.app_style.primary_color);
                }
                Intent intent = new Intent(this, LutaDemoLoginActivity.class);
                intent.putExtra("selectedCustomer", customerModel);
                startActivity(intent);

            }
        }
    }
}