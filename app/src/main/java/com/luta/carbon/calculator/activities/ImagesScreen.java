package com.luta.carbon.calculator.activities;

import android.os.Bundle;
import android.widget.ImageView;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.adapters.AdapterImages;
import com.luta.carbon.calculator.baseclass.BaseActivity;
import com.luta.carbon.calculator.models.QuestionModel;

public class ImagesScreen extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_images);

        setIds();
    }

    private void setIds() {
        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        RecyclerView recyclerView = findViewById(R.id.recyclerView);

        QuestionModel questionModel = getIntent().getParcelableExtra("questionModel");

        AdapterImages adapterImages = new AdapterImages(this, questionModel.MediaPostInfo);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        recyclerView.setAdapter(adapterImages);
    }
}