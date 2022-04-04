package com.luta.carbon.calculator.activities;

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
import com.luta.carbon.calculator.models.AirConditionAuditModel;
import com.luta.carbon.calculator.models.AutoMobileAuditModel;
import com.luta.carbon.calculator.models.FurnaceAuditModel;
import com.luta.carbon.calculator.models.StatesListModel;
import com.luta.carbon.calculator.utils.NDSpinner;

import java.util.ArrayList;
import java.util.Locale;

import static com.luta.carbon.calculator.utils.Commons.getStateEnglishString;
import static com.luta.carbon.calculator.utils.Commons.getStateString;
import static com.luta.carbon.calculator.utils.Commons.showSnackbar;
import static com.luta.carbon.calculator.utils.Commons.stateApi;

public class FurnaceAddress extends BaseActivity implements ResponseInterface {

    private ArrayList<String> country = new ArrayList<>();
    private ArrayList<String> cities = new ArrayList<>();
    private ArrayList<StatesListModel> statesListModel = new ArrayList<>();
    private boolean isAcAudit;
    private EditText cityEditText;
    private EditText provinceEditText;
    private NDSpinner provinceSpinner;
    private NDSpinner citySpinner;
    private boolean isFuranceAdded;
    private boolean isAirConditionAdded;
    private boolean isAutoMobileAdded;
    private boolean directAddImage;
    public AutoMobileAuditModel autoMobileAuditModel;
    public AirConditionAuditModel airConditionAuditModel;
    public FurnaceAuditModel furnaceAuditModel;
    private boolean isFirst;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_furnace_address_que);

        isAcAudit = getIntent().getBooleanExtra("isAcAudit", false);
        furnaceAuditModel = getIntent().getParcelableExtra("furnaceAuditModel");
        airConditionAuditModel = getIntent().getParcelableExtra("airConditionAuditModel");
        autoMobileAuditModel = getIntent().getParcelableExtra("autoMobileAuditModel");
        isFuranceAdded = getIntent().getBooleanExtra("isFuranceAdded", false);
        isAirConditionAdded = getIntent().getBooleanExtra("isAirConditionAdded", false);
        isAutoMobileAdded = getIntent().getBooleanExtra("isAutoMobileAdded", false);
        directAddImage = getIntent().getBooleanExtra("directAddImage", false);

        setIds();

        getAllStatesOfCanada(this, stateApi);
    }

    private void setIds() {
        TextView nextButton = findViewById(R.id.nextButton);
        ImageView backIcon = findViewById(R.id.backIcon);
        provinceEditText = findViewById(R.id.provinceEditText);
        cityEditText = findViewById(R.id.cityEditText);
        provinceSpinner = findViewById(R.id.provinceSpinner);
        citySpinner = findViewById(R.id.citySpinner);

        backIcon.setOnClickListener(view -> finish());

        nextButton.setOnClickListener(view -> {
            String provinceString = provinceEditText.getText().toString().trim();
            //String cityString = cityEditText.getText().toString().trim();

            String language = Locale.getDefault().getDisplayLanguage();
            if (language.equalsIgnoreCase("français")) {
                provinceString = getStateEnglishString(provinceString);
            }

            if (provinceString.equalsIgnoreCase("")) {
                showSnackbar(FurnaceAddress.this, "Please Select Province", false);
            }/* else if (cityString.equalsIgnoreCase("")) {
                showSnackbar(FurnaceAddress.this, "Please Select City", false);
            }*/ else {
                if (isAcAudit) {
                    Intent intent = new Intent(FurnaceAddress.this, CentralAcAudit.class);
                    intent = getIntent(intent);
                    intent.putExtra("stateName", provinceEditText.getText().toString().trim());
                    intent.putExtra("cityName", cityEditText.getText().toString().trim());
                    intent.putExtra("directAddImage", directAddImage);
                    startActivity(intent);
                } else {
                    Intent intent = new Intent(FurnaceAddress.this, FurnaceAgeEarn.class);
                    intent = getIntent(intent);
                    intent.putExtra("stateName", provinceEditText.getText().toString().trim());
                    intent.putExtra("cityName", cityEditText.getText().toString().trim());
                    intent.putExtra("directAddImage", directAddImage);
                    startActivity(intent);
                }
            }

        });

        provinceEditText.setOnClickListener(view -> provinceSpinner.performClick());

        cityEditText.setOnClickListener(view -> citySpinner.performClick());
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
        } /*else if (apiTag.equalsIgnoreCase(Commons.cityApi)) {
            cities = new ArrayList<>();
            ArrayList<CitiesListModel> citiesListModels = CitiesListModel.citiesListModels(jsonElement);
            for (int i = 0; i < citiesListModels.size(); i++) {
                cities.add(citiesListModels.get(i).city_name);
            }
            setSpinners(1);
        }*/
    }

    private void setSpinners(int whichSpinner) {
        cityEditText.setText("");

        if (whichSpinner == 0) {
            isFirst = true;
            ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, R.layout.activity_spinner, country);
            spinnerAdapter.setDropDownViewResource(R.layout.activity_spinner);
            provinceSpinner.setAdapter(spinnerAdapter);

            if (isAcAudit) {
                if (airConditionAuditModel != null && isFirst) {
                    provinceEditText.setText(airConditionAuditModel.state_name);
                    //cityEditText.setText(airConditionAuditModel.city_name);
                }
            } else {
                if (furnaceAuditModel != null && isFirst) {
                    provinceEditText.setText(furnaceAuditModel.state_name);
                    //cityEditText.setText(furnaceAuditModel.city_name);
                }
            }

            provinceSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                    if (isFirst) {
                        isFirst = false;
                        return;
                    }
                    provinceEditText.setText(country.get(i));

                    //getAllCitiesByState(FurnaceAddress.this, statesListModel.get(i).id, Commons.cityApi);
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