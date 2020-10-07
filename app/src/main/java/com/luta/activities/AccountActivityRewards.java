package com.luta.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import com.luta.R;
import com.luta.adapters.AdapterAccountActivity;
import com.luta.adapters.AdapterUploadImages;

public class AccountActivityRewards extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_account_activity);
        setIds();

    }

    private void setIds(){

        ImageView backButton = findViewById(R.id.backIcon);
        RecyclerView recyclerView = findViewById(R.id.accountActivityRecyclerView);

        AdapterAccountActivity adapterAccountActivity = new AdapterAccountActivity(AccountActivityRewards.this);
        final LinearLayoutManager layoutManager = new  LinearLayoutManager(AccountActivityRewards.this);
        layoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapterAccountActivity);

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

    }
}