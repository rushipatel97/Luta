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
import com.addisonelliott.segmentedbutton.SegmentedButtonGroup;
import com.daasuu.ahp.AnimateHorizontalProgressBar;
import com.luta.R;
import com.luta.models.AirConditionAuditModel;
import com.luta.models.AutoMobileAuditModel;
import com.luta.models.FurnaceAuditModel;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;

import java.util.ArrayList;

public class EnergyReport extends AppCompatActivity {

    private ArrayList<String> dropdownOptionStrings = new ArrayList<>();
    private boolean isGhgButtonSelected = true;
    public AutoMobileAuditModel autoMobileAuditModel;
    public AirConditionAuditModel airConditionAuditModel;
    public FurnaceAuditModel furnaceAuditModel;
    public RelativeLayout treeValueTextView;
    private TextView numOfTrees;
    private TextView airCondiText;
    private int valueCurrentGhgFurnace, valueOptimalGhgFurnace, valueEstimatedGhgFurnace, valueCurrent$$$Furnace, valueOptimal$$$Furnace, valueEstimated$$$Furnace;
    private int valueCurrentGhgAC, valueOptimalGhgAc, valueEstimatedGhgAC, valueCurrent$$$AC, valueOptimal$$$AC, valueEstimated$$$AC;
    private int valueCurrentGhgAutoMobile, valueOptimalGhgAutoMobile, valueEstimatedGhgAutoMobile;
    private int numOfTreesValueFurnace, numOfTreesValueAC;
    private TextView bookTestDriveButton;
    private TextView currentEstimatedAnnualEnergyCostValue;
    private TextView optimalAnnualEnegyValue;
    private TextView estimatedAnnualenergyCostReductionValue;
    private AnimateHorizontalProgressBar currentEstimatedAnnualEnergyCostProgress;
    private AnimateHorizontalProgressBar optimalAnnualEnegyProgressBar;
    private AnimateHorizontalProgressBar estimatedAnnualenergyCostReduction;
    private SegmentedButtonGroup tabsView;
    private boolean showAuto;
    private boolean furanceshow;
    private boolean acaudit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_energy_report);

        furnaceAuditModel = getIntent().getParcelableExtra("furnaceAuditModel");
        airConditionAuditModel = getIntent().getParcelableExtra("airConditionAuditModel");
        autoMobileAuditModel = getIntent().getParcelableExtra("autoMobileAuditModel");
        showAuto = getIntent().getBooleanExtra("showAuto", false);
        acaudit = getIntent().getBooleanExtra("acaudit", false);
        furanceshow = getIntent().getBooleanExtra("furanceshow", false);

        if (furnaceAuditModel != null) {
            dropdownOptionStrings.add("Furnace");
        }

        if (airConditionAuditModel != null) {
            dropdownOptionStrings.add("Air Conditioning");
        }

        if (autoMobileAuditModel != null) {
            dropdownOptionStrings.add("Automobile");
        }

        if (dropdownOptionStrings.size() > 1) {
            dropdownOptionStrings.add("Total");
        }

        setId();
    }

    private void setId() {
        TextView freeConsultasnButton = findViewById(R.id.freeConsultasnButton);
        bookTestDriveButton = findViewById(R.id.bookTestDriveButton);
        TextView takeFuranceAuditButton = findViewById(R.id.takeFuranceAuditButton);
        TextView takeAccAuditButton = findViewById(R.id.takeAccAuditButton);
        TextView disclaimerTextView = findViewById(R.id.disclaimerTextView);
        currentEstimatedAnnualEnergyCostValue = findViewById(R.id.currentEstimatedAnnualEnergyCostValue);
        optimalAnnualEnegyValue = findViewById(R.id.optimalAnnualEnegyValue);
        estimatedAnnualenergyCostReductionValue = findViewById(R.id.estimatedAnnualenergyCostReductionValue);
        currentEstimatedAnnualEnergyCostProgress = findViewById(R.id.currentEstimatedAnnualEnergyCostProgress);
        optimalAnnualEnegyProgressBar = findViewById(R.id.optimalAnnualEnegyProgressBar);
        estimatedAnnualenergyCostReduction = findViewById(R.id.estimatedAnnualenergyCostReduction);
        ImageView backIcon = findViewById(R.id.backIcon);
        SegmentedButton ghgButton = findViewById(R.id.ghgButton);
        SegmentedButton $$$Button = findViewById(R.id.buttonTwo);
        Spinner selectionSpinner = findViewById(R.id.selectionSpinner);
        treeValueTextView = findViewById(R.id.treeValueTextView);
        numOfTrees = findViewById(R.id.numOfTrees);
        tabsView = findViewById(R.id.tabsView);
        airCondiText = findViewById(R.id.airCondiText);
        TextView youHaveText = findViewById(R.id.youHaveText);

        String userName = LutaPreferences.getInstance().getPref().getString(Commons.fullName, "");
        youHaveText.setText("Hello" + userName + ", here is your");

        if (furnaceAuditModel != null || airConditionAuditModel != null) {
            freeConsultasnButton.setVisibility(View.VISIBLE);
        } else {
            freeConsultasnButton.setVisibility(View.GONE);
        }

        if (furnaceAuditModel != null) {
            takeFuranceAuditButton.setVisibility(View.GONE);
        } else {
            takeFuranceAuditButton.setVisibility(View.VISIBLE);
        }

        if (airConditionAuditModel != null) {
            takeAccAuditButton.setVisibility(View.GONE);
        } else {
            takeAccAuditButton.setVisibility(View.VISIBLE);
        }

        if (autoMobileAuditModel != null) {
            bookTestDriveButton.setText("Book a Test Drive");
        } else {
            bookTestDriveButton.setText("Take Automobile Audit");
        }

        tabsView.setOnPositionChangedListener(position -> {
            isGhgButtonSelected = position == 0;

            if (selectionSpinner.getSelectedItem().toString().equalsIgnoreCase("Furnace")) {
                setFurance();
                tabsView.setVisibility(View.VISIBLE);
            } else if (selectionSpinner.getSelectedItem().toString().equalsIgnoreCase("Air Conditioning")) {
                setAirCondition();
                tabsView.setVisibility(View.VISIBLE);
            } else if (selectionSpinner.getSelectedItem().toString().equalsIgnoreCase("Automobile")) {
                setAutomobile();
                tabsView.setVisibility(View.INVISIBLE);
            } else if (selectionSpinner.getSelectedItem().toString().equalsIgnoreCase("Total")) {
                setTotal();
                tabsView.setVisibility(View.VISIBLE);
            }
        });

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, R.layout.activity_spinner, dropdownOptionStrings);
        spinnerAdapter.setDropDownViewResource(R.layout.activity_spinner);
        selectionSpinner.setAdapter(spinnerAdapter);

        selectionSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (dropdownOptionStrings.get(i).equalsIgnoreCase("Furnace")) {
                    setFurance();
                    tabsView.setVisibility(View.VISIBLE);
                } else if (dropdownOptionStrings.get(i).equalsIgnoreCase("Air Conditioning")) {
                    setAirCondition();
                    tabsView.setVisibility(View.VISIBLE);
                } else if (dropdownOptionStrings.get(i).equalsIgnoreCase("Automobile")) {
                    setAutomobile();
                    tabsView.setVisibility(View.INVISIBLE);
                } else if (dropdownOptionStrings.get(i).equalsIgnoreCase("Total")) {
                    setTotal();
                    tabsView.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        String text = getResources().getString(R.string.disclaimer_text);
        text = "<b>Disclaimer:</b> " + text;
        disclaimerTextView.setText(Html.fromHtml(text));

        backIcon.setOnClickListener(view -> onBackPressed());

        freeConsultasnButton.setOnClickListener(view -> {
            Intent intent = new Intent(EnergyReport.this, BookFreeHomeConsultation.class);
            startActivity(intent);
        });

        takeAccAuditButton.setOnClickListener(view -> {
            Intent intent = new Intent(this, FurnaceAddress.class);
            intent = getIntent(intent);
            intent.putExtra("isAcAudit", true);
            startActivity(intent);
        });

        takeFuranceAuditButton.setOnClickListener(view -> {
            Intent intent = new Intent(this, FurnaceAddress.class);
            intent = getIntent(intent);
            startActivity(intent);
        });

        bookTestDriveButton.setOnClickListener(view -> {
            if (bookTestDriveButton.getText().toString().trim().equalsIgnoreCase("Book a Test Drive")) {
                Intent intent = new Intent(EnergyReport.this, BookTestDriveAddress.class);
                intent.putExtra("automobileAudit", autoMobileAuditModel);
                startActivity(intent);
            } else {
                Intent intent = new Intent(this, SelectYourCar.class);
                intent = getIntent(intent);
                startActivity(intent);
                finish();
            }
        });

        if (furanceshow) {
            selectionSpinner.setSelection(dropdownOptionStrings.indexOf("Furnace"));
        } else if (acaudit) {
            selectionSpinner.setSelection(dropdownOptionStrings.indexOf("Air Conditioning"));
        } else {
            selectionSpinner.setSelection(dropdownOptionStrings.indexOf("Automobile"));
        }
    }

    private Intent getIntent(Intent intent) {
        intent.putExtra("autoMobileAuditModel", autoMobileAuditModel);
        intent.putExtra("airConditionAuditModel", airConditionAuditModel);
        intent.putExtra("furnaceAuditModel", furnaceAuditModel);
        return intent;
    }

    private void setTotal() {
        setFurance();
        setAirCondition();
        setAutomobile();

        airCondiText.setText("Total");

        int valueCurrentGhgTotal = valueCurrentGhgFurnace + valueCurrentGhgAC + valueCurrentGhgAutoMobile;
        int valueOptimalGhgTotal = valueOptimalGhgFurnace + valueOptimalGhgAc + valueOptimalGhgAutoMobile;
        int valueEstimatedGhgTotal = (valueEstimatedGhgFurnace + valueEstimatedGhgAC + valueEstimatedGhgAutoMobile);

        int valueCurrent$$$Total = valueCurrent$$$Furnace + valueCurrent$$$AC;
        int valueOptimal$$$Total = valueOptimal$$$Furnace + valueOptimal$$$AC;
        int valueEstimated$$$Total = valueEstimated$$$Furnace + valueEstimated$$$AC;

        int numOfTreesValue = (int) (numOfTreesValueFurnace + numOfTreesValueAC + valueEstimatedGhgAutoMobile / 10.2);

        if (isGhgButtonSelected) {
            currentEstimatedAnnualEnergyCostValue.setText(valueCurrentGhgTotal + "kg");
            optimalAnnualEnegyValue.setText(valueOptimalGhgTotal + "kg");
            estimatedAnnualenergyCostReductionValue.setText(valueEstimatedGhgTotal + "kg");

            currentEstimatedAnnualEnergyCostProgress.setProgress((valueCurrentGhgTotal * 100) / valueCurrentGhgTotal);
            optimalAnnualEnegyProgressBar.setProgress((valueOptimalGhgTotal * 100) / valueCurrentGhgTotal);
            estimatedAnnualenergyCostReduction.setProgress((valueEstimatedGhgTotal * 100) / valueCurrentGhgTotal);

            if (treeValueTextView.getVisibility() != View.VISIBLE) {
                treeValueTextView.setVisibility(View.VISIBLE);
            }

            numOfTrees.setText(numOfTreesValue + "");

        } else {
            currentEstimatedAnnualEnergyCostValue.setText("$" + valueCurrent$$$Total);
            optimalAnnualEnegyValue.setText("$" + valueOptimal$$$Total);
            estimatedAnnualenergyCostReductionValue.setText("$" + valueEstimated$$$Total);

            currentEstimatedAnnualEnergyCostProgress.setProgress((valueCurrent$$$Total * 100) / valueCurrent$$$Total);
            optimalAnnualEnegyProgressBar.setProgress((valueOptimal$$$Total * 100) / valueCurrent$$$Total);
            estimatedAnnualenergyCostReduction.setProgress((valueEstimated$$$Total * 100) / valueCurrent$$$Total);

            if (treeValueTextView.getVisibility() != View.GONE) {
                treeValueTextView.setVisibility(View.GONE);
            }
        }
    }

    private void setAutomobile() {
        airCondiText.setText("Automobile");
        if (autoMobileAuditModel != null) {
            valueCurrentGhgAutoMobile = (int) (autoMobileAuditModel.current_car_ghg_emission);
            valueOptimalGhgAutoMobile = (int) (autoMobileAuditModel.selected_car_ghg_emission);
            if (valueOptimalGhgAutoMobile > valueCurrentGhgAutoMobile && (valueOptimalGhgAutoMobile - valueCurrentGhgAutoMobile < 10)) {
                valueCurrentGhgAutoMobile = valueOptimalGhgAutoMobile;
            }
            valueEstimatedGhgAutoMobile = valueCurrentGhgAutoMobile - valueOptimalGhgAutoMobile;

            if (treeValueTextView.getVisibility() != View.VISIBLE) {
                treeValueTextView.setVisibility(View.VISIBLE);
            }

            int numTress = (int) (valueEstimatedGhgAutoMobile / 10.2);
            numOfTrees.setText(numTress + "");

            currentEstimatedAnnualEnergyCostValue.setText(valueCurrentGhgAutoMobile + "kg");
            optimalAnnualEnegyValue.setText(valueOptimalGhgAutoMobile + "kg");
            estimatedAnnualenergyCostReductionValue.setText(valueEstimatedGhgAutoMobile + "kg");

            if (valueCurrentGhgAutoMobile == 0) {
                valueCurrentGhgAutoMobile = 1;
            }
            currentEstimatedAnnualEnergyCostProgress.setProgress((valueCurrentGhgAutoMobile * 100) / valueCurrentGhgAutoMobile);
            optimalAnnualEnegyProgressBar.setProgress((valueOptimalGhgAutoMobile * 100) / valueCurrentGhgAutoMobile);
            estimatedAnnualenergyCostReduction.setProgress((valueEstimatedGhgAutoMobile * 100) / valueCurrentGhgAutoMobile);
        }
    }

    private void setAirCondition() {
        airCondiText.setText("Air Conditioning");
        if (airConditionAuditModel != null) {

            double equivalentTress = airConditionAuditModel.acAuditReportModel.equivalent_to_number_of_trees_old;
            if (equivalentTress == 0) {
                equivalentTress = 1;
            }
            valueCurrentGhgAC = (int) (airConditionAuditModel.acAuditReportModel.existing_energy_usage / equivalentTress);
            valueOptimalGhgAc = (int) (airConditionAuditModel.acAuditReportModel.new_energy_usage / equivalentTress);
            valueEstimatedGhgAC = (int) (airConditionAuditModel.acAuditReportModel.energy_reduction / equivalentTress);

            valueCurrent$$$AC = valueCurrentGhgAC * airConditionAuditModel.acAuditReportModel.cooling_capacity_tons;
            valueOptimal$$$AC = valueOptimalGhgAc * airConditionAuditModel.acAuditReportModel.cooling_capacity_tons;
            valueEstimated$$$AC = valueEstimatedGhgAC * airConditionAuditModel.acAuditReportModel.cooling_capacity_tons;

            numOfTreesValueAC = (int) (valueEstimatedGhgAC / 10.2);

            if (isGhgButtonSelected) {
                currentEstimatedAnnualEnergyCostValue.setText(valueCurrentGhgAC + "kg");
                optimalAnnualEnegyValue.setText(valueOptimalGhgAc + "kg");
                estimatedAnnualenergyCostReductionValue.setText(valueEstimatedGhgAC + "kg");

                currentEstimatedAnnualEnergyCostProgress.setProgress((valueCurrentGhgAC * 100) / valueCurrentGhgAC);
                optimalAnnualEnegyProgressBar.setProgress((valueOptimalGhgAc * 100) / valueCurrentGhgAC);
                estimatedAnnualenergyCostReduction.setProgress((valueEstimatedGhgAC * 100) / valueCurrentGhgAC);

                if (treeValueTextView.getVisibility() != View.VISIBLE) {
                    treeValueTextView.setVisibility(View.VISIBLE);
                }
                numOfTrees.setText(numOfTreesValueAC + "");
            } else {
                currentEstimatedAnnualEnergyCostValue.setText("$" + valueCurrent$$$AC);
                optimalAnnualEnegyValue.setText("$" + valueOptimal$$$AC);
                estimatedAnnualenergyCostReductionValue.setText("$" + valueEstimated$$$AC);

                currentEstimatedAnnualEnergyCostProgress.setProgress((valueCurrent$$$AC * 100) / valueCurrent$$$AC);
                optimalAnnualEnegyProgressBar.setProgress((valueOptimal$$$AC * 100) / valueCurrent$$$AC);
                estimatedAnnualenergyCostReduction.setProgress((valueEstimated$$$AC * 100) / valueCurrent$$$AC);

                if (treeValueTextView.getVisibility() != View.GONE) {
                    treeValueTextView.setVisibility(View.GONE);
                }
            }
        }
    }

    private void setFurance() {
        airCondiText.setText("Furance");
        if (furnaceAuditModel != null) {
            valueCurrentGhgFurnace = furnaceAuditModel.furnaceAuditReportModel.existing_furance;
            valueOptimalGhgFurnace = furnaceAuditModel.furnaceAuditReportModel.new_furance;
            valueEstimatedGhgFurnace = valueCurrentGhgFurnace - valueOptimalGhgFurnace;

            valueCurrent$$$Furnace = (int) (valueCurrentGhgFurnace * furnaceAuditModel.furnaceAuditReportModel.gas_cost);
            valueOptimal$$$Furnace = (int) (valueOptimalGhgFurnace * furnaceAuditModel.furnaceAuditReportModel.gas_cost);
            valueEstimated$$$Furnace = (int) (valueEstimatedGhgFurnace * furnaceAuditModel.furnaceAuditReportModel.gas_cost);

            numOfTreesValueFurnace = (int) (valueEstimatedGhgFurnace / 10.2);

            if (isGhgButtonSelected) {
                currentEstimatedAnnualEnergyCostValue.setText(valueCurrentGhgFurnace + "kg");
                optimalAnnualEnegyValue.setText(valueOptimalGhgFurnace + "kg");
                estimatedAnnualenergyCostReductionValue.setText(valueEstimatedGhgFurnace + "kg");

                currentEstimatedAnnualEnergyCostProgress.setProgress((valueCurrentGhgFurnace * 100) / valueCurrentGhgFurnace);
                optimalAnnualEnegyProgressBar.setProgress((valueOptimalGhgFurnace * 100) / valueCurrentGhgFurnace);
                estimatedAnnualenergyCostReduction.setProgress((valueEstimatedGhgFurnace * 100) / valueCurrentGhgFurnace);

                if (treeValueTextView.getVisibility() != View.VISIBLE) {
                    treeValueTextView.setVisibility(View.VISIBLE);
                }
                numOfTrees.setText(numOfTreesValueFurnace + "");
            } else {
                currentEstimatedAnnualEnergyCostValue.setText("$" + valueCurrent$$$Furnace);
                optimalAnnualEnegyValue.setText("$" + valueOptimal$$$Furnace);
                estimatedAnnualenergyCostReductionValue.setText("$" + valueEstimated$$$Furnace);

                currentEstimatedAnnualEnergyCostProgress.setProgress((valueCurrent$$$Furnace * 100) / valueCurrent$$$Furnace);
                optimalAnnualEnegyProgressBar.setProgress((valueOptimal$$$Furnace * 100) / valueCurrent$$$Furnace);
                estimatedAnnualenergyCostReduction.setProgress((valueEstimated$$$Furnace * 100) / valueCurrent$$$Furnace);

                if (treeValueTextView.getVisibility() != View.GONE) {
                    treeValueTextView.setVisibility(View.GONE);
                }
            }
        }
    }

    @Override
    public void onBackPressed() {
        Intent intent = new Intent(this, BottomNavigation.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}