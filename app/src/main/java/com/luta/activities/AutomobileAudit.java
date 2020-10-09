package com.luta.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.addisonelliott.segmentedbutton.SegmentedButton;
import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.baseclass.BaseActivity;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.StatesListModel;
import com.luta.models.VincentricCarModel;
import com.luta.models.VincentricGasCostResponseModel;
import com.luta.models.VincentricGasEvCostModel;
import com.luta.utils.Commons;
import com.luta.utils.NDSpinner;

import java.util.ArrayList;

import static com.luta.utils.Commons.getGasCosting;
import static com.luta.utils.Commons.stateApi;

public class AutomobileAudit extends BaseActivity implements ResponseInterface {

    private ImageView carChoiceOneButton, carChoiceTwoButton;
    private ArrayList<String> provinces = new ArrayList<>();
    private ArrayList<StatesListModel> statesListModel = new ArrayList<>();
    private NDSpinner provinceSpinner;
    private TextView provinceTextData;
    private TextView totalCostTextData1;
    private TextView totalCostTextData2;
    private TextView carOneTextView;
    private TextView carTwoTextView;
    private boolean isFirst;
    private String annualMilleage = "10000";
    private String period = "36";
    private ArrayList<VincentricGasCostResponseModel> vincentricGasEvCostModel = new ArrayList<>();
    private TextView trimDataText1;
    private TextView trimDataText2;
    private TextView yearTextData1;
    private TextView yearTextData2;
    private TextView makeTextData1;
    private TextView makeTextData2;
    private TextView modelTextData1;
    private TextView modelTextData2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_automobile_audit);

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
        TextView suggestedCarTextOne = findViewById(R.id.suggestedCarTextOne);
        TextView suggestedCarTextTwo = findViewById(R.id.suggestedCarTextTwo);
        yearTextData1 = findViewById(R.id.yearTextData1);
        yearTextData2 = findViewById(R.id.yearTextData2);
        makeTextData1 = findViewById(R.id.makeTextData1);
        makeTextData2 = findViewById(R.id.makeTextData2);
        modelTextData1 = findViewById(R.id.modelTextData1);
        modelTextData2 = findViewById(R.id.modelTextData2);
        trimDataText1 = findViewById(R.id.trimDataText1);
        trimDataText2 = findViewById(R.id.trimDataText2);
        TextView chooseYourOwnButton1 = findViewById(R.id.chooseYourOwnButton1);
        TextView chooseYourOwnButton2 = findViewById(R.id.chooseYourOwnButton2);
        TextView annualGHGEmissionTextAmount1 = findViewById(R.id.annualGHGEmissionTextAmount1);
        TextView annualGHGEmissionTextDta = findViewById(R.id.annualGHGEmissionTextDta);
        totalCostTextData1 = findViewById(R.id.totalCostTextData1);
        totalCostTextData2 = findViewById(R.id.totalCostTextData2);
        carOneTextView = findViewById(R.id.carOneTextView);
        carTwoTextView = findViewById(R.id.carTwoTextView);
        TextView saveButton = findViewById(R.id.saveButton);

        provinceSpinner = findViewById(R.id.provinceSpinner);

        totalCostTextData1.setOnClickListener(view -> {
            Intent intent = new Intent(AutomobileAudit.this, TotalCostofOwnership.class);
            intent.putExtra("vincentricGasEvCostModel", vincentricGasEvCostModel.get(0));
            startActivity(intent);
        });

        totalCostTextData2.setOnClickListener(view -> {
            Intent intent = new Intent(AutomobileAudit.this, TotalCostofOwnership.class);
            intent.putExtra("vincentricGasEvCostModel", vincentricGasEvCostModel.get(1));
            startActivity(intent);
        });

        backIcon.setOnClickListener(view -> finish());

        carChoiceOneButton.setOnClickListener(view -> setRadioButtonClick(0));

        carChoiceTwoButton.setOnClickListener(view -> setRadioButtonClick(1));

        int vc_trimid = getIntent().getIntExtra("vc_trimid", 0);
        getUserCarSuggestion(this, vc_trimid, Commons.getCaraSuggestion);
        getAllStatesOfCanada(this, Commons.stateApi);
    }

    private void setRadioButtonClick(int i) {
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
        if (apiTag.equalsIgnoreCase(Commons.getCaraSuggestion)) {
            ArrayList<VincentricCarModel> vincentricCarModels = VincentricCarModel.vincentricCarModels(jsonElement);

            if (vincentricCarModels.size() > 1) {
                VincentricGasEvCostModel vincentricGasEvCostModel = new VincentricGasEvCostModel(
                        vincentricCarModels.get(0).vc_trimid, vincentricCarModels.get(1).vc_trimid,
                        annualMilleage, period, provinceTextData.getText().toString().trim());
                getVincentricGasEvCost(this, vincentricGasEvCostModel, getGasCosting);

                carOneTextView.setText(vincentricCarModels.get(0).car_year + " " + vincentricCarModels.get(0).car_make
                        + " " + vincentricCarModels.get(0).car_model + " " + vincentricCarModels.get(0).body_style_name +
                        " " + vincentricCarModels.get(0).series);

                carTwoTextView.setText(vincentricCarModels.get(1).car_year + " " + vincentricCarModels.get(1).car_make
                        + " " + vincentricCarModels.get(1).car_model + " " + vincentricCarModels.get(1).body_style_name +
                        " " + vincentricCarModels.get(1).series);

                yearTextData1.setText(vincentricCarModels.get(0).car_year + "");
                yearTextData2.setText(vincentricCarModels.get(1).car_year + "");

                modelTextData1.setText(vincentricCarModels.get(0).car_model);
                modelTextData2.setText(vincentricCarModels.get(1).car_model);

                makeTextData1.setText(vincentricCarModels.get(0).car_make);
                makeTextData2.setText(vincentricCarModels.get(1).car_make);

                trimDataText1.setText(vincentricCarModels.get(0).body_style_name + " " + vincentricCarModels.get(0).series);
                trimDataText2.setText(vincentricCarModels.get(1).body_style_name + " " + vincentricCarModels.get(1).series);
            }
        } else if (apiTag.equalsIgnoreCase(stateApi)) {
            statesListModel = StatesListModel.getStates(jsonElement);
            for (int i = 0; i < statesListModel.size(); i++) {
                provinces.add(statesListModel.get(i).state_name);
            }
            setSpinners();
        } else if (apiTag.equalsIgnoreCase(getGasCosting)) {
            vincentricGasEvCostModel = VincentricGasCostResponseModel.getGasCosting(jsonElement);

            double cost1 = 0;
            double cost2 = 0;
            for (int i = 0; i < vincentricGasEvCostModel.size(); i++) {
                VincentricGasCostResponseModel vin = vincentricGasEvCostModel.get(i);
                if (i == 0) {
                    cost1 = vin.Dep + vin.Fees + vin.Fin + vin.Fuel + vin.Ins + vin.Maint + vin.Rep;
                } else {
                    cost2 = vin.Dep + vin.Fees + vin.Fin + vin.Fuel + vin.Ins + vin.Maint + vin.Rep;
                }
            }

            totalCostTextData1.setText(cost1 + "");
            totalCostTextData2.setText(cost2 + "");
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
                    return;
                }
                provinceTextData.setText(provinces.get(i));
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
    }
}