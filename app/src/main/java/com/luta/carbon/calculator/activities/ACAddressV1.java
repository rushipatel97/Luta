package com.luta.carbon.calculator.activities;

import static com.luta.carbon.calculator.utils.Commons.getStateEnglishString;
import static com.luta.carbon.calculator.utils.Commons.getStateString;
import static com.luta.carbon.calculator.utils.Commons.showSnackbar;
import static com.luta.carbon.calculator.utils.Commons.stateApi;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.baseclass.BaseActivity;
import com.luta.carbon.calculator.interfaces.ResponseInterface;
import com.luta.carbon.calculator.models.StatesListModel;
import com.luta.carbon.calculator.utils.NDSpinner;

import java.util.ArrayList;
import java.util.Locale;

public class ACAddressV1 extends BaseActivity implements ResponseInterface {

    private ArrayList<StatesListModel> statesListModel = new ArrayList<>();
    private EditText cityEditText;
    private EditText provinceEditText;
    private NDSpinner provinceSpinner;
    private NDSpinner citySpinner;
    private ArrayList<String> country = new ArrayList<>();
    private ArrayList<String> cities = new ArrayList<>();
    private boolean isFirst;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ac_address_que_v1);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        TextView nextButton = findViewById(R.id.nextButton);
        provinceEditText = findViewById(R.id.provinceEditText);
        cityEditText = findViewById(R.id.cityEditText);
        provinceSpinner = findViewById(R.id.provinceSpinner);
        citySpinner = findViewById(R.id.citySpinner);

        provinceEditText.setOnClickListener(view -> provinceSpinner.performClick());

        cityEditText.setOnClickListener(view -> citySpinner.performClick());

        nextButton.setOnClickListener(view -> {
            String provinceString = provinceEditText.getText().toString().trim();

            String language = Locale.getDefault().getDisplayLanguage();
            if (language.equalsIgnoreCase("français")) {
                provinceString = getStateEnglishString(provinceString);
            }

            if (provinceString.equalsIgnoreCase("")) {
                showSnackbar(this, getResources().getString(R.string.select_pro_text), false);
            } else {
                Intent intent = new Intent(this, CentralAcAuditV1.class);
                intent.putExtra("stateName", provinceEditText.getText().toString().trim());
                intent.putExtra("cityName", cityEditText.getText().toString().trim());
                startActivity(intent);
            }
        });

        getAllStatesOfCanada(this, stateApi);
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(stateApi)) {
            statesListModel = StatesListModel.getStates(jsonElement);
            String language = Locale.getDefault().getDisplayLanguage();
            for (int i = 0; i < statesListModel.size(); i++) {
                if (language.equalsIgnoreCase("français")) {
                    String state = getStateString(statesListModel.get(i).state_name);
                    country.add(state);
                } else {
                    country.add(statesListModel.get(i).state_name);
                }
            }
            cities = new ArrayList<>();
            setSpinners(0);
        }
    }


    private void setSpinners(int whichSpinner) {
        cityEditText.setText("");

        if (whichSpinner == 0) {
            isFirst = true;
            ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, R.layout.activity_spinner, country);
            spinnerAdapter.setDropDownViewResource(R.layout.activity_spinner);
            provinceSpinner.setAdapter(spinnerAdapter);

            provinceSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                    if (isFirst) {
                        isFirst = false;
                        return;
                    }
                    provinceEditText.setText(country.get(i));
                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });
        } else if (whichSpinner == 1) {
            isFirst = true;
            ArrayAdapter<String> cityAdapter = new ArrayAdapter<>(this, R.layout.activity_spinner, cities);
            cityAdapter.setDropDownViewResource(R.layout.activity_spinner);
            citySpinner.setAdapter(cityAdapter);

            citySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                    if (isFirst) {
                        isFirst = false;
                        return;
                    }
                    cityEditText.setText(cities.get(i));
                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });
        }
    }
}