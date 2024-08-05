package com.luta.trees.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterQuickTips;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.QuickTipsModel;

import java.util.ArrayList;

public class QuickTipsActivity extends BaseActivity implements ResponseInterface {
    private int fromWhichScreen = 0;
    private RecyclerView quickTipsRv;

    // 0 -> Heat&cool, 1 -> solar, 2 -> EV

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quick_tips);
        init();
        getQuickTipsByType(this, String.valueOf(fromWhichScreen), "getQuickTipsByType");
    }

    private void init() {
        fromWhichScreen = getIntent().getIntExtra("fromWhichScreen", 0);
        ImageView backIcon = findViewById(R.id.backIcon);
        quickTipsRv = findViewById(R.id.quickTipsRv);


        backIcon.setOnClickListener(v -> {
            finish();
        });
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getQuickTipsByType")) {
            ArrayList<QuickTipsModel> quickTipsModelArrayList = QuickTipsModel.getQuickTips(jsonElement);

            if (!quickTipsModelArrayList.isEmpty()) {
                AdapterQuickTips adapterQuickTips = new AdapterQuickTips(this, quickTipsModelArrayList);

                quickTipsRv.setLayoutManager(new LinearLayoutManager(this));
                quickTipsRv.setAdapter(adapterQuickTips);
            }

        }
    }
}