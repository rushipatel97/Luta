package com.luta.trees.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.BulletSpan;
import android.text.style.LeadingMarginSpan;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;

import com.addisonelliott.segmentedbutton.SegmentedButtonGroup;
import com.bumptech.glide.Glide;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.DecimalFormat;

public class RecommendadtionListActivity extends BaseActivity {
    private ImageView backIcon,editIcon;
    private TextView heatPumpInfoText;
    private TextView costBeforeInsTV;
    private TextView annualUtilityTV, costAfterIncentivesTV, incentivesTV;
    private TextView paybackPeriodTV, heatPumpTextView, heatPumpDescTextView;
    private TextView replacementInfoText;
    private TextView ghgSavingsTV;
    private TextView disclaimerTextView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recommendadtion_list);
        backIcon = findViewById(R.id.backIcon);
        editIcon = findViewById(R.id.editIcon);
        heatPumpInfoText = findViewById(R.id.heatPumpInfoText);
        costBeforeInsTV = findViewById(R.id.costBeforeInsTV);
        annualUtilityTV = findViewById(R.id.annualUtilityTV);
        paybackPeriodTV = findViewById(R.id.paybackPeriodTV);
        replacementInfoText = findViewById(R.id.replacementInfoText);
        heatPumpTextView = findViewById(R.id.heatPumpTextView);
        heatPumpDescTextView = findViewById(R.id.heatPumpDescTextView);
        costAfterIncentivesTV = findViewById(R.id.costAfterIncentivesTV);
        incentivesTV = findViewById(R.id.incentivesTV);
        ghgSavingsTV = findViewById(R.id.ghgSavingsTV);
        disclaimerTextView = findViewById(R.id.disclaimerTextView);
        SegmentedButtonGroup tabsView = findViewById(R.id.tabsView);
        tabsView.setPosition(0, true);


        backIcon.setOnClickListener(v -> {
            finish();
        });

        editIcon.setOnClickListener(v -> {
            Intent intent = new Intent(this, SurveyHeatCoolActivity1.class);
            intent.putExtra("fromWhichScreen", 0);
            intent.putExtra("isFromSurvey", false);
            startActivity(intent);
            finish();
        });

        Intent intent = getIntent();
        String jsonString = intent.getStringExtra("jsonString");
        try {
            JSONObject jsonObject = new JSONObject(jsonString);
            JSONObject hybridHeatPump = jsonObject.getJSONObject("hybrid_heat_pump");
            double hybridHeatPumpTones = hybridHeatPump.getDouble("heat_pump_tones");
            String hybridCostBeforeIncentive = hybridHeatPump.getString("cost_before_incentive");
            String hybridCostAfterIncentive = hybridHeatPump.getString("cost_after_incentive");
            String hybridIncentives = hybridHeatPump.getString("incentives");
            String hybridUtilitySavings = hybridHeatPump.getString("utility_savings");
            String hybridPaybackPeriod = hybridHeatPump.getString("payback_period");
            String hybridReplacementPaybackPeriod = hybridHeatPump.getString("replacement_payback_period");
            String hybridAnnualGhgSavvingTemp = hybridHeatPump.getString("annual_ghg_savving");

            double annualGhgSavingValue = Double.parseDouble(hybridAnnualGhgSavvingTemp);

            DecimalFormat decimalFormat = new DecimalFormat("#.0");
            String hybridAnnualGhgSavving = decimalFormat.format(annualGhgSavingValue);


            // Get heat_pump values
            JSONObject heatPump = jsonObject.getJSONObject("heat_pump");
            double heatPumpTones = heatPump.getDouble("heat_pump_tones");
            String heatCostBeforeIncentive = heatPump.getString("cost_before_incentive");
            String heatCostAfterIncentive = heatPump.getString("cost_after_incentive");
            String heatIncentives = heatPump.getString("incentives");
            String heatUtilitySavings = heatPump.getString("utility_savings");
            String heatPaybackPeriod = heatPump.getString("payback_period");
            String heatReplacementPaybackPeriod = heatPump.getString("replacement_payback_period");
            String heatAnnualGhgSavvingTemp = heatPump.getString("annual_ghg_savving");

            double annualGhgSavingValue1 = Double.parseDouble(heatAnnualGhgSavvingTemp);
            String heatAnnualGhgSavving = decimalFormat.format(annualGhgSavingValue1);

            heatPumpInfoText.setText(hybridHeatPumpTones + " " + getResources().getString(R.string.str_tonnes));
            costBeforeInsTV.setText(hybridCostBeforeIncentive);
            annualUtilityTV.setText(hybridUtilitySavings);
            paybackPeriodTV.setText(hybridPaybackPeriod);
            incentivesTV.setText(hybridIncentives);
            costAfterIncentivesTV.setText(hybridCostAfterIncentive);

            replacementInfoText.setText(hybridReplacementPaybackPeriod);
            ghgSavingsTV.setText(hybridAnnualGhgSavving + " Tonnes");

            tabsView.setOnPositionChangedListener(position -> {
                if (position == 0) {
                    heatPumpInfoText.setText(hybridHeatPumpTones + " " + getResources().getString(R.string.str_tonnes));
                    costBeforeInsTV.setText(hybridCostBeforeIncentive);
                    annualUtilityTV.setText(hybridUtilitySavings);
                    paybackPeriodTV.setText(hybridPaybackPeriod);
                    incentivesTV.setText(hybridIncentives);
                    costAfterIncentivesTV.setText(hybridCostAfterIncentive);

                    replacementInfoText.setText(hybridReplacementPaybackPeriod);
                    ghgSavingsTV.setText(formatDecimal(hybridAnnualGhgSavving) + " Tonnes");
                    heatPumpDescTextView.setText(getResources().getString(R.string.str_based_on_your_responses_we_recommend_upgrading_to_a_hybrid_heat_pump));
                    disclaimerTextView.setText("Disclaimer: The payback analysis is an estimate only. For a more detailed assessment, book a free in-home consultation through the app.");
                } else {
                    heatPumpInfoText.setText(heatPumpTones + " " + getResources().getString(R.string.str_tonnes));
                    costBeforeInsTV.setText(heatCostBeforeIncentive);
                    annualUtilityTV.setText(heatUtilitySavings);
                    paybackPeriodTV.setText(heatPaybackPeriod);
                    incentivesTV.setText(heatIncentives);
                    costAfterIncentivesTV.setText(heatCostAfterIncentive);

                    replacementInfoText.setText(heatReplacementPaybackPeriod);
                    ghgSavingsTV.setText(formatDecimal(heatAnnualGhgSavving) + " Tonnes");
                    heatPumpDescTextView.setText(getResources().getString(R.string.str_based_on_your_responses_we_recommend_upgrading_to_a_electric_heat_pump));
                    disclaimerTextView.setText("Disclaimer: The payback analysis is an estimate only. For a more detailed assessment, book a free in-home consultation through the app. Incentives are subject to availability and eligibility requirements of the Home Renovation Savings Program.");
                }
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String formatDecimal(String input) {
        if (input == null || input.trim().isEmpty()) {
            return ""; // Return empty string or handle as needed
        }

        try {
            if (input.trim().startsWith(".")) {
                input = "0" + input.trim();
            }
            return input;
        } catch (NumberFormatException e) {
            return ""; // Handle invalid input gracefully
        }
    }
}