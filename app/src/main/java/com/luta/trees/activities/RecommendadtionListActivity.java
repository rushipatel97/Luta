package com.luta.trees.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.BulletSpan;
import android.text.style.LeadingMarginSpan;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;

import org.json.JSONArray;
import org.json.JSONObject;

public class RecommendadtionListActivity extends BaseActivity {
    private ImageView backIcon;
    private TextView heatPumpInfoText;
    private TextView costBeforeInsTV;
    private TextView annualUtilityTV;
    private TextView paybackPeriodTV;
    private TextView replacementInfoText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recommendadtion_list);
        backIcon = findViewById(R.id.backIcon);
        heatPumpInfoText = findViewById(R.id.heatPumpInfoText);
        costBeforeInsTV = findViewById(R.id.costBeforeInsTV);
        annualUtilityTV = findViewById(R.id.annualUtilityTV);
        paybackPeriodTV = findViewById(R.id.paybackPeriodTV);
        replacementInfoText = findViewById(R.id.replacementInfoText);

        backIcon.setOnClickListener(v -> {
            finish();
        });

        Intent intent = getIntent();
        String jsonString = intent.getStringExtra("jsonString");
        try {
            JSONObject jsonObject = new JSONObject(jsonString);
            int heat_pump_tones = jsonObject.getInt("heat_pump_tones");
            String cost_before_incentive = jsonObject.getString("cost_before_incentive");
            String utility_savings = jsonObject.getString("utility_savings");
            String payback_period = jsonObject.getString("payback_period");
            String replacement_payback_period = jsonObject.getString("replacement_payback_period");

            heatPumpInfoText.setText(heat_pump_tones+" "+getResources().getString(R.string.str_tonnes));
            costBeforeInsTV.setText(cost_before_incentive);
            annualUtilityTV.setText(utility_savings);
            paybackPeriodTV.setText(payback_period);

            replacementInfoText.setText(replacement_payback_period);
        } catch (Exception e) {
            e.printStackTrace();
        }


    }
}