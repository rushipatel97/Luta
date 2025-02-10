package com.luta.trees.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.luta.trees.utils.NDSpinner;

import org.json.JSONObject;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class SolarRecommendations extends BaseActivity implements ResponseInterface {
    private TextView solarInstallValueText, payBackValueText, selectSolarSizeTextView;
    private TextView costBeforeIncentivesTextView;
    private TextView incentivesTextView;
    private TextView costAfterIncentivesTextView;
    private TextView payBackValueTextNew;
    private NDSpinner solarSizeSpinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_solar_recommendations);
        init();
    }

    private void init() {
        ImageView backIcon = findViewById(R.id.backIcon);
        solarInstallValueText = findViewById(R.id.solarInstallValueText);
        payBackValueText = findViewById(R.id.payBackValueText);
        selectSolarSizeTextView = findViewById(R.id.selectSolarSizeTextView);
        solarSizeSpinner = findViewById(R.id.solarSizeSpinner);
        costBeforeIncentivesTextView = findViewById(R.id.costBeforeIncentivesTextView);
        incentivesTextView = findViewById(R.id.incentivesTextView);
        costAfterIncentivesTextView = findViewById(R.id.costAfterIncentivesTextView);
        payBackValueTextNew = findViewById(R.id.payBackValueTextNew);

        backIcon.setOnClickListener(v -> {
            finish();
        });

        ArrayList<String> solarSizeList = new ArrayList<>();
        solarSizeList.add(getString(R.string.str_5_kw));
        solarSizeList.add(getString(R.string.str_6_kw));
        solarSizeList.add(getString(R.string.str_7_kw));
        solarSizeList.add(getString(R.string.str_8_kw));
        solarSizeList.add(getString(R.string.str_9_kw));
        solarSizeList.add(getString(R.string.str_10_kw));

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, R.layout.activity_spinner, solarSizeList);
        spinnerAdapter.setDropDownViewResource(R.layout.activity_spinner);
        solarSizeSpinner.setAdapter(spinnerAdapter);
        int solarPreference = LutaPreferences.getInstance().getPref().getInt(Commons.solarPreference, 0);

        if (solarPreference != 0) {
            solarSizeSpinner.setSelection(solarPreference);
        }


        solarSizeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {

                selectSolarSizeTextView.setText(solarSizeList.get(i));

                LutaPreferences.getInstance().getEditor().putInt(Commons.solarPreference, i).apply();

                getSolarRecommendation(SolarRecommendations.this, solarSizeList.get(i).split(" ")[0], "getSolarRecommendation");
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getSolarRecommendation")) {
            try {
                JSONObject jsonObject = new JSONObject(jsonElement.toString());
                int solar_install_cost = jsonObject.getInt("solar_install_cost");
                String cost_before_incentive = jsonObject.getString("cost_before_incentive");
                String incentives = jsonObject.getString("incentives");
                String cost_after_incentive = jsonObject.getString("cost_after_incentive");
                String pay_back_year = jsonObject.getString("pay_back_year");
                String payback_period = jsonObject.getString("payback_period");

                DecimalFormat decimalFormat = new DecimalFormat("#,##0");

                // Format the value
                String formattedPrice = decimalFormat.format(solar_install_cost);

                solarInstallValueText.setText("$ " + formattedPrice);
                payBackValueTextNew.setText(pay_back_year + " " + getResources().getString(R.string.str_years));
                costBeforeIncentivesTextView.setText(cost_before_incentive);
                incentivesTextView.setText(incentives);
                costAfterIncentivesTextView.setText(cost_after_incentive);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}