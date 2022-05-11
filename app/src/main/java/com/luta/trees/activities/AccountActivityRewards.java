package com.luta.trees.activities;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterAccountActivity;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.GetAllActivityAndGetEarningModel;

import java.util.ArrayList;

import static com.luta.trees.utils.Commons.getAllActivityApi;

public class AccountActivityRewards extends BaseActivity implements ResponseInterface {

    private RecyclerView recyclerView;
    private TextView twentyFiveText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_account_activity);
        setIds();
    }

    private void setIds() {
        ImageView backButton = findViewById(R.id.backIcon);
        recyclerView = findViewById(R.id.accountActivityRecyclerView);
        twentyFiveText = findViewById(R.id.twentyFiveText);
        backButton.setOnClickListener(view -> finish());
        getAllActivity(this, getAllActivityApi);
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(getAllActivityApi)) {
            ArrayList<GetAllActivityAndGetEarningModel> getAllActivityAndGetEarningModel =
                    GetAllActivityAndGetEarningModel.getAllActivityAndGetEarningModels(jsonElement);

            AdapterAccountActivity adapterAccountActivity = new AdapterAccountActivity(this, getAllActivityAndGetEarningModel);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapterAccountActivity);

            int count = 0;

            for (int i = 0; i < getAllActivityAndGetEarningModel.size(); i++){
                if (getAllActivityAndGetEarningModel.get(i).transaction_type.equalsIgnoreCase("0")) {
                    count  = count + getAllActivityAndGetEarningModel.get(i).ghg_coins;
                } else {
                    count  = count - getAllActivityAndGetEarningModel.get(i).ghg_coins;
                }
            }
            twentyFiveText.setText(String.valueOf(count));
        }
    }
}