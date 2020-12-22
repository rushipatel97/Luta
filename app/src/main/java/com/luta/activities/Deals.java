package com.luta.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.adapters.AdapterResources;
import com.luta.baseclass.BaseActivity;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.DealsModel;
import com.luta.utils.Commons;

import java.util.ArrayList;

public class Deals extends BaseActivity implements ResponseInterface {

    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_resources);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        recyclerView = findViewById(R.id.resourcesRecyclerView);

        getdeals(this, Commons.newsLetterApi);
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        ArrayList<DealsModel> newsLetterModels = DealsModel.getDealsModel(jsonElement);
        AdapterResources adapterResources = new AdapterResources(this, newsLetterModels);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapterResources);
    }
}