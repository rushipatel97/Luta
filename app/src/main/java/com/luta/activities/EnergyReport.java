package com.luta.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.addisonelliott.segmentedbutton.SegmentedButton;
import com.daasuu.ahp.AnimateHorizontalProgressBar;
import com.luta.R;
import com.luta.models.AirConditionAuditModel;
import com.luta.models.AutoMobileAuditModel;
import com.luta.models.FurnaceAuditModel;

public class EnergyReport extends AppCompatActivity {

    private String[] dropdownOptionStrings = {"Furnace", "Automobile", "Air Conditioning", "Total"};
    private boolean isGhgButtonSelected;
    private boolean isFuranceAdded;
    private boolean isAirConditionAdded;
    private boolean isAutoMobileAdded;
    public AutoMobileAuditModel autoMobileAuditModel;
    public AirConditionAuditModel airConditionAuditModel;
    public FurnaceAuditModel furnaceAuditModel;
    public RelativeLayout treeValueTextView;
    private TextView numOfTrees;
    private int valueCurrentGhgFurnace, valueOptimalGhgFurnace, valueEstimatedGhgFurnace, valueCurrent$$$Furnace, valueOptimal$$$Furnace, valueEstimated$$$Furnace;
    private int valueCurrentGhgAC, valueOptimalGhgAc, valueEstimatedGhgAC, valueCurrent$$$AC, valueOptimal$$$AC, valueEstimated$$$AC;
    private double valueCurrentGhgAutoMobile, valueOptimalGhgAutoMobile, valueEstimatedGhgAutoMobile;
    private int numOfTreesValueFurnace, numOfTreesValueAC;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_energy_report);

        furnaceAuditModel = getIntent().getParcelableExtra("furnaceAuditModel");
        airConditionAuditModel = getIntent().getParcelableExtra("airConditionAuditModel");
        autoMobileAuditModel = getIntent().getParcelableExtra("autoMobileAuditModel");
        isFuranceAdded = getIntent().getBooleanExtra("isFuranceAdded", false);
        isAirConditionAdded = getIntent().getBooleanExtra("isAirConditionAdded", false);
        isAutoMobileAdded = getIntent().getBooleanExtra("isAutoMobileAdded", false);

        setId();
    }

    private void setId() {
        TextView freeConsultasnButton = findViewById(R.id.freeConsultasnButton);
        TextView bookTestDriveButton = findViewById(R.id.bookTestDriveButton);
        TextView disclaimerTextView = findViewById(R.id.disclaimerTextView);
        TextView currentEstimatedAnnualEnergyCostValue = findViewById(R.id.currentEstimatedAnnualEnergyCostValue);
        TextView optimalAnnualEnegyValue = findViewById(R.id.optimalAnnualEnegyValue);
        TextView estimatedAnnualenergyCostReductionValue = findViewById(R.id.estimatedAnnualenergyCostReductionValue);
        AnimateHorizontalProgressBar currentEstimatedAnnualEnergyCostProgress = findViewById(R.id.currentEstimatedAnnualEnergyCostProgress);
        AnimateHorizontalProgressBar optimalAnnualEnegyProgressBar = findViewById(R.id.optimalAnnualEnegyProgressBar);
        AnimateHorizontalProgressBar estimatedAnnualenergyCostReduction = findViewById(R.id.estimatedAnnualenergyCostReduction);
        //TextView dropDownOptionText = findViewById(R.id.dropDownOptionText);
        ImageView backIcon = findViewById(R.id.backIcon);
        SegmentedButton ghgButton = findViewById(R.id.ghgButton);
        SegmentedButton $$$Button = findViewById(R.id.buttonTwo);
        Spinner selectionSpinner = findViewById(R.id.selectionSpinner);
        treeValueTextView = findViewById(R.id.treeValueTextView);
        numOfTrees = findViewById(R.id.numOfTrees);

        ArrayAdapter spinnerAdapter = new ArrayAdapter(this, R.layout.activity_spinner, dropdownOptionStrings);
        spinnerAdapter.setDropDownViewResource(R.layout.activity_spinner);
        selectionSpinner.setAdapter(spinnerAdapter);

     /*   dropDownOptionText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectionSpinner.performClick();
            }
        });*/

        selectionSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                // dropDownOptionText.setText(dropdownOptionStrings[i]);
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        String text = getResources().getString(R.string.disclaimer_text);
        text = "<b>Disclaimer:</b> " + text;
        disclaimerTextView.setText(Html.fromHtml(text));

        backIcon.setOnClickListener(view -> finish());

        freeConsultasnButton.setOnClickListener(view -> {
            Intent intent = new Intent(EnergyReport.this, BookFreeHomeConsultation.class);
            startActivity(intent);
        });

        bookTestDriveButton.setOnClickListener(view -> {
            Intent intent = new Intent(EnergyReport.this, BookTestDriveAddress.class);
            intent.putExtra("automobileAudit", autoMobileAuditModel);
            startActivity(intent);
        });

        ghgButton.setOnClickListener(view -> isGhgButtonSelected = true);

        $$$Button.setOnClickListener(view -> isGhgButtonSelected = false);

        if (furnaceAuditModel != null) {
            valueCurrentGhgFurnace = furnaceAuditModel.furnaceAuditReportModel.existing_furance;
            valueOptimalGhgFurnace = furnaceAuditModel.furnaceAuditReportModel.new_furance;
            valueEstimatedGhgFurnace = valueCurrentGhgFurnace - valueOptimalGhgFurnace;

            valueCurrent$$$Furnace = valueCurrentGhgFurnace * furnaceAuditModel.furnaceAuditReportModel.gas_cost;
            valueOptimal$$$Furnace = valueOptimalGhgFurnace * furnaceAuditModel.furnaceAuditReportModel.gas_cost;
            valueEstimated$$$Furnace = valueEstimatedGhgFurnace * furnaceAuditModel.furnaceAuditReportModel.gas_cost;

            numOfTreesValueFurnace = (int) (valueEstimatedGhgFurnace / 10.2);

            if (isGhgButtonSelected) {
                currentEstimatedAnnualEnergyCostValue.setText(valueCurrentGhgFurnace);
                optimalAnnualEnegyValue.setText(valueOptimalGhgFurnace);
                estimatedAnnualenergyCostReductionValue.setText(valueEstimatedGhgFurnace);

                currentEstimatedAnnualEnergyCostProgress.setProgress(valueCurrentGhgFurnace);
                optimalAnnualEnegyProgressBar.setProgress(valueOptimalGhgFurnace);
                estimatedAnnualenergyCostReduction.setProgress(valueEstimatedGhgFurnace);

                if (treeValueTextView.getVisibility() != View.VISIBLE) {
                    treeValueTextView.setVisibility(View.VISIBLE);
                }
                numOfTrees.setText(numOfTreesValueFurnace);
            } else {
                currentEstimatedAnnualEnergyCostValue.setText(valueCurrent$$$Furnace);
                optimalAnnualEnegyValue.setText(valueOptimal$$$Furnace);
                estimatedAnnualenergyCostReductionValue.setText(valueEstimated$$$Furnace);

                currentEstimatedAnnualEnergyCostProgress.setProgress(valueCurrent$$$Furnace);
                optimalAnnualEnegyProgressBar.setProgress(valueOptimal$$$Furnace);
                estimatedAnnualenergyCostReduction.setProgress(valueEstimated$$$Furnace);

                if (treeValueTextView.getVisibility() != View.GONE) {
                    treeValueTextView.setVisibility(View.GONE);
                }
            }
        }
        if (airConditionAuditModel != null) {
            valueCurrentGhgAC = airConditionAuditModel.acAuditReportModel.existing_energy_usage / airConditionAuditModel.acAuditReportModel.equivalent_to_number_of_trees;
            valueOptimalGhgAc = airConditionAuditModel.acAuditReportModel.new_energy_usage / airConditionAuditModel.acAuditReportModel.equivalent_to_number_of_trees;
            valueEstimatedGhgAC = airConditionAuditModel.acAuditReportModel.energy_reduction / airConditionAuditModel.acAuditReportModel.equivalent_to_number_of_trees;

            valueCurrent$$$AC = valueCurrentGhgAC * airConditionAuditModel.acAuditReportModel.cooling_capacity_tons;
            valueOptimal$$$AC = valueOptimalGhgAc * airConditionAuditModel.acAuditReportModel.cooling_capacity_tons;
            valueEstimated$$$AC = valueEstimatedGhgAC * airConditionAuditModel.acAuditReportModel.cooling_capacity_tons;

            numOfTreesValueAC = (int) (valueEstimatedGhgAC / 10.2);


            if (isGhgButtonSelected) {
                currentEstimatedAnnualEnergyCostValue.setText(valueCurrentGhgAC);
                optimalAnnualEnegyValue.setText(valueOptimalGhgAc);
                estimatedAnnualenergyCostReductionValue.setText(valueEstimatedGhgAC);

                currentEstimatedAnnualEnergyCostProgress.setProgress(valueCurrentGhgAC);
                optimalAnnualEnegyProgressBar.setProgress(valueOptimalGhgAc);
                estimatedAnnualenergyCostReduction.setProgress(valueEstimatedGhgAC);

                if (treeValueTextView.getVisibility() != View.VISIBLE) {
                    treeValueTextView.setVisibility(View.VISIBLE);
                }

                numOfTrees.setText(numOfTreesValueAC);

            } else {
                currentEstimatedAnnualEnergyCostValue.setText(valueCurrent$$$AC);
                optimalAnnualEnegyValue.setText(valueOptimal$$$AC);
                estimatedAnnualenergyCostReductionValue.setText(valueEstimated$$$AC);

                currentEstimatedAnnualEnergyCostProgress.setProgress(valueCurrent$$$AC);
                optimalAnnualEnegyProgressBar.setProgress(valueOptimal$$$AC);
                estimatedAnnualenergyCostReduction.setProgress(valueEstimated$$$AC);

                if (treeValueTextView.getVisibility() != View.GONE) {
                    treeValueTextView.setVisibility(View.GONE);
                }
            }
        }

        if (autoMobileAuditModel != null) {
            valueCurrentGhgAutoMobile = autoMobileAuditModel.current_car_ghg_emission * 1000;
            valueOptimalGhgAutoMobile = autoMobileAuditModel.selected_car_ghg_emission * 1000;
            valueEstimatedGhgAutoMobile = valueCurrentGhgAutoMobile - valueOptimalGhgAutoMobile;

            if (treeValueTextView.getVisibility() != View.VISIBLE) {
                treeValueTextView.setVisibility(View.VISIBLE);
            }

            currentEstimatedAnnualEnergyCostValue.setText(valueCurrentGhgAutoMobile + "");
            optimalAnnualEnegyValue.setText(valueOptimalGhgAutoMobile + "");
            estimatedAnnualenergyCostReductionValue.setText(valueEstimatedGhgAutoMobile + "");

            currentEstimatedAnnualEnergyCostProgress.setProgress(Integer.parseInt(valueCurrentGhgAutoMobile + ""));
            optimalAnnualEnegyProgressBar.setProgress(Integer.parseInt(valueOptimalGhgAutoMobile + ""));
            estimatedAnnualenergyCostReduction.setProgress(Integer.parseInt(valueEstimatedGhgAutoMobile + ""));

        }

        //setTotalTab

        int valueCurrentGhgTotal = (int) (valueCurrentGhgFurnace + valueCurrentGhgAC + valueCurrentGhgAutoMobile);
        int valueOptimalGhgTotal = (int) (valueOptimalGhgFurnace + valueOptimalGhgAc + valueOptimalGhgAutoMobile);
        int valueEstimatedGhgTotal = (int) (valueEstimatedGhgFurnace + valueEstimatedGhgAC + valueEstimatedGhgAutoMobile);

        int valueCurrent$$$Total = valueCurrent$$$Furnace + valueCurrent$$$AC;
        int valueOptimal$$$Total = valueOptimal$$$Furnace + valueOptimal$$$AC;
        int valueEstimated$$$Total = valueEstimated$$$Furnace + valueEstimated$$$AC;

        int numOfTreesValue = numOfTreesValueFurnace + numOfTreesValueAC;

        if (isGhgButtonSelected) {
            currentEstimatedAnnualEnergyCostValue.setText(valueCurrentGhgTotal);
            optimalAnnualEnegyValue.setText(valueOptimalGhgTotal);
            estimatedAnnualenergyCostReductionValue.setText(valueEstimatedGhgTotal);

            currentEstimatedAnnualEnergyCostProgress.setProgress(valueCurrentGhgTotal);
            optimalAnnualEnegyProgressBar.setProgress(valueOptimalGhgTotal);
            estimatedAnnualenergyCostReduction.setProgress(valueEstimatedGhgTotal);

            if (treeValueTextView.getVisibility() != View.VISIBLE) {
                treeValueTextView.setVisibility(View.VISIBLE);
            }

            numOfTrees.setText(numOfTreesValue);

        } else {
            currentEstimatedAnnualEnergyCostValue.setText(valueCurrent$$$Total);
            optimalAnnualEnegyValue.setText(valueOptimal$$$Total);
            estimatedAnnualenergyCostReductionValue.setText(valueEstimated$$$Total);

            currentEstimatedAnnualEnergyCostProgress.setProgress(valueCurrent$$$Total);
            optimalAnnualEnegyProgressBar.setProgress(valueOptimal$$$Total);
            estimatedAnnualenergyCostReduction.setProgress(valueEstimated$$$Total);

            if (treeValueTextView.getVisibility() != View.GONE) {
                treeValueTextView.setVisibility(View.GONE);
            }
        }
    }
}