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

import androidx.annotation.Nullable;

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
import java.util.Calendar;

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
    private SegmentedButton gasolineText;
    private boolean isFuranceAdded;
    private boolean isAirConditionAdded;
    private boolean isAutoMobileAdded;
    public AutoMobileAuditModel autoMobileAuditModel;
    public AirConditionAuditModel airConditionAuditModel;
    public FurnaceAuditModel furnaceAuditModel;
    private boolean isFirst;
    private boolean firstTimeLoad = true;
    private CarModel carModelM;
    private double co2wtt = 0;
    private double co2ttw = 0;
    private boolean isFromKey;
    private ArrayList<CarModel> carModels = new ArrayList<>();
    private CarModel carModel1;
    private CarModel carModel2;
    private boolean isElectricEvPhev;
    private boolean isDone;

    /*1 = Gas, 2 = Electric, 3 = Hybrid*/
    private int vehicleType = 1;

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

        boolean isGas = getIntent().getBooleanExtra("isGas", false);
        boolean isEVPhev = getIntent().getBooleanExtra("isEVPhev", false);

        TextView titleTextView = findViewById(R.id.titleTextView);

        if (isGas) {
            titleTextView.setText(getString(R.string.select_new_gas));
        } else if (isEVPhev) {
            titleTextView.setText(getString(R.string.new_ev));
        }

        setIds(isEVPhev, isGas);
    }

    private void setIds(boolean isEVPhev, boolean isGas) {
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
        gasolineText = findViewById(R.id.gasolineText);

        tabsView.setOnPositionChangedListener(position -> {
            carYearText.setText("");
            carMakeText.setText("");
            carModelText.setText("");

            if (gasolineText.getVisibility() == View.VISIBLE) {
                vehicleType = position + 1;
                if (position == 0) {
                    getGasolineCarYear(this, carYear);
                } else if (position == 1) {
                    getElectricalCarYear(this, carYear);
                } else {
                    getHybridCarYear(this, carYear);
                }
            } else {
                if (position == 0){
                    vehicleType = 1;
                    getGasolineCarYear(this, carYear);
                }else if (position == 1){
                    vehicleType = 2;
                    getElectricalCarYear(this, carYear);
                }else{
                    vehicleType = 3;
                    getHybridCarYear(this, carYear);
                }
            }
        });

        if (isEVPhev) {
            tabsView.setVisibility(View.VISIBLE);
            selectVehicleTypeText.setVisibility(View.VISIBLE);
            gasolineText.setVisibility(View.GONE);

            int isElectricEvPhevInt = getIntent().getIntExtra("isElectricEvPhevInt", 0);
            if (isElectricEvPhevInt != 0 && isElectricEvPhevInt != -1){
                tabsView.setPosition(isElectricEvPhevInt, false);
            }else{
                tabsView.setPosition(1, false);
            }
        } else if (isGas) {
            tabsView.setVisibility(View.GONE);
            gasolineText.setVisibility(View.GONE);
            selectVehicleTypeText.setVisibility(View.GONE);
            tabsView.setPosition(0, false);
        } else {
            tabsView.setVisibility(View.VISIBLE);
            selectVehicleTypeText.setVisibility(View.VISIBLE);

            int pos = 0;
            if(autoMobileAuditModel != null && autoMobileAuditModel.nr_can_car_year != 0){
                vehicleType = Integer.parseInt(autoMobileAuditModel.nr_can_car_type);
                pos = vehicleType - 1;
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
            if ((isGas || isEVPhev) && gasolineText.getVisibility() != View.VISIBLE) {
                Intent intent = new Intent();
                intent.putExtra("vincentricCarModel", carModelM);
                if (vehicleType == 2){
                    intent.putExtra("isElectric", true);
                }
                setResult(RESULT_OK, intent);
                finish();
            } else {
                Intent intent = new Intent(this, AutomobileAudit.class);
                intent = getIntent(intent);
                intent.putExtra("co2wtt", co2wtt);
                if (vehicleType == 2){
                    intent.putExtra("isElectric", true);
                }

                CarModel carModel = new CarModel();
                carModel.car_year = Integer.parseInt(carYearText.getText().toString().trim());
                carModel.car_make = carMakeText.getText().toString().trim();
                carModel.car_model = carModelText.getText().toString().trim();

                intent.putExtra("carModelCurrent2", carModel);
                intent.putExtra("carModelCurrent", carModelM);
                intent.putExtra("isElectricEvPhev", isElectricEvPhev);
                intent.putExtra("carModel2", carModel2);
                intent.putExtra("carModel1", carModel1);
                intent.putExtra("vehicleType", vehicleType);
                intent.putExtra("automobileId", getIntent().getIntExtra("automobileId", 0));
                intent.putExtra("isFromEdit", getIntent().getBooleanExtra("isFromEdit", false));
                startActivityForResult(intent, 111);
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
                        getGasolineCarMake(SelectYourCar.this, Integer.parseInt(carYearText.getText().toString().trim()), carMake);
                    }
                } else if (isEVPhev) {
                    if (!carYearText.getText().toString().trim().equalsIgnoreCase("")) {
                        if (vehicleType == 2) {
                            getElectricalCarMake(SelectYourCar.this, Integer.parseInt(carYearText.getText().toString().trim()), carMake);
                        } else {
                            getHybridCarMake(SelectYourCar.this, Integer.parseInt(carYearText.getText().toString().trim()), carMake);
                        }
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
                    getGasolineCarModel(SelectYourCar.this, carYearText.getText().toString().trim(),
                            carMakeText.getText().toString().trim(), carModel);
                } else if (isEVPhev) {
                    if (vehicleType == 2) {
                        getElectricalCarModel(SelectYourCar.this, carYearText.getText().toString().trim(),
                                carMakeText.getText().toString().trim(), carModel);
                    } else {
                        getHybridCarModel(SelectYourCar.this, carYearText.getText().toString().trim(),
                                carMakeText.getText().toString().trim(), carModel);
                    }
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
            years = new ArrayList<>();

            carModelText.setText("");
            carMakeText.setText("");
            carYearText.setText("");

            ArrayList<CarModel> carModels = CarModel.getCarModels(jsonElement);
            if (gasolineText.getVisibility() == View.VISIBLE) {
                for (int i = 0; i < carModels.size(); i++) {
                    years.add(carModels.get(i).car_year);
                }
            }else {
                if (carModels.size() > 0){
                    if (carModels.get(0).car_year == Calendar.getInstance().get(Calendar.YEAR)){
                        years.add((carModels.get(0).car_year));
                        if (carModels.size() > 1){
                            years.add((carModels.get(1).car_year));
                        }
                    }else{
                        years.add((carModels.get(0).car_year));
                    }
                }
            }
            setSpinner(1);
        } else if (apiTag.equalsIgnoreCase(carMake)) {
            make = new ArrayList<>();
            models = new ArrayList<>();
            ArrayList<CarModel> carModels = CarModel.getCarModels(jsonElement);

            for (int i = 0; i < carModels.size(); i++) {
                make.add(carModels.get(i).car_make);
            }

            setSpinner(2);
        } else if (apiTag.equalsIgnoreCase(carModel)) {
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

            if (autoMobileAuditModel != null && firstTimeLoad) {
                firstTimeLoad = false;
                if (autoMobileAuditModel.nr_can_car_year != 0) {
                    co2ttw = 0;
                    co2wtt = autoMobileAuditModel.nr_can_car_co2_emission;

                    carModelText.setText(autoMobileAuditModel.nr_can_car_model);
                    carMakeText.setText(autoMobileAuditModel.nr_can_car_make);
                    carYearText.setText(autoMobileAuditModel.nr_can_car_year + "");
                }
            }

            if (getIntent().getBooleanExtra("isAutoMobileChoose", false) && !isDone){
                isDone = true;
                if(years.size() > 0) {
                    carYearText.setText(years.get(0) + "");
                }

                boolean isGas = getIntent().getBooleanExtra("isGas", false);
                boolean isEVPhev = getIntent().getBooleanExtra("isEVPhev", false);


                if (isGas){
                    CarModel carModel = getIntent().getParcelableExtra("carModel1");
                    if (carModel != null){
                        carModelText.setText(carModel.car_model);
                        carMakeText.setText(carModel.car_make);
                        carYearText.setText(carModel.car_year + "");

                        carModelM = carModel;
                    }
                }else if (isEVPhev){
                    CarModel carModel = getIntent().getParcelableExtra("carModel2");
                    if (carModel != null){
                        carModelText.setText(carModel.car_model);
                        carMakeText.setText(carModel.car_make);
                        carYearText.setText(carModel.car_year + "");

                        carModelM = carModel;
                    }
                }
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
                    if (vehicleType == 1) {
                        getGasolineCarMake(SelectYourCar.this, years.get(i), carMake);
                    } else if (vehicleType == 2) {
                            getElectricalCarMake(SelectYourCar.this, years.get(i), carMake);
                    }  else if (vehicleType == 3) {

                            getHybridCarMake(SelectYourCar.this, years.get(i), carMake);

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

                    if (vehicleType == 1) {
                        getGasolineCarModel(SelectYourCar.this, carYearText.getText().toString().trim(),
                                make.get(i), carModel);
                    } else if (vehicleType == 2) {
                            getElectricalCarModel(SelectYourCar.this, carYearText.getText().toString().trim(),
                                    make.get(i), carModel);
                    } else if (vehicleType == 3) {
                            getHybridCarModel(SelectYourCar.this, carYearText.getText().toString().trim(),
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

                    carModelM = carModels.get(i);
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

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 111 && resultCode == RESULT_OK){
            if (data != null) {
                boolean carOneAdded = data.getBooleanExtra("carOneAdded", false);
                boolean carTwoAdded = data.getBooleanExtra("carTwoAdded", false);
                isElectricEvPhev = data.getBooleanExtra("isElectricEvPhev", false);

                if (carOneAdded){
                    carModel1 = data.getParcelableExtra("carModel1");
                }
                if (carTwoAdded){
                    carModel2 = data.getParcelableExtra("carModel2");
                }
            }
        }
    }
}
