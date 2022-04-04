package com.luta.carbon.calculator.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.models.AirConditionAuditModel;
import com.luta.carbon.calculator.models.AutoMobileAuditModel;
import com.luta.carbon.calculator.models.FurnaceAuditModel;

public class FurnaceAgeEarn extends AppCompatActivity {

    private ImageView oneTo5TextView, sixTo10TextView, elevenTo15TextView, fifteenPlusText;
    private int furanceAge = 0;
    private String stateName;
    private String cityName;
    private boolean isFuranceAdded;
    private boolean isAirConditionAdded;
    private boolean isAutoMobileAdded;
    private boolean directAddImage;
    public AutoMobileAuditModel autoMobileAuditModel;
    public AirConditionAuditModel airConditionAuditModel;
    public FurnaceAuditModel furnaceAuditModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_furnace_age_earn);

        stateName = getIntent().getStringExtra("stateName");
        cityName = getIntent().getStringExtra("cityName");
        furnaceAuditModel = getIntent().getParcelableExtra("furnaceAuditModel");
        airConditionAuditModel = getIntent().getParcelableExtra("airConditionAuditModel");
        autoMobileAuditModel = getIntent().getParcelableExtra("autoMobileAuditModel");
        isFuranceAdded = getIntent().getBooleanExtra("isFuranceAdded", false);
        isAirConditionAdded = getIntent().getBooleanExtra("isAirConditionAdded", false);
        isAutoMobileAdded = getIntent().getBooleanExtra("isAutoMobileAdded", false);
        directAddImage = getIntent().getBooleanExtra("directAddImage", false);

        setIds();
    }

    private void setIds() {
        oneTo5TextView = findViewById(R.id.oneTo5TextView);
        sixTo10TextView = findViewById(R.id.sixTo10TextView);
        elevenTo15TextView = findViewById(R.id.elevenTo15TextView);
        fifteenPlusText = findViewById(R.id.fifteenPlusText);
        TextView nextButton = findViewById(R.id.nextButton);
        ImageView backIcon = findViewById(R.id.backIcon);

        backIcon.setOnClickListener(view -> finish());

        nextButton.setOnClickListener(view -> {
            Intent intent = new Intent(FurnaceAgeEarn.this, FurnaceSelectImage.class);
            intent = getIntent(intent);
            intent.putExtra("stateName", stateName);
            intent.putExtra("cityName", cityName);
            intent.putExtra("furanceAge", furanceAge);
            intent.putExtra("directAddImage", directAddImage);
            startActivity(intent);
        });

        oneTo5TextView.setOnClickListener(view -> setRadioButtons(0));

        sixTo10TextView.setOnClickListener(view -> setRadioButtons(1));

        elevenTo15TextView.setOnClickListener(view -> setRadioButtons(2));

        fifteenPlusText.setOnClickListener(view -> setRadioButtons(3));

        if (furnaceAuditModel != null) {
            setRadioButtons(Integer.parseInt(furnaceAuditModel.current_furnace_age));
        }
    }

    private void setRadioButtons(int i) {
        furanceAge = i;

        oneTo5TextView.setImageResource(R.drawable.unselected_radio_button);
        sixTo10TextView.setImageResource(R.drawable.unselected_radio_button);
        elevenTo15TextView.setImageResource(R.drawable.unselected_radio_button);
        fifteenPlusText.setImageResource(R.drawable.unselected_radio_button);

        if (i == 0) {
            oneTo5TextView.setImageResource(R.drawable.selected_radio_button);
        } else if (i == 1) {
            sixTo10TextView.setImageResource(R.drawable.selected_radio_button);
        } else if (i == 2) {
            elevenTo15TextView.setImageResource(R.drawable.selected_radio_button);
        } else if (i == 3) {
            fifteenPlusText.setImageResource(R.drawable.selected_radio_button);
        }
    }

    private Intent getIntent(Intent intent) {
        intent.putExtra("isFuranceAdded", isFuranceAdded);
        intent.putExtra("isAirConditionAdded", isAirConditionAdded);
        intent.putExtra("isAutoMobileAdded", isAutoMobileAdded);
        intent.putExtra("autoMobileAuditModel", autoMobileAuditModel);
        intent.putExtra("airConditionAuditModel", airConditionAuditModel);
        intent.putExtra("furnaceAuditModel", furnaceAuditModel);
        return intent;
    }
}