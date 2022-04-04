package com.luta.carbon.calculator.activities;

import static com.luta.carbon.calculator.utils.Commons.carMake;
import static com.luta.carbon.calculator.utils.Commons.carModel;
import static com.luta.carbon.calculator.utils.Commons.carYear;
import static com.luta.carbon.calculator.utils.Commons.showSnackbar;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.addisonelliott.segmentedbutton.SegmentedButton;
import com.addisonelliott.segmentedbutton.SegmentedButtonGroup;
import com.google.gson.JsonElement;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.baseclass.BaseActivity;
import com.luta.carbon.calculator.interfaces.ResponseInterface;
import com.luta.carbon.calculator.models.AirConditionAuditModel;
import com.luta.carbon.calculator.models.AutoMobileAuditModel;
import com.luta.carbon.calculator.models.CarModel;
import com.luta.carbon.calculator.models.FurnaceAuditModel;
import com.luta.carbon.calculator.utils.NDSpinner;

import java.util.ArrayList;

public class SelectYourCarOld extends BaseActivity implements ResponseInterface {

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
    //private ArrayList<VincentricCarModel> vincentricCarModels = new ArrayList<>();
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
    private boolean evApis;
    private boolean isAllThree;
    //private VincentricCarModel vincentricCarModel;
    private CarModel carModelM;
    private double co2wtt = 0;
    private double co2ttw = 0;
    private boolean isFromKey;
    private ArrayList<CarModel> carModels = new ArrayList<>();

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

        isGas = getIntent().getBooleanExtra("isGas", false);
        isEVPhev = getIntent().getBooleanExtra("isEVPhev", false);

        titleTextView = findViewById(R.id.titleTextView);

        if (isGas) {
            titleTextView.setText(getString(R.string.select_new_gas));
        } else if (isEVPhev) {
            titleTextView.setText(getString(R.string.new_ev));
        }

        setIds();

        if (isGas) {
            //getVincentricNewCarYear(this, carYear);
            getGasolineCarYear(this, carYear);
        }/* else if (isEVPhev) {
            //getVincentricEvPhevCarYear(this, carYear);
            getElectricalCarYear(this, carYear);
        }*/ /*else {
            getVincentricUsedCarYear(this, carYear);
        }*/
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

        TextView selectVehicleTypeText = findViewById(R.id.selectVehicleTypeText);
        SegmentedButtonGroup tabsView = findViewById(R.id.tabsView);
        SegmentedButton gasolineText = findViewById(R.id.gasolineText);

        tabsView.setOnPositionChangedListener(position -> {

            carYearText.setText("");
            carMakeText.setText("");
            carModelText.setText("");

            if (isAllThree) {
                if (position == 0) {
                    isGas = true;
                    isEVPhev = false;
                    getGasolineCarYear(this, carYear);
                } else if (position == 1) {
                    isGas = false;
                    isEVPhev = true;
                    evApis = true;
                    getElectricalCarYear(this, carYear);
                } else {
                    isGas = false;
                    isEVPhev = true;
                    evApis = false;
                    getHybridCarYear(this, carYear);
                }
            } else {
                evApis = position == 1;

                if (evApis) {
                    getElectricalCarYear(this, carYear);
                } else {
                    getHybridCarYear(this, carYear);
                }
            }
        });

        if (isEVPhev) {
            tabsView.setVisibility(View.VISIBLE);
            selectVehicleTypeText.setVisibility(View.VISIBLE);
            gasolineText.setVisibility(View.GONE);
            evApis = true;
            tabsView.setPosition(1, false);
        } else if (isGas) {
            tabsView.setVisibility(View.GONE);
            selectVehicleTypeText.setVisibility(View.GONE);
            evApis = false;
        } else {
            isAllThree = true;
            evApis = false;
            tabsView.setVisibility(View.VISIBLE);
            selectVehicleTypeText.setVisibility(View.VISIBLE);

            int pos = 0;
            if(autoMobileAuditModel != null && autoMobileAuditModel.nr_can_car_year != 0){
                pos = Integer.parseInt(autoMobileAuditModel.nr_can_car_type) - 1;
            }

            tabsView.setPosition(pos, false);
        }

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
            if ((isGas || isEVPhev) && !isAllThree) {
                Intent intent = new Intent();
                intent.putExtra("vincentricCarModel", carModelM);
                if (evApis && !isAllThree){
                    intent.putExtra("isElectric", true);
                }
                setResult(RESULT_OK, intent);
                finish();
            } else {
                Intent intent = new Intent(this, AutomobileAudit.class);
                intent = getIntent(intent);
                intent.putExtra("vc_trimid", vc_trimid);
                intent.putExtra("co2wtt", co2wtt * 1000);
                intent.putExtra("co2ttw", co2ttw);
                if (evApis){
                    intent.putExtra("isElectric", true);
                }
                intent.putExtra("vincentricCarModel", carModelM);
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
                        //getVincentricNewCarMake(SelectYourCar.this, Integer.parseInt(carYearText.getText().toString().trim()), carMake);
                        getGasolineCarMake(SelectYourCarOld.this, Integer.parseInt(carYearText.getText().toString().trim()), carMake);
                    }
                } else if (isEVPhev) {
                    if (!carYearText.getText().toString().trim().equalsIgnoreCase("")) {
                        //getVincentricEvPhevCarMake(SelectYourCar.this, Integer.parseInt(carYearText.getText().toString().trim()), carMake);
                        if (evApis) {
                            getElectricalCarMake(SelectYourCarOld.this, Integer.parseInt(carYearText.getText().toString().trim()), carMake);
                        } else {
                            getHybridCarMake(SelectYourCarOld.this, Integer.parseInt(carYearText.getText().toString().trim()), carMake);
                        }
                    }
                } else {
                    if (!carYearText.getText().toString().trim().equalsIgnoreCase("")) {
                        getVincentricUsedCarMake(SelectYourCarOld.this, Integer.parseInt(carYearText.getText().toString().trim()), carMake);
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
                    /*getVincentricNewCarModel(SelectYourCar.this, carYearText.getText().toString().trim(),
                            carMakeText.getText().toString().trim(), carModel);*/
                    getGasolineCarModel(SelectYourCarOld.this, carYearText.getText().toString().trim(),
                            carMakeText.getText().toString().trim(), carModel);
                } else if (isEVPhev) {
/*                    getVincentricEvPhevCarModel(SelectYourCar.this, carYearText.getText().toString().trim(),
                            carMakeText.getText().toString().trim(), carModel);*/
                    if (evApis) {
                        getElectricalCarModel(SelectYourCarOld.this, carYearText.getText().toString().trim(),
                                carMakeText.getText().toString().trim(), carModel);
                    } else {
                        getHybridCarModel(SelectYourCarOld.this, carYearText.getText().toString().trim(),
                                carMakeText.getText().toString().trim(), carModel);
                    }
                } else {
                    getVincentricUsedCarModel(SelectYourCarOld.this, carYearText.getText().toString().trim(),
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
            years = new ArrayList<>();

            /*ArrayList<VincentricCarModel> vincentricCarModels = VincentricCarModel.vincentricCarModels(jsonElement);
            for (int i = 0; i < vincentricCarModels.size(); i++) {
                years.add(vincentricCarModels.get(i).car_year);
            }*/

            ArrayList<CarModel> carModels = CarModel.getCarModels(jsonElement);
            if (isAllThree) {
                for (int i = 0; i < carModels.size(); i++) {
                    years.add(carModels.get(i).car_year);
                }
            }else {
                if (carModels.size() > 0){
                    if (carModels.get(0).car_year == 2022){
                        years.add((carModels.get(0).car_year));
                        if (carModels.size() > 1){
                            years.add((carModels.get(1).car_year));
                        }
                    }else{
                        years.add((carModels.get(0).car_year));
                    }
                }
            }
            //this.vincentricCarModels = new ArrayList<>();
            setSpinner(1);
        } else if (apiTag.equalsIgnoreCase(carMake)) {
            /*vincentricCarModels = VincentricCarModel.vincentricCarModels(jsonElement);

            make = new ArrayList<>();
            models = new ArrayList<>();

            for (int i = 0; i < vincentricCarModels.size(); i++) {
                make.add(vincentricCarModels.get(i).car_make);
            }*/

            make = new ArrayList<>();
            models = new ArrayList<>();
            ArrayList<CarModel> carModels = CarModel.getCarModels(jsonElement);

            for (int i = 0; i < carModels.size(); i++) {
                make.add(carModels.get(i).car_make);
            }

            setSpinner(2);
        } else if (apiTag.equalsIgnoreCase(carModel)) {
            /*vincentricCarModels = VincentricCarModel.vincentricCarModels(jsonElement);

            models = new ArrayList<>();

            for (int ii = 0; ii < vincentricCarModels.size(); ii++) {
                models.add(vincentricCarModels.get(ii).car_model + " " +
                        vincentricCarModels.get(ii).body_style_name + " " + vincentricCarModels.get(ii).series);
            }*/

            carModels = CarModel.getCarModels(jsonElement);

            models = new ArrayList<>();

            for (int ii = 0; ii < carModels.size(); ii++) {
                models.add(carModels.get(ii).car_model + " " +
                        String.format("%.2f", carModels.get(ii).engine_size) + " " + carModels.get(ii).transmission);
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
                //vc_trimid = autoMobileAuditModel.user_car_vincentric_trimid;

                if (autoMobileAuditModel.nr_can_car_year != 0) {
                    co2ttw = 0;
                    co2wtt = autoMobileAuditModel.nr_can_car_co2_emission;
                    //vincentricCarModel = autoMobileAuditModel.vincentricCarModel;

                    carModelText.setText(autoMobileAuditModel.nr_can_car_model);
                    carMakeText.setText(autoMobileAuditModel.nr_can_car_make);
                    carYearText.setText(autoMobileAuditModel.nr_can_car_year + "");
                }
            }
            carYearSpinner.setAdapter(spinnerAdapter);

            carYearSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                    if (isAllThree && isFirst) {
                        isFirst = false;
                        return;
                    }
                    carYearText.setText(years.get(i) + "");
                    if (isGas) {
                        //getVincentricNewCarMake(SelectYourCar.this, years.get(i), carMake);
                        getGasolineCarMake(SelectYourCarOld.this, years.get(i), carMake);
                    } else if (isEVPhev) {
                        //getVincentricEvPhevCarMake(SelectYourCar.this, years.get(i), carMake);

                        if (evApis) {
                            getElectricalCarMake(SelectYourCarOld.this, years.get(i), carMake);
                        } else {
                            getHybridCarMake(SelectYourCarOld.this, years.get(i), carMake);
                        }
                    } else {
                        getVincentricUsedCarMake(SelectYourCarOld.this, years.get(i), carMake);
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
                        /*getVincentricNewCarModel(SelectYourCar.this, carYearText.getText().toString().trim(),
                                make.get(i), carModel);*/
                        getGasolineCarModel(SelectYourCarOld.this, carYearText.getText().toString().trim(),
                                make.get(i), carModel);
                    } else if (isEVPhev) {
                        /*getVincentricEvPhevCarModel(SelectYourCar.this, carYearText.getText().toString().trim(),
                                make.get(i), carModel);*/
                        if (evApis) {
                            getElectricalCarModel(SelectYourCarOld.this, carYearText.getText().toString().trim(),
                                    make.get(i), carModel);
                        } else {
                            getHybridCarModel(SelectYourCarOld.this, carYearText.getText().toString().trim(),
                                    make.get(i), carModel);
                        }
                    } else {
                        getVincentricUsedCarModel(SelectYourCarOld.this, carYearText.getText().toString().trim(),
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
                    /*vincentricCarModel = vincentricCarModels.get(i);
                    vc_trimid = vincentricCarModels.get(i).vc_trimid;
                    co2ttw = vincentricCarModels.get(i).co2ttw;
                    co2wtt = vincentricCarModels.get(i).co2wtt;*/

                    carModelM = carModels.get(i);
                    //vc_trimid = carModels.get(i).id;
                    co2ttw = carModels.get(i).co2_emission;
                    co2wtt = carModels.get(i).co2_emission;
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
