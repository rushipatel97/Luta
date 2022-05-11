package com.luta.trees.activities;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.ImageView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterResources;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.DealsModel;
import com.luta.trees.utils.Commons;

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