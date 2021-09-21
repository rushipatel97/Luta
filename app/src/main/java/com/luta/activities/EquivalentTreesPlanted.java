package com.luta.activities;

import static com.luta.models.TreesModel.getTreesModel;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.adapters.AdapterEquivalentTreesPlanted;
import com.luta.baseclass.BaseActivity;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.TreesModel;

import java.util.ArrayList;

public class EquivalentTreesPlanted extends BaseActivity implements ResponseInterface {

    private RecyclerView recyclerView;
    private TextView numOfTreesText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_equivalent_trees_planted);

        setIds();

        getTreesList(this, "getTreesList");
    }

    private void setIds() {
        ImageView backIcon = findViewById(R.id.backIcon);
        recyclerView = findViewById(R.id.treesPlantedRecyclerView);
        numOfTreesText = findViewById(R.id.numOfTreesText);
        backIcon.setOnClickListener(view -> finish());
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getTreesList")) {

            ArrayList<TreesModel> treesModels = getTreesModel(jsonElement);

            ArrayList<Integer> strings = getIntent().getIntegerArrayListExtra("strings");
            ArrayList<String> stringsNames = getIntent().getStringArrayListExtra("stringsNames");


            for (int i = 0; i < treesModels.size(); i++) {
                strings.add(treesModels.get(i).no_of_trees);
                stringsNames.add(getString(R.string.trees_planted_luta));
            }


            AdapterEquivalentTreesPlanted adapterEquivalentTreesPlanted = new AdapterEquivalentTreesPlanted(this, strings, stringsNames);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapterEquivalentTreesPlanted);

            int count = 0;
            if (strings != null) {
                for (int i = 0; i < strings.size(); i++) {
                    count = count + strings.get(i);
                }
            }

            numOfTreesText.setText(String.valueOf(count) + getString(R.string.trees));
        }
    }
}