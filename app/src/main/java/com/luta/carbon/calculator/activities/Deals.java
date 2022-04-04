package com.luta.carbon.calculator.activities;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.ImageView;

import com.google.gson.JsonElement;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.adapters.AdapterResources;
import com.luta.carbon.calculator.baseclass.BaseActivity;
import com.luta.carbon.calculator.interfaces.ResponseInterface;
import com.luta.carbon.calculator.models.DealsModel;
import com.luta.carbon.calculator.utils.Commons;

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