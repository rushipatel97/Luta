package com.luta.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.baseclass.BaseActivity;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.UserModel;

public class DailyEnagementGraph extends BaseActivity implements ResponseInterface {

    private TextView threeTextView;
    private TextView twoTextView;
    private TextView oneTextView;
    private TextView benchmarkForDateTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_daily_enagement_graph);
        setIds();
    }

    private void setIds(){
        ImageView backIcon =findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        benchmarkForDateTextView = findViewById(R.id.benchmarkForDateTextView);
        oneTextView = findViewById(R.id.oneTextView);
        twoTextView = findViewById(R.id.twoTextView);
        threeTextView = findViewById(R.id.threeTextView);

        getHighLowGHGEmission(this, "ghg");
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

        if (apiTag.equalsIgnoreCase("ghg")){
            UserModel userModel = UserModel.getUserModel(jsonElement);
        }
    }
}