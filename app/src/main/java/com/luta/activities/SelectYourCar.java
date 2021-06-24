package com.luta.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.baseclass.BaseActivity;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.AirConditionAuditModel;
import com.luta.models.AutoMobileAuditModel;
import com.luta.models.FurnaceAuditModel;
import com.luta.models.VincentricCarModel;
import com.luta.utils.NDSpinner;

import java.util.ArrayList;

import static com.luta.utils.Commons.carMake;
import static com.luta.utils.Commons.carModel;
import static com.luta.utils.Commons.carYear;
import static com.luta.utils.Commons.showSnackbar;

public class SelectYourCar extends BaseActivity implements ResponseInterface {

    private ArrayList<Integer> years = new ArrayList<>();
    private ArrayList<String> make = new ArrayList<>();
    private ArrayList<String> models = new ArrayList<>();
    private NDSpinner carYearSpinner;
    private NDSpinner carMakeSpinner;
    private NDSpinner carModelSpinner;
    private TextView carYearText;
    private TextView carMakeText;
    private TextView carModelText;
    private TextView titleTextView;
    private ArrayList<VincentricCarModel> vincentricCarModels = new ArrayList<>();
    private int vc_trimid = 0;
    private boolean isFuranceAdded;
    private boolean isAirConditionAdded;
    private boolean isAutoMobileAdded;
    public AutoMobileAuditModel autoMobileAuditModel;
    public AirConditionAuditModel airConditionAuditModel;
    public FurnaceAuditModel furnaceAuditModel;
    private boolean isFirst;
    private boolean isGas;
    private boolean isEVPhev;
    private VincentricCarModel vincentricCarModel;
    private double co2wtt = 0;
    private double co2ttw = 0;
    private boolean isFromKey;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_your_car);

        furnaceAuditModel = getIntent().getParcelableExtra("furnaceAuditModel");
        airConditionAuditModel = getIntent().getParcelableExtra("airConditionAuditModel");
        autoMobileAuditModel = getIntent().getParcelableExtra("autoMobileAuditModel");
        isFuranceAdded = getIntent().getBooleanExtra("isFuranceAdded", false);
        isAirConditionAdded = getIntent().getBooleanExtra("isAirConditionAdded", false);
        isAutoMobileAdded = getIntent().getBooleanExtra("isAutoMobileAdded", false);

        setIds();

        isGas = getIntent().getBooleanExtra("isGas", false);
        isEVPhev = getIntent().getBooleanExtra("isEVPhev", false);

        if (isGas) {
            titleTextView.setText(getString(R.string.select_new_gas));
            getVincentricNewCarYear(this, carYear);
        } else if (isEVPhev) {
            titleTextView.setText(getString(R.string.new_ev));
            getVincentricEvPhevCarYear(this, carYear);
        } else {
            getVincentricUsedCarYear(this, carYear);
        }
    }

    private void setIds() {
        TextView nextButton = findViewById(R.id.nextButton);
        ImageView backIcon = findViewById(R.id.backIcon);
        carYearSpinner = findViewById(R.id.carYearSpinner);
        carMakeSpinner = findViewById(R.id.carMakeSpinner);
        carModelSpinner = findViewById(R.id.carModelSpinner);
        carYearText = findViewById(R.id.carYearText);
        carMakeText = findViewById(R.id.carMakeText);
        carModelText = findViewById(R.id.carModelText);
        titleTextView = findViewById(R.id.titleTextView);

        backIcon.setOnClickListener(view -> finish());

        nextButton.setOnClickListener(view -> {

            if (carYearText.getText().toString().trim().equalsIgnoreCase("")) {
                showSnackbar(this, getString(R.string.selecy_y_text), false);
                return;
            }
            if (carMakeText.getText().toString().trim().equalsIgnoreCase("")) {
                showSnackbar(this, getString(R.string.select_make_text), false);
                return;
            }

            if (carModelText.getText().toString().trim().equalsIgnoreCase("")) {
                showSnackbar(this, getString(R.string.select_model_text), false);
                return;
            }
            if (isGas || isEVPhev) {
                Intent intent = new Intent();
                intent.putExtra("vincentricCarModel", vincentricCarModel);
                setResult(RESULT_OK, intent);
                finish();
            } else {
                Intent intent = new Intent(this, AutomobileAudit.class);
                intent = getIntent(intent);
                intent.putExtra("vc_trimid", vc_trimid);
                intent.putExtra("co2wtt", co2wtt);
                intent.putExtra("co2ttw", co2ttw);
                intent.putExtra("vincentricCarModel", vincentricCarModel);
                intent.putExtra("automobileId", getIntent().getIntExtra("automobileId", 0));
                intent.putExtra("isFromEdit", getIntent().getBooleanExtra("isFromEdit", false));
                startActivity(intent);
            }
        });

        carYearText.setOnClickListener(view -> {
            carYearSpinner.performClick();
        });

        carMakeText.setOnClickListener(view -> {

            if (make == null || make.size() == 0) {
                isFromKey = true;
                if (isGas) {
                    if (!carYearText.getText().toString().trim().equalsIgnoreCase("")) {
                        getVincentricNewCarMake(SelectYourCar.this, Integer.parseInt(carYearText.getText().toString().trim()), carMake);
                    }
                } else if (isEVPhev) {
                    if (!carYearText.getText().toString().trim().equalsIgnoreCase("")) {
                        getVincentricEvPhevCarMake(SelectYourCar.this, Integer.parseInt(carYearText.getText().toString().trim()), carMake);
                    }
                } else {
                    if (!carYearText.getText().toString().trim().equalsIgnoreCase("")) {
                        getVincentricUsedCarMake(SelectYourCar.this, Integer.parseInt(carYearText.getText().toString().trim()), carMake);
                    }
                }
                return;
            }

            carMakeSpinner.performClick();
        });

        carModelText.setOnClickListener(view -> {
            if (models == null || models.size() == 0) {
                isFromKey = true;

                if (isGas) {
                    getVincentricNewCarModel(SelectYourCar.this, carYearText.getText().toString().trim(),
                            carMakeText.getText().toString().trim(), carModel);
                } else if (isEVPhev) {
                    getVincentricEvPhevCarModel(SelectYourCar.this, carYearText.getText().toString().trim(),
                            carMakeText.getText().toString().trim(), carModel);
                } else {
                    getVincentricUsedCarModel(SelectYourCar.this, carYearText.getText().toString().trim(),
                            carMakeText.getText().toString().trim(), carModel);
                }
                return;
            }
            carModelSpinner.performClick();
        });
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(carYear)) {
            make = new ArrayList<>();
            models = new ArrayList<>();

            ArrayList<VincentricCarModel> vincentricCarModels = VincentricCarModel.vincentricCarModels(jsonElement);
            for (int i = 0; i < vincentricCarModels.size(); i++) {
                years.add(vincentricCarModels.get(i).car_year);
            }

            this.vincentricCarModels = new ArrayList<>();
            setSpinner(1);
        } else if (apiTag.equalsIgnoreCase(carMake)) {
            vincentricCarModels = VincentricCarModel.vincentricCarModels(jsonElement);

            make = new ArrayList<>();
            models = new ArrayList<>();

            for (int i = 0; i < vincentricCarModels.size(); i++) {
                make.add(vincentricCarModels.get(i).car_make);
            }
            setSpinner(2);
        } else if (apiTag.equalsIgnoreCase(carModel)) {
            vincentricCarModels = VincentricCarModel.vincentricCarModels(jsonElement);

            models = new ArrayList<>();

            for (int ii = 0; ii < vincentricCarModels.size(); ii++) {
                models.add(vincentricCarModels.get(ii).car_model + " " +
                        vincentricCarModels.get(ii).body_style_name + " " + vincentricCarModels.get(ii).series);
            }
            setSpinner(3);
        }
    }

    private void setSpinner(int which) {
        if (which == 1) {
            isFirst = true;
            carModelText.setText("");
            carMakeText.setText("");
            ArrayAdapter<Integer> spinnerAdapter = new ArrayAdapter<>(this, R.layout.activity_spinner, years);
            spinnerAdapter.setDropDownViewResource(R.layout.activity_spinner);

            if (autoMobileAuditModel != null && isFirst) {
                vc_trimid = autoMobileAuditModel.user_car_vincentric_trimid;
                co2ttw = autoMobileAuditModel.vincentricCarModel.co2ttw;
                co2wtt = autoMobileAuditModel.vincentricCarModel.co2wtt;
                vincentricCarModel = autoMobileAuditModel.vincentricCarModel;

                carModelText.setText(autoMobileAuditModel.vincentricCarModel.car_model
                        + " " + autoMobileAuditModel.vincentricCarModel.body_style_name + " " +
                        autoMobileAuditModel.vincentricCarModel.series);
                carMakeText.setText(autoMobileAuditModel.vincentricCarModel.car_make);
                carYearText.setText(autoMobileAuditModel.vincentricCarModel.car_year + "");
            }
            carYearSpinner.setAdapter(spinnerAdapter);

            carYearSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                    if (isFirst) {
                        isFirst = false;
                        return;
                    }
                    carYearText.setText(years.get(i) + "");
                    if (isGas) {
                        getVincentricNewCarMake(SelectYourCar.this, years.get(i), carMake);
                    } else if (isEVPhev) {
                        getVincentricEvPhevCarMake(SelectYourCar.this, years.get(i), carMake);
                    } else {
                        getVincentricUsedCarMake(SelectYourCar.this, years.get(i), carMake);
                    }
                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });
        } else if (which == 2) {
            isFirst = true;
            carModelText.setText("");
            carMakeText.setText("");

            ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, R.layout.activity_spinner, make);
            carMakeSpinner.setAdapter(spinnerAdapter);

            carMakeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                    if (isFirst) {
                        isFirst = false;
                        return;
                    }
                    carMakeText.setText(make.get(i));

                    if (isGas) {
                        getVincentricNewCarModel(SelectYourCar.this, carYearText.getText().toString().trim(),
                                make.get(i), carModel);
                    } else if (isEVPhev) {
                        getVincentricEvPhevCarModel(SelectYourCar.this, carYearText.getText().toString().trim(),
                                make.get(i), carModel);
                    } else {
                        getVincentricUsedCarModel(SelectYourCar.this, carYearText.getText().toString().trim(),
                                make.get(i), carModel);
                    }
                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });

            if (isFromKey) {
                isFromKey = false;
                carMakeSpinner.performClick();
            }

        } else if (which == 3) {
            isFirst = true;
            carModelText.setText("");
            ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, R.layout.activity_spinner, models);
            carModelSpinner.setAdapter(spinnerAdapter);
            carModelSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {

                    if (isFirst) {
                        isFirst = false;
                        return;
                    }
                    carModelText.setText(models.get(i));
                    vincentricCarModel = vincentricCarModels.get(i);
                    vc_trimid = vincentricCarModels.get(i).vc_trimid;
                    co2ttw = vincentricCarModels.get(i).co2ttw;
                    co2wtt = vincentricCarModels.get(i).co2wtt;
                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });

            if (isFromKey) {
                isFromKey = false;
                carModelSpinner.performClick();
            }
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