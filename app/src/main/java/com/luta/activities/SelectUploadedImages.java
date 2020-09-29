package com.luta.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.R;
import com.luta.adapters.AdapterRedeemGHGCoins;
import com.luta.adapters.AdapterUploadImages;

public class SelectUploadedImages extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_uploaded_images);
        setIds();
    }

    private void setIds(){
        TextView uploadButton = findViewById(R.id.uploadButton);
        TextView selectImageButton = findViewById(R.id.selectImageButton);
        ImageView backIcon = findViewById(R.id.backIcon);

        RecyclerView uploadedImagesRecyclerView = findViewById(R.id.uploadedImagesRecyclerView);
        AdapterUploadImages adapterUploadImages = new AdapterUploadImages(SelectUploadedImages.this);
        final LinearLayoutManager layoutManager = new  LinearLayoutManager(SelectUploadedImages.this);
        layoutManager.setOrientation(LinearLayoutManager.HORIZONTAL);
        uploadedImagesRecyclerView.setLayoutManager(layoutManager);
        uploadedImagesRecyclerView.setAdapter(adapterUploadImages);

        backIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

    }
}