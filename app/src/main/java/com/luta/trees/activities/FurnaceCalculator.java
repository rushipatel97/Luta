package com.luta.trees.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.utils.NDSpinner;

import java.util.ArrayList;

public class FurnaceCalculator extends BaseActivity implements ResponseInterface {
    private boolean isFirst = true;
    private int whichIndex = 0;
    ImageView naturalGasFurnaceIV;
    ImageView electricFurnaceIv;
    ImageView electricBaseBoardIv;
    ImageView heatPumpIv;
    ImageView oliFurnaceIv;
    ImageView backIcon;
    ImageView dontControlHeatingIv;
    TextView skipTextView;
    TextView nextButton;
    EditText provinceEditText;
    NDSpinner provinceSpinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_furnace_calculator);

        ArrayList<String> provinces = new ArrayList<>();
        provinces.add("Alberta");
        provinces.add("British Columbia");
        provinces.add("Manitoba");
        provinces.add("New Brunswick");
        provinces.add("Newfoundland and Labrador");
        provinces.add("Northwest Territories");
        provinces.add("Nova Scotia");
        provinces.add("Nunavut");
        provinces.add("Ontario");
        provinces.add("Prince Edward Island");
        provinces.add("Quebec");
        provinces.add("Saskatchewan");
        provinces.add("Yukon");
        provinces.add("I don’t live in Canada");
        provinces.add("Prefer not to disclose");

        setId();
        setProvinceData(provinces);
        clickListenerOfButtons();

    }

    private void clickListenerOfButtons() {
        provinceEditText.setOnClickListener(view -> provinceSpinner.performClick());

        backIcon.setOnClickListener(v -> finish());

        skipTextView.setOnClickListener(view -> {
            Intent intent = new Intent(this, RBCHomeScreen.class);
            intent.putExtra("isFromSkipInterView", true);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        naturalGasFurnaceIV.setOnClickListener(view -> {
            whichIndex = 0;
            setView();
        });
        electricFurnaceIv.setOnClickListener(view -> {
            whichIndex = 1;
            setView();
        });
        electricBaseBoardIv.setOnClickListener(view -> {
            whichIndex = 2;
            setView();
        });
        heatPumpIv.setOnClickListener(view -> {
            whichIndex = 3;
            setView();
        });
        oliFurnaceIv.setOnClickListener(view -> {
            whichIndex = 4;
            setView();
        });
        dontControlHeatingIv.setOnClickListener(view -> {
            whichIndex = 5;
            setView();
        });
        nextButton.setOnClickListener(view -> {
            String provinceStr = provinceEditText.getText().toString().trim();
            if (provinceStr.equalsIgnoreCase("")) {
                showMessage("Please select province");
                return;
            }
            if (whichIndex == 0) {
                Intent intent = new Intent(this, FurnaceControlV1.class);
                startActivity(intent);
            } else if (whichIndex == 1) {
                Intent intent = new Intent(this, ACControlV1.class);
                startActivity(intent);
            } else if (whichIndex == 2) {
                Intent intent = new Intent(this, ACControlV1.class);
                startActivity(intent);
            } else if (whichIndex == 3) {
                Intent intent = new Intent(this, FurnaceHeatPump.class);
                startActivity(intent);
            } else if (whichIndex == 4) {
                Intent intent = new Intent(this, ACControlV1.class);
                startActivity(intent);
            } else if (whichIndex == 5) {
                Intent intent = new Intent(this, FurnaceControlV1.class);
                startActivity(intent);
            }
        });
    }

    private void setView() {
        naturalGasFurnaceIV.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
        electricFurnaceIv.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
        electricBaseBoardIv.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
        heatPumpIv.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
        oliFurnaceIv.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
        dontControlHeatingIv.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));

        if (whichIndex == 0) {
            naturalGasFurnaceIV.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        } else if (whichIndex == 1) {
            electricFurnaceIv.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        } else if (whichIndex == 2) {
            electricBaseBoardIv.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        } else if (whichIndex == 3) {
            heatPumpIv.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        } else if (whichIndex == 4) {
            oliFurnaceIv.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        } else if (whichIndex == 5) {
            dontControlHeatingIv.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        }
    }

    private void setId() {
        naturalGasFurnaceIV = findViewById(R.id.naturalGasFurnaceIV);
        electricFurnaceIv = findViewById(R.id.electricFurnaceIv);
        electricBaseBoardIv = findViewById(R.id.electricBaseBoardIv);
        heatPumpIv = findViewById(R.id.heatPumpIv);
        oliFurnaceIv = findViewById(R.id.oliFurnaceIv);
        dontControlHeatingIv = findViewById(R.id.dontControlHeatingIv);
        skipTextView = findViewById(R.id.skipTextView);
        nextButton = findViewById(R.id.nextButton);
        provinceEditText = findViewById(R.id.provinceEditText);
        provinceSpinner = findViewById(R.id.provinceSpinner);
        backIcon = findViewById(R.id.backIcon);
    }

    private void setProvinceData(ArrayList<String> provinces) {
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, R.layout.activity_spinner, provinces);
        spinnerAdapter.setDropDownViewResource(R.layout.activity_spinner);
        provinceSpinner.setAdapter(spinnerAdapter);

        provinceSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (isFirst) {
                    isFirst = false;
                    return;
                }
                provinceEditText.setText(provinces.get(i));
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

    }
}