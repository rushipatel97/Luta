package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.addCar;
import static com.luta.trees.utils.Commons.eGetMakeApi;
import static com.luta.trees.utils.Commons.eGetModelApi;
import static com.luta.trees.utils.Commons.eGetYearApi;
import static com.luta.trees.utils.Commons.gasolineGetMakeApi;
import static com.luta.trees.utils.Commons.gasolineGetModelApi;
import static com.luta.trees.utils.Commons.gasolineGetYearApi;
import static com.luta.trees.utils.Commons.pGetMakeApi;
import static com.luta.trees.utils.Commons.pGetModelApi;
import static com.luta.trees.utils.Commons.pGetYearApi;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.addisonelliott.segmentedbutton.SegmentedButton;
import com.addisonelliott.segmentedbutton.SegmentedButtonGroup;
import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.CarModel;
import com.luta.trees.models.UserCarModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.luta.trees.utils.NDSpinner;

import java.util.ArrayList;

public class AddCar extends BaseActivity implements ResponseInterface {

    private ArrayList<String> years = new ArrayList<>();
    private ArrayList<String> makes = new ArrayList<>();
    private ArrayList<String> models = new ArrayList<>();
    private int vehicleType = 2;
    private UserCarModel userCarModel;
    private boolean updateCar;
    private boolean isFromRewards;
    private boolean oldCar;
    private boolean isFirstTime;
    private TextView carYearText, carMakeText, carModelText;
    private NDSpinner carYearSpinner, carMakeSpinner, carModelSpinner;
    private boolean isAdapterSet;
    private CarModel carModel;
    private ArrayList<CarModel> carModels = new ArrayList<>();
    private boolean isFromKey;
    private boolean isOnBoarding;
    private boolean isPermissionChange;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_car);

        ImageView backButton = findViewById(R.id.backIcon);
        TextView titleText = findViewById(R.id.titleText);
        carYearText = findViewById(R.id.carYearText);
        carMakeText = findViewById(R.id.carMakeText);
        carModelText = findViewById(R.id.carModelText);
        TextView nextButton = findViewById(R.id.nextButton);
        SegmentedButton gasolineText = findViewById(R.id.gasolineText);
        SegmentedButton hybridText = findViewById(R.id.hybridText);
        SegmentedButton electricText = findViewById(R.id.electricText);
        carYearSpinner = findViewById(R.id.carYearSpinner);
        carMakeSpinner = findViewById(R.id.carMakeSpinner);
        carModelSpinner = findViewById(R.id.carModelSpinner);
        SegmentedButtonGroup tabsView = findViewById(R.id.tabsView);
        TextView skipTextView = findViewById(R.id.skipTextView);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                gasolineText.setSelectedBackground(backgroundColor);
                hybridText.setSelectedBackground(backgroundColor);
                electricText.setSelectedBackground(backgroundColor);
                nextButton.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
            }
        }
        isOnBoarding = getIntent().getBooleanExtra("isOnBoarding", false);
        isPermissionChange = getIntent().getBooleanExtra("isPermissionChange", false);

        if (isOnBoarding) {
            skipTextView.setVisibility(View.VISIBLE);
            //backButton.setVisibility(View.GONE);
        }

        gasolineText.setOnClickListener(view -> {
            vehicleType = 2;
            getGasolineCarYear(this, gasolineGetYearApi);
        });

        electricText.setOnClickListener(view -> {
            vehicleType = 0;
            getElectricalCarYear(this, eGetYearApi);
        });

        hybridText.setOnClickListener(view -> {
            vehicleType = 1;
            getHybridCarYear(this, pGetYearApi);
        });

        skipTextView.setOnClickListener(view -> {
            if (isPermissionChange) {
                setResult(RESULT_OK);
                finish();
                return;
            }
            Intent intent = new Intent(this, FoodControlV1.class);
            startActivity(intent);
        });

        backButton.setOnClickListener(view -> {
            if (isPermissionChange) {
                setResult(RESULT_OK);
                finish();
                return;
            }
            finish();
        });

        updateCar = getIntent().getBooleanExtra("updateCar", false);
        isFromRewards = getIntent().getBooleanExtra("isFromRewards", false);
        oldCar = getIntent().getBooleanExtra("oldCar", false);

        if (updateCar) {
            titleText.setText(getString(R.string.update_car_text));
            userCarModel = getIntent().getParcelableExtra("carModel");

            if (userCarModel.car_type.equalsIgnoreCase("0")) {
                tabsView.setPosition(2, false);
            } else if (userCarModel.car_type.equalsIgnoreCase("1")) {
                tabsView.setPosition(1, false);
            } else {
                tabsView.setPosition(0, false);
            }

            vehicleType = Integer.parseInt(userCarModel.car_type);
            nextButton.setText(getString(R.string.update_text));
        } else {
            titleText.setText(getString(R.string.add_car_text));
            nextButton.setText(getString(R.string.add_text));
        }

        if (isFromRewards) {
            titleText.setText(getString(R.string.select_car_text));
            if (oldCar) {
                titleText.setText(getString(R.string.select_new_car_text));
            }
        }

        nextButton.setOnClickListener(view -> {
            if (carYearText.getText().toString().equalsIgnoreCase("")) {
                Commons.showSnackbar(AddCar.this, getString(R.string.please_enter_car_year), false);
            } else if (carMakeText.getText().toString().equalsIgnoreCase("")) {
                Commons.showSnackbar(AddCar.this, getString(R.string.please_enter_car_make), false);
            } else if (carModelText.getText().toString().equalsIgnoreCase("")) {
                Commons.showSnackbar(AddCar.this, getString(R.string.please_enter_car_model), false);
            } else {
                if (isFromRewards) {
                    if (oldCar) {
                        showDialog(this);
                        return;
                    }
                    Intent intent = new Intent(this, AddCar.class);
                    intent.putExtra("carId", this.carModel.id);
                    intent.putExtra("vehicleType", vehicleType);
                    intent.putExtra("isFromRewards", isFromRewards);
                    intent.putExtra("oldCar", true);
                    startActivity(intent);
                } else {


                    boolean isOld = false;
                    if (updateCar) {
                        if (carYearText.getText().toString().trim().equalsIgnoreCase(String.valueOf(userCarModel.carInfo.car_year))) {
                            if (carMakeText.getText().toString().trim().equalsIgnoreCase(userCarModel.carInfo.car_make)) {
                                if (carModelText.getText().toString().trim().equalsIgnoreCase(userCarModel.carInfo.car_model)) {
                                    isOld = true;
                                }
                            }
                        }
                    }

                    if (isOld) {
                        UserCarModel userCarModel = new UserCarModel();
                        userCarModel.carInfo = this.userCarModel.carInfo;
                        userCarModel.fk_user_id = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
                        userCarModel.car_type = this.userCarModel.car_type;
                        userCarModel.fk_car_id = this.userCarModel.carInfo.id;
                        if (updateCar) {
                            updateUserCar(this, this.userCarModel.id, userCarModel, Commons.updateCar);
                        } else {
                            addUserCar(this, userCarModel, addCar);
                        }
                    } else {
                        CarModel carModel = new CarModel();
                        carModel.car_make = carMakeText.getText().toString().trim();
                        carModel.car_model = carModelText.getText().toString().trim();
                        carModel.car_year = Integer.parseInt(carYearText.getText().toString().trim());
                        carModel.vehicle_class = this.carModel.vehicle_class;
                        carModel.motor_size = this.carModel.motor_size;
                        carModel.co2_emission = this.carModel.co2_emission;

                        UserCarModel userCarModel = new UserCarModel();
                        userCarModel.carInfo = carModel;
                        userCarModel.fk_user_id = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
                        userCarModel.car_type = String.valueOf(vehicleType);
                        userCarModel.fk_car_id = this.carModel.id;
                        if (updateCar) {
                            updateUserCar(this, this.userCarModel.id, userCarModel, Commons.updateCar);
                        } else {
                            addUserCar(this, userCarModel, addCar);
                        }
                    }
                }
            }
        });

        carYearText.setOnClickListener(view -> {
            if (years == null || years.size() == 0) {
                if (vehicleType == 0) {
                    getElectricalCarYear(this, eGetYearApi);
                } else if (vehicleType == 1) {
                    getHybridCarYear(this, pGetYearApi);
                } else {
                    getGasolineCarYear(this, gasolineGetYearApi);
                }
                return;
            }
            carYearSpinner.performClick();
        });

        carMakeText.setOnClickListener(view -> {
            if (makes == null || makes.size() == 0) {
                if (!carYearText.getText().toString().trim().isEmpty()) {
                    isFromKey = true;
                    if (vehicleType == 2) {
                        getGasolineCarMake(AddCar.this, Integer.parseInt(carYearText.getText().toString().trim()), gasolineGetMakeApi);
                    } else if (vehicleType == 1) {
                        getHybridCarMake(AddCar.this, Integer.parseInt(carYearText.getText().toString().trim()), pGetMakeApi);
                    } else {
                        getElectricalCarMake(AddCar.this, Integer.parseInt(carYearText.getText().toString().trim()), eGetMakeApi);
                    }
                }
                return;
            }
            carMakeSpinner.performClick();
        });

        carModelText.setOnClickListener(view -> {
            if (models == null || models.size() == 0) {
                isFromKey = true;
                if (vehicleType == 2) {
                    getGasolineCarModel(AddCar.this, carYearText.getText().toString().trim(), carMakeText.getText().toString().trim(), gasolineGetModelApi);
                } else if (vehicleType == 1) {
                    getHybridCarModel(AddCar.this, carYearText.getText().toString().trim(), carMakeText.getText().toString().trim(), pGetModelApi);
                } else {
                    getElectricalCarModel(AddCar.this, carYearText.getText().toString().trim(), carMakeText.getText().toString().trim(), eGetModelApi);
                }
                return;
            }
            carModelSpinner.performClick();
        });

        if (vehicleType == 0) {
            getElectricalCarYear(this, eGetYearApi);
        } else if (vehicleType == 1) {
            getHybridCarYear(this, pGetYearApi);
        } else {
            getGasolineCarYear(this, gasolineGetYearApi);
        }
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(addCar)) {
            Commons.showSnackbar(this, getString(R.string.str_car_added), true);
            UserCarModel userCarModel = UserCarModel.userCarModel(jsonElement);

            if (isOnBoarding && isPermissionChange) {
                setResult(RESULT_OK);
                finish();
            } else if (isOnBoarding) {
                Intent intent = new Intent(this, FoodControlV1.class);
                startActivity(intent);
            } else {
                Intent intent = new Intent();
                intent.putExtra("carInfo", userCarModel);
                setResult(RESULT_OK, intent);
                finish();
            }
        } else if (apiTag.equalsIgnoreCase(Commons.updateCar)) {
            Commons.showSnackbar(this, getString(R.string.str_car_update), true);
            UserCarModel userCarModel = UserCarModel.userCarModel(jsonElement);
            Intent intent = new Intent();
            intent.putExtra("carInfo", userCarModel);
            setResult(RESULT_OK, intent);
            finish();
        } else if (apiTag.equalsIgnoreCase(pGetYearApi)) {
            ArrayList<CarModel> carModels = CarModel.getCarModels(jsonElement);
            years = new ArrayList<>();
            makes = new ArrayList<>();
            models = new ArrayList<>();
            for (int i = 0; i < carModels.size(); i++) {
                years.add(carModels.get(i).car_year + "");
            }
            setSpinner(1);
        } else if (apiTag.equalsIgnoreCase(pGetModelApi)) {
            carModels = CarModel.getCarModels(jsonElement);
            models = new ArrayList<>();
            for (int i = 0; i < carModels.size(); i++) {
                models.add(carModels.get(i).car_model + " " + String.format("%.2f", carModels.get(i).engine_size) + " " + carModels.get(i).transmission);
            }
            setSpinner(3);
        } else if (apiTag.equalsIgnoreCase(pGetMakeApi)) {
            ArrayList<CarModel> carModels = CarModel.getCarModels(jsonElement);
            makes = new ArrayList<>();
            models = new ArrayList<>();
            for (int i = 0; i < carModels.size(); i++) {
                makes.add(carModels.get(i).car_make);
            }
            setSpinner(2);
        } else if (apiTag.equalsIgnoreCase(eGetYearApi)) {
            ArrayList<CarModel> carModels = CarModel.getCarModels(jsonElement);
            years = new ArrayList<>();
            makes = new ArrayList<>();
            models = new ArrayList<>();
            for (int i = 0; i < carModels.size(); i++) {
                years.add(carModels.get(i).car_year + "");
            }
            setSpinner(1);
        } else if (apiTag.equalsIgnoreCase(eGetMakeApi)) {
            ArrayList<CarModel> carModels = CarModel.getCarModels(jsonElement);
            makes = new ArrayList<>();
            models = new ArrayList<>();
            for (int i = 0; i < carModels.size(); i++) {
                makes.add(carModels.get(i).car_make);
            }
            setSpinner(2);
        } else if (apiTag.equalsIgnoreCase(eGetModelApi)) {
            carModels = CarModel.getCarModels(jsonElement);

            models = new ArrayList<>();
            for (int i = 0; i < carModels.size(); i++) {
                models.add(carModels.get(i).car_model + " " + String.format("%.2f", carModels.get(i).engine_size) + " " + carModels.get(i).transmission);
            }
            setSpinner(3);
        } else if (apiTag.equalsIgnoreCase(gasolineGetYearApi)) {
            ArrayList<CarModel> carModels = CarModel.getCarModels(jsonElement);
            years = new ArrayList<>();
            makes = new ArrayList<>();
            models = new ArrayList<>();
            for (int i = 0; i < carModels.size(); i++) {
                years.add(carModels.get(i).car_year + "");
            }
            setSpinner(1);
        } else if (apiTag.equalsIgnoreCase(gasolineGetMakeApi)) {
            ArrayList<CarModel> carModels = CarModel.getCarModels(jsonElement);
            makes = new ArrayList<>();
            models = new ArrayList<>();
            for (int i = 0; i < carModels.size(); i++) {
                makes.add(carModels.get(i).car_make);
            }
            setSpinner(2);
        } else if (apiTag.equalsIgnoreCase(gasolineGetModelApi)) {
            carModels = CarModel.getCarModels(jsonElement);
            models = new ArrayList<>();
            for (int i = 0; i < carModels.size(); i++) {
                models.add(carModels.get(i).car_model + " " + String.format("%.2f", carModels.get(i).engine_size) + " " + carModels.get(i).transmission);
            }

            setSpinner(3);
        }
    }

    private void setSpinner(int which) {

        if (which == 1) {
            carMakeText.setText("");
            carModelText.setText("");
            carYearText.setText("");

            if (!isFirstTime && updateCar) {
                isFirstTime = true;
                carMakeText.setText(userCarModel.carInfo.car_make);
                carModelText.setText(userCarModel.carInfo.car_model);
                carYearText.setText(userCarModel.carInfo.car_year + "");
            }

            isAdapterSet = true;
            ArrayAdapter<String> spinnerAdapter1 = new ArrayAdapter<>(this, R.layout.activity_spinner, years);
            spinnerAdapter1.setDropDownViewResource(R.layout.activity_spinner);
            carYearSpinner.setAdapter(spinnerAdapter1);

            carYearSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                    if (isAdapterSet) {
                        isAdapterSet = false;
                        return;
                    }
                    carYearText.setText(years.get(i));

                    if (vehicleType == 2) {
                        getGasolineCarMake(AddCar.this, Integer.parseInt(years.get(i)), gasolineGetMakeApi);
                    } else if (vehicleType == 1) {
                        getHybridCarMake(AddCar.this, Integer.parseInt(years.get(i)), pGetMakeApi);
                    } else {
                        getElectricalCarMake(AddCar.this, Integer.parseInt(years.get(i)), eGetMakeApi);
                    }
                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });
        } else if (which == 2) {
            carMakeText.setText("");
            carModelText.setText("");
            isAdapterSet = true;
            ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, R.layout.activity_spinner, makes);
            spinnerAdapter.setDropDownViewResource(R.layout.activity_spinner);
            carMakeSpinner.setAdapter(spinnerAdapter);

            carMakeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                    if (isAdapterSet) {
                        isAdapterSet = false;
                        return;
                    }
                    carMakeText.setText(makes.get(i));

                    if (vehicleType == 2) {
                        getGasolineCarModel(AddCar.this, carYearText.getText().toString().trim(), makes.get(i), gasolineGetModelApi);
                    } else if (vehicleType == 1) {
                        getHybridCarModel(AddCar.this, carYearText.getText().toString().trim(), makes.get(i), pGetModelApi);
                    } else {
                        getElectricalCarModel(AddCar.this, carYearText.getText().toString().trim(), makes.get(i), eGetModelApi);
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
            carModelText.setText("");
            isAdapterSet = true;
            ArrayAdapter<String> spinnerAdapter2 = new ArrayAdapter<>(this, R.layout.activity_spinner, models);
            spinnerAdapter2.setDropDownViewResource(R.layout.activity_spinner);
            carModelSpinner.setAdapter(spinnerAdapter2);

            carModelSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                    if (isAdapterSet) {
                        isAdapterSet = false;
                        return;
                    }

                    carModel = carModels.get(i);
                    carModelText.setText(models.get(i));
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

    public void showDialog(Activity activity) {
        final Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.popup_km_add);

        TextView submit = dialog.findViewById(R.id.updateProfileText);
        TextView cancel = dialog.findViewById(R.id.cancelText);
        EditText kmsEditText = dialog.findViewById(R.id.kmsEditText);

        cancel.setOnClickListener(view -> dialog.cancel());

        submit.setOnClickListener(view -> {

            String kmsEditTextStr = kmsEditText.getText().toString().trim();
            if (kmsEditTextStr.equalsIgnoreCase("")) {
                showMessage(getString(R.string.please_enter_kms_drive));
                return;
            }

            Intent intent = new Intent(this, UploadProofOfPurchase.class);
            intent.putExtra("carId", getIntent().getIntExtra("carId", 0));
            intent.putExtra("vehicleType", getIntent().getIntExtra("vehicleType", 0));
            intent.putExtra("newcarId", this.carModel.id);
            intent.putExtra("newvehicleType", vehicleType);
            intent.putExtra("isFromRewards", isFromRewards);
            intent.putExtra("kms", kmsEditTextStr);
            startActivity(intent);
            dialog.cancel();
        });

        dialog.show();
    }

    @Override
    public void onBackPressed() {
        if (!isPermissionChange) {
            super.onBackPressed();
        }
    }
}