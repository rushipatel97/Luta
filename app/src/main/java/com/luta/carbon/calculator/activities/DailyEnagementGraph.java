package com.luta.carbon.calculator.activities;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.baseclass.BaseActivity;
import com.luta.carbon.calculator.interfaces.ResponseInterface;
import com.luta.carbon.calculator.models.UserModel;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Formatter;
import java.util.Locale;

public class DailyEnagementGraph extends BaseActivity implements ResponseInterface {

    private TextView threeTextView;
    private TextView twoTextView;
    private TextView oneTextView;
    private TextView benchmarkForDateTextView;
    private String monthName = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_daily_enagement_graph);
        setIds();
    }

    private void setIds() {
        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        benchmarkForDateTextView = findViewById(R.id.benchmarkForDateTextView);
        oneTextView = findViewById(R.id.oneTextView);
        twoTextView = findViewById(R.id.twoTextView);
        threeTextView = findViewById(R.id.threeTextView);

        //Benchmarking for: October 06, 2020

        String date = getCurrentDateApi();
        benchmarkForDateTextView.setText(getString(R.string.benchmarking_for) + monthName + date);
        getHighLowGHGEmission(this, "ghg");
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

        if (apiTag.equalsIgnoreCase("ghg")) {
            UserModel userModel = UserModel.getUserModel(jsonElement);
        }
    }

    public String getCurrentDateApi() {
        Formatter f = new Formatter();
        Date c = Calendar.getInstance().getTime();
        monthName = f.format("%tB", c).toString();

        SimpleDateFormat df = new SimpleDateFormat("dd, yyyy", Locale.getDefault());
        return " " + df.format(c);
    }
}