package com.luta.carbon.calculator.activities;

import static com.luta.carbon.calculator.utils.Commons.getGasCosting;
import static com.luta.carbon.calculator.utils.Commons.getStateString;
import static com.luta.carbon.calculator.utils.Commons.showSnackbar;
import static com.luta.carbon.calculator.utils.Commons.stateApi;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.addisonelliott.segmentedbutton.SegmentedButton;
import com.google.gson.JsonElement;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.baseclass.BaseActivity;
import com.luta.carbon.calculator.interfaces.ResponseInterface;
import com.luta.carbon.calculator.models.AirConditionAuditModel;
import com.luta.carbon.calculator.models.AutoMobileAuditModel;
import com.luta.carbon.calculator.models.CarModel;
import com.luta.carbon.calculator.models.FurnaceAuditModel;
import com.luta.carbon.calculator.models.StatesListModel;
import com.luta.carbon.calculator.models.VincentricGasCostResponseModel;
import com.luta.carbon.calculator.utils.Commons;
import com.luta.carbon.calculator.utils.LutaPreferences;
import com.luta.carbon.calculator.utils.NDSpinner;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Locale;

public class AutomobileAuditOld extends BaseActivity implements ResponseInterface {

    private ImageView carChoiceOneButton, carChoiceTwoButton;
    private ArrayList<String> provinces = new ArrayList<>();
    private ArrayList<StatesListModel> statesListModel = new ArrayList<>();
    private NDSpinner provinceSpinner;
    private TextView provinceTextData;
    private TextView annualGHGEmissionTextAmount1;
    private TextView annualGHGEmissionTextAmount2;
    private TextView annualGHGEmissionTextAmount3;
    private TextView annualGHGEmissionTextDta2;
    /*    private TextView totalCostTextData1;
        private TextView totalCostTextData2;*/
    private TextView carOneTextView;
    private TextView carTwoTextView;
    private boolean isFirst;
    private String annualMilleage = "10000";
    private String period = "36";
    //private ArrayList<VincentricGasCostResponseModel> vincentricGasEvCostModel = new ArrayList<>();
    /*private TextView trimDataText1;
    private TextView trimDataText2;*/
    private TextView yearTextData1;
    private TextView yearTextData2;
    private TextView makeTextData1;
    private TextView makeTextData2;
    private TextView modelTextData1;
    private TextView modelTextData2;
    private ArrayList<CarModel> vincentricCarModels = new ArrayList<>();
    private int vc_trimid;
    private double co2ttw;
    private double co2wtt;
    private int selectedCar = 1;
    private double cost1 = 0;
    private double cost2 = 0;
    private boolean isFromEdit;
    private boolean isFuranceAdded;
    private boolean isAirConditionAdded;
    private boolean isAutoMobileAdded;
    public AutoMobileAuditModel autoMobileAuditModel;
    public AirConditionAuditModel airConditionAuditModel;
    public FurnaceAuditModel furnaceAuditModel;
    public static DecimalFormat form = new DecimalFormat("0.00");
    private boolean carTwoAdded;
    private boolean carOneAdded;
    private boolean isElectricEvPhev;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_automobile_audit);

        isFromEdit = getIntent().getBooleanExtra("isFromEdit", false);
        vc_trimid = getIntent().getIntExtra("vc_trimid", 0);
        co2wtt = getIntent().getDoubleExtra("co2wtt", 0);
        co2ttw = getIntent().getDoubleExtra("co2ttw", 0);

        furnaceAuditModel = getIntent().getParcelableExtra("furnaceAuditModel");
        airConditionAuditModel = getIntent().getParcelableExtra("airConditionAuditModel");
        autoMobileAuditModel = getIntent().getParcelableExtra("autoMobileAuditModel");
        isFuranceAdded = getIntent().getBooleanExtra("isFuranceAdded", false);
        isAirConditionAdded = getIntent().getBooleanExtra("isAirConditionAdded", false);
        isAutoMobileAdded = getIntent().getBooleanExtra("isAutoMobileAdded", false);

        vincentricCarModels.add(new CarModel());
        vincentricCarModels.add(new CarModel());
        setIds();
    }

    private void setIds() {
        ImageView backIcon = findViewById(R.id.backIcon);
        carChoiceOneButton = findViewById(R.id.carChoiceOneButton);
        carChoiceTwoButton = findViewById(R.id.carChoiceTwoButton);
        SegmentedButton text10000 = findViewById(R.id.text10000);
        SegmentedButton text20000 = findViewById(R.id.text20000);
        SegmentedButton text30000 = findViewById(R.id.text30000);
        provinceTextData = findViewById(R.id.provinceTextData);
        yearTextData1 = findViewById(R.id.yearTextData1);
        yearTextData2 = findViewById(R.id.yearTextData2);
        makeTextData1 = findViewById(R.id.makeTextData1);
        makeTextData2 = findViewById(R.id.makeTextData2);
        modelTextData1 = findViewById(R.id.modelTextData1);
        modelTextData2 = findViewById(R.id.modelTextData2);
        /*trimDataText1 = findViewById(R.id.trimDataText1);
        trimDataText2 = findViewById(R.id.trimDataText2);*/
        annualGHGEmissionTextAmount1 = findViewById(R.id.annualGHGEmissionTextAmount1);
        annualGHGEmissionTextAmount2 = findViewById(R.id.annualGHGEmissionTextAmount2);
        annualGHGEmissionTextAmount3 = findViewById(R.id.annualGHGEmissionTextAmount3);
        carOneTextView = findViewById(R.id.carOneTextView);
        carTwoTextView = findViewById(R.id.carTwoTextView);
        provinceSpinner = findViewById(R.id.provinceSpinner);
        TextView saveButton = findViewById(R.id.saveButton);
        TextView chooseYourOwnButton1 = findViewById(R.id.chooseYourOwnButton1);
        TextView chooseYourOwnButton2 = findViewById(R.id.chooseYourOwnButton2);
        /*SegmentedButton text3Years = findViewById(R.id.text3Years);
        SegmentedButton text5Years = findViewById(R.id.text5Years);
        SegmentedButton text7Years = findViewById(R.id.text7Years);
        annualGHGEmissionTextDta2 = findViewById(R.id.annualGHGEmissionTextDta);
        totalCostTextData1 = findViewById(R.id.totalCostTextData1);
        totalCostTextData2 = findViewById(R.id.totalCostTextData2);*/
        /*ImageView information1 = findViewById(R.id.information1);
        ImageView information2 = findViewById(R.id.information2);*/

        chooseYourOwnButton1.setOnClickListener(view -> {
            Intent intent = new Intent(this, SelectYourCar.class);
            intent.putExtra("isGas", true);
            startActivityForResult(intent, 111);
        });

        chooseYourOwnButton2.setOnClickListener(view -> {
            Intent intent = new Intent(this, SelectYourCar.class);
            intent.putExtra("isEVPhev", true);
            startActivityForResult(intent, 112);
        });

        text10000.setOnClickListener(view -> {
            annualMilleage = "10000";
            callCostingApi();
        });
        text20000.setOnClickListener(view -> {
            annualMilleage = "20000";
            callCostingApi();
        });
        text30000.setOnClickListener(view -> {
            annualMilleage = "30000";
            callCostingApi();
        });

        /*text3Years.setOnClickListener(view -> {
            period = "36";
            callCostingApi();
        });

        text5Years.setOnClickListener(view -> {
            period = "60";
            callCostingApi();
        });

        text7Years.setOnClickListener(view -> {
            period = "84";
            callCostingApi();
        });*/

        /*totalCostTextData1.setOnClickListener(view -> {
            Intent intent = new Intent(AutomobileAudit.this, TotalCostofOwnership.class);
            intent.putExtra("vincentricGasEvCostModel", vincentricGasEvCostModel.get(0));
            intent.putExtra("period", period);
            intent.putExtra("carName", carOneTextView.getText().toString().trim());
            startActivity(intent);
        });

        information1.setOnClickListener(view -> {
            Intent intent = new Intent(AutomobileAudit.this, TotalCostofOwnership.class);
            intent.putExtra("vincentricGasEvCostModel", vincentricGasEvCostModel.get(0));
            intent.putExtra("period", period);
            intent.putExtra("carName", carOneTextView.getText().toString().trim());
            startActivity(intent);
        });

        totalCostTextData2.setOnClickListener(view -> {
            Intent intent = new Intent(AutomobileAudit.this, TotalCostofOwnership.class);
            intent.putExtra("vincentricGasEvCostModel", vincentricGasEvCostModel.get(1));
            intent.putExtra("period", period);
            intent.putExtra("carName", carTwoTextView.getText().toString().trim());
            startActivity(intent);
        });

        information2.setOnClickListener(view -> {
            Intent intent = new Intent(AutomobileAudit.this, TotalCostofOwnership.class);
            intent.putExtra("vincentricGasEvCostModel", vincentricGasEvCostModel.get(1));
            intent.putExtra("period", period);
            intent.putExtra("carName", carTwoTextView.getText().toString().trim());
            startActivity(intent);
        });*/

        backIcon.setOnClickListener(view -> finish());

        carChoiceOneButton.setOnClickListener(view -> setRadioButtonClick(0));

        carChoiceTwoButton.setOnClickListener(view -> setRadioButtonClick(1));

        saveButton.setOnClickListener(view -> {
            if (provinceTextData.getText().toString().equalsIgnoreCase("")) {
                showMessage(getString(R.string.select_province_text));
                return;
            }

            if (!carOneAdded) {
                showMessage(getString(R.string.selectcar1));
                return;
            }

            if (!carTwoAdded) {
                showMessage(getString(R.string.selectcar2));
                return;
            }

            AutoMobileAuditModel autoMobileAuditModel = new AutoMobileAuditModel();

            autoMobileAuditModel.fk_user_id = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            autoMobileAuditModel.selected_car_id = vincentricCarModels.get(selectedCar).id;
            if (selectedCar == 1) {
                autoMobileAuditModel.selected_car_cost = cost2;
                double value;
                if (isElectricEvPhev) {
                    value = (getss(0, 1));
                } else {
                    vincentricCarModels.size();
                    value = ((co2wtt * (Double.parseDouble(annualMilleage) / 1000)));
                }
                autoMobileAuditModel.selected_car_ghg_emission = value;
            } else {
                autoMobileAuditModel.selected_car_cost = cost1;
                /*double d = vincentricGasEvCostModel.get(0).EmissionsCO2TTW + vincentricGasEvCostModel.get(0).EmissionsCO2WTT;
                autoMobileAuditModel.selected_car_ghg_emission = d;*/
                autoMobileAuditModel.selected_car_ghg_emission = vincentricCarModels.get(0).co2_emission * (Double.parseDouble(annualMilleage) / 10000);
            }
            autoMobileAuditModel.user_car_vincentric_trimid = vc_trimid;
            autoMobileAuditModel.gasoline_car_vincentric_trimid = vincentricCarModels.get(0).id;

            double dd = co2ttw + co2wtt;

            autoMobileAuditModel.current_car_ghg_emission = dd * (Double.parseDouble(annualMilleage) / 10000);
            try {
                autoMobileAuditModel.current_car_cost = Double.parseDouble(form.format((dd))) * (Double.parseDouble(annualMilleage) / 10000);
            } catch (Exception e) {
                e.printStackTrace();
            }
            autoMobileAuditModel.ev_car_vincentric_trimid = vincentricCarModels.get(1).id;
            autoMobileAuditModel.kilometer_travel_per_year = annualMilleage;
            autoMobileAuditModel.province = provinceTextData.getText().toString().trim();
            //autoMobileAuditModel.yearofownership = period;
            autoMobileAuditModel.status = "1";
            //autoMobileAuditModel.vincentricCarModel = getIntent().getParcelableExtra("vincentricCarModel");

            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            if (userId == 0) {
                Intent intent = new Intent(this, SignUpScreen.class);
                intent.putExtra("isFromReportAdd", true);
                intent.putExtra("isAutomobileAuditSignup", true);
                intent.putExtra("isFromEdit", isFromEdit);
                intent.putExtra("autoMobileAuditModel", autoMobileAuditModel);
                startActivity(intent);
                return;
            }

            if (isFromEdit) {
                int id = getIntent().getIntExtra("automobileId", 0);
                updateAutoMobileAuditById(this, id, autoMobileAuditModel, Commons.updateAutomobileAPi);
            } else {
                addAutoMobileAudit(this, autoMobileAuditModel, Commons.postAutomobileAPi);
            }
        });

        //getUserCarSuggestion(this, vc_trimid, Commons.getCaraSuggestion);
        getAllStatesOfCanada(this, Commons.stateApi);

        callCostingApi();
    }

    private void setRadioButtonClick(int i) {
        if (provinceTextData.getText().toString().equalsIgnoreCase("")) {
            showMessage(getString(R.string.pro_text));
            return;
        }
        selectedCar = i;

        carChoiceOneButton.setImageResource(R.drawable.unselected_radio_button);
        carChoiceTwoButton.setImageResource(R.drawable.unselected_radio_button);

        if (i == 0) {
            carChoiceOneButton.setImageResource(R.drawable.selected_radio_button);
        } else {
            carChoiceTwoButton.setImageResource(R.drawable.selected_radio_button);
        }
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        /*if (apiTag.equalsIgnoreCase(Commons.getCaraSuggestion)) {
            vincentricCarModels = VincentricCarModel.vincentricCarModels(jsonElement);

            if (vincentricCarModels.size() > 1) {
                setCar1();
                setCar2();
                getAllStatesOfCanada(this, Commons.stateApi);
            }
        } else*/
        if (apiTag.equalsIgnoreCase(stateApi)) {
            statesListModel = StatesListModel.getStates(jsonElement);
            String language = Locale.getDefault().getDisplayLanguage();
            for (int i = 0; i < statesListModel.size(); i++) {

                if (language.equalsIgnoreCase("français")) {
                    String state = getStateString(statesListModel.get(i).state_name);
                    provinces.add(state);
                } else {
                    provinces.add(statesListModel.get(i).state_name);
                }
            }
            setSpinners();
            //callCostingApi();
        } else if (apiTag.equalsIgnoreCase(getGasCosting)) {
            ArrayList<VincentricGasCostResponseModel> vincentricGasEvCostModels = VincentricGasCostResponseModel.getGasCosting(jsonElement);

           /* if (vincentricGasEvCostModels.size() < 2) {
                return;
            }

            vincentricGasEvCostModel = new ArrayList<>();
            if (vincentricCarModels.get(0).id == vincentricGasEvCostModels.get(0).vc_Trimid) {
                vincentricGasEvCostModel.addAll(vincentricGasEvCostModels);
            } else {
                vincentricGasEvCostModel.add(vincentricGasEvCostModels.get(1));
                vincentricGasEvCostModel.add(vincentricGasEvCostModels.get(0));
            }

            cost1 = 0;
            cost2 = 0;

            for (int i = 0; i < vincentricGasEvCostModel.size(); i++) {
                VincentricGasCostResponseModel vin = vincentricGasEvCostModel.get(i);
                if (i == 0) {
                    cost1 = vin.Dep + vin.Fees + vin.Fin + vin.Fuel + vin.Ins + vin.Maint + vin.Rep;
                } else {
                    cost2 = vin.Dep + vin.Fees + vin.Fin + vin.Fuel + vin.Ins + vin.Maint + vin.Rep;
                }
            }

            *//*if (period.equalsIgnoreCase("36")) {
                cost1 = cost1 / 3;
                cost2 = cost2 / 3;
            } else if (period.equalsIgnoreCase("60")) {
                cost1 = cost1 / 5;
                cost2 = cost2 / 5;
            } else {
                cost1 = cost1 / 7;
                cost2 = cost2 / 7;
            }*//*
            //NumberFormat form = NumberFormat.getCurrencyInstance();

            *//*totalCostTextData1.setText("$" + form.format(cost1));
            totalCostTextData2.setText("$" + form.format(cost2));*//*
            double d = vincentricGasEvCostModel.get(0).EmissionsCO2TTW + vincentricGasEvCostModel.get(0).EmissionsCO2WTT;
            d = d * 1000;
            annualGHGEmissionTextAmount1.setText(Math.round(d) + getString(R.string.kg));
            annualGHGEmissionTextAmount2.setText(Math.round(getss()) + getString(R.string.kg));
            annualGHGEmissionTextAmount3.setText(Math.round(getss()) + getString(R.string.kg));*/
        } else if (apiTag.equalsIgnoreCase(Commons.updateAutomobileAPi) ||
                apiTag.equalsIgnoreCase(Commons.postAutomobileAPi)) {
            showSnackbar(this, "Audit Submitted", true);
            this.autoMobileAuditModel = AutoMobileAuditModel.autoMobileAuditModel(jsonElement);

            Intent intent = new Intent(this, EnergyReport.class);
            intent = getIntent(intent);
            intent.putExtra("showAuto", true);
            intent.putExtra("isFromEditOrAdd", true);
            startActivity(intent);
        }
    }

    private void setSpinners() {
        isFirst = true;
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, R.layout.activity_spinner, provinces);
        spinnerAdapter.setDropDownViewResource(R.layout.activity_spinner);
        provinceSpinner.setAdapter(spinnerAdapter);

        provinceSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (isFirst) {
                    isFirst = false;
                    /*String province = LutaPreferences.getInstance().getPref().getString(Commons.province, "");
                    if (province.equalsIgnoreCase("") || province.equalsIgnoreCase("0")){
                        showMessage("Please select a Province");
                        return;
                    }*/
                    provinceTextData.setText("Ontario");
                    //callCostingApi();
                    return;
                }
                provinceTextData.setText(provinces.get(i));
                callCostingApi();
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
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

    private void callCostingApi() {

        boolean isElectric = getIntent().getBooleanExtra("isElectric", false);
        if (isElectric) {
            double co2wtt = getIntent().getDoubleExtra("co2wtt", 0);
            annualGHGEmissionTextAmount1.setText(Math.round(getss(co2wtt, 1)) + getString(R.string.kg));
        } else {
            annualGHGEmissionTextAmount1.setText(Math.round(co2wtt * (Double.parseDouble(annualMilleage) / 1000)) + getString(R.string.kg));
        }

        if (vincentricCarModels.size() > 0 && carOneAdded) {
            annualGHGEmissionTextAmount2.setText(Math.round(vincentricCarModels.get(0).co2_emission * (Double.parseDouble(annualMilleage) / 1000)) + getString(R.string.kg));
        }

        if (isElectricEvPhev) {
            annualGHGEmissionTextAmount3.setText(Math.round(getss(0, 2)) + getString(R.string.kg));
        } else {
            if (vincentricCarModels.size() > 1 && carTwoAdded) {
                annualGHGEmissionTextAmount3.setText(Math.round(co2wtt * (Double.parseDouble(annualMilleage) / 1000)) + getString(R.string.kg));
            }
        }

        /*String language = Locale.getDefault().getDisplayLanguage();
        VincentricGasEvCostModel vincentricGasEvCostModel;
        if(vincentricCarModels.size() < 2){
            return;
        }
        if (language.equalsIgnoreCase("français")) {
            vincentricGasEvCostModel = new VincentricGasEvCostModel(
                    vincentricCarModels.get(0).id, vincentricCarModels.get(1).id,
                    annualMilleage*//*, period*//*, getStateEnglishString(provinceTextData.getText().toString().trim()));
        } else {
            vincentricGasEvCostModel = new VincentricGasEvCostModel(
                    vincentricCarModels.get(0).id, vincentricCarModels.get(1).id,
                    annualMilleage*//*, period*//*, (provinceTextData.getText().toString().trim()));
        }
        getVincentricGasEvCost(this, vincentricGasEvCostModel, getGasCosting);*/
    }

    private Double getss(double co2wtt, int index) {

        if (index == 1) {
            return co2wtt * (Double.parseDouble(annualMilleage) / 10000) * getDouble(provinceTextData.getText().toString().trim());
        }
        return Double.parseDouble(String.valueOf(vincentricCarModels.get(1).co2_emission))
                * (Double.parseDouble(annualMilleage) / 10000) * getDouble(provinceTextData.getText().toString().trim());
    }

    private double getDouble(String text) {
        switch (text) {
            case "Ontario":
                return 0.020;
            case "Alberta":
                return 0.800;
            case "British Columbia":
                return 0.010;
            case "Manitoba":
                return 0.002;
            case "New Brunswick":
            case "Nouveau-Brunswick":
                return 0.330;
            case "Newfoundland and Labrador":
            case "Terre-Neuve-et-Labrador":
                return 0.040;
            case "Northwest Territories":
            case "Territoires du nord-ouest":
                return 0.180;
            case "Nova Scotia":
            case "Nouvelle-Écosse":
                return 0.720;
            case "Nunavut":
                return 0.790;
            case "Prince Edward Island":
            case "Île-du-Prince-Édouard":
                return 0.330;
            case "Quebec":
            case "Québec":
                return 0.002;
            case "Saskatchewan":
                return 0.710;
            case "Yukon":
                return 0.057;
            case "Labrador":
                return 0.040;
            default:
                return 0.020;
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (data != null) {
            if (requestCode == 111 && resultCode == RESULT_OK) {
                vincentricCarModels.set(0, data.getParcelableExtra("vincentricCarModel"));
                setCar1();
                //callCostingApi();
            } else if (requestCode == 112 && resultCode == RESULT_OK) {
                vincentricCarModels.set(1, data.getParcelableExtra("vincentricCarModel"));
                isElectricEvPhev = data.getBooleanExtra("isElectric", false);
                setCar2();
                callCostingApi();
            }
        }
    }

    private void setCar1() {
        carOneTextView.setText(vincentricCarModels.get(0).car_year + " " + vincentricCarModels.get(0).car_make
                + " " + vincentricCarModels.get(0).car_model);
        yearTextData1.setText(vincentricCarModels.get(0).car_year + "");
        modelTextData1.setText(vincentricCarModels.get(0).car_model);
        makeTextData1.setText(vincentricCarModels.get(0).car_make);
        //trimDataText1.setText(vincentricCarModels.get(0).vehicle_class);

        carOneAdded = true;
        callCostingApi();
    }

    private void setCar2() {
        carTwoTextView.setText(vincentricCarModels.get(1).car_year + " " + vincentricCarModels.get(1).car_make
                + " " + vincentricCarModels.get(1).car_model);
        yearTextData2.setText(vincentricCarModels.get(1).car_year + "");
        modelTextData2.setText(vincentricCarModels.get(1).car_model);
        makeTextData2.setText(vincentricCarModels.get(1).car_make);
        //trimDataText2.setText(vincentricCarModels.get(1).vehicle_class);

        carTwoAdded = true;
        callCostingApi();
    }
}
