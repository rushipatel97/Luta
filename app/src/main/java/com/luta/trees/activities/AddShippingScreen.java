package com.luta.trees.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.widget.AppCompatButton;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;

public class AddShippingScreen extends BaseActivity implements ResponseInterface {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shipping_info);

        ImageView backIcon = findViewById(R.id.backIcon);
        AppCompatButton addAddress = findViewById(R.id.addAddress);

        backIcon.setOnClickListener(v -> finish());

        addAddress.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddPaymentScreen.class);
            startActivity(intent);
        });
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

    }
}