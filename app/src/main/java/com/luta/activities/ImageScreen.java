package com.luta.activities;

import android.os.Bundle;
import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.luta.R;
import com.luta.baseclass.BaseActivity;

public class ImageScreen extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_screen);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        ImageView imageView = findViewById(R.id.imageView);

        String url = getIntent().getStringExtra("url");
        Glide.with(this).load(url).into(imageView);
    }
}