package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.callReadWritePermission;
import static com.luta.trees.utils.Commons.readWritePremissionCheck;
import static com.luta.trees.utils.Commons.treesValue;

import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StrictMode;
import android.text.Html;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;

import com.addisonelliott.segmentedbutton.SegmentedButton;
import com.addisonelliott.segmentedbutton.SegmentedButtonGroup;
import com.luta.trees.BuildConfig;
import com.luta.trees.R;
import com.luta.trees.models.AirConditionAuditModel;
import com.luta.trees.models.AutoMobileAuditModel;
import com.luta.trees.models.FurnaceAuditModel;
import com.luta.trees.utils.AnimateHorizontalProgressBar;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.luta.trees.utils.ProgressDialog;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Calendar;

public class EnergyReport extends AppCompatActivity {

    private ArrayList<String> dropdownOptionStrings = new ArrayList<>();
    private boolean isGhgButtonSelected = true;
    public AutoMobileAuditModel autoMobileAuditModel;
    public AirConditionAuditModel airConditionAuditModel;
    public FurnaceAuditModel furnaceAuditModel;
    public RelativeLayout treeValueTextView;
    private TextView numOfTrees;
    private TextView airCondiText;
    private TextView dataSourcesText;
    private TextView text1;
    private TextView text2;
    private TextView text3;
    private TextView naturalTextView;
    private int valueCurrentGhgFurnace, valueOptimalGhgFurnace, valueEstimatedGhgFurnace, valueCurrent$$$Furnace, valueOptimal$$$Furnace, valueEstimated$$$Furnace;
    private int valueCurrentGhgAC, valueOptimalGhgAc, valueEstimatedGhgAC, valueCurrent$$$AC, valueOptimal$$$AC, valueEstimated$$$AC;
    private int valueCurrentGhgAutoMobile, valueOptimalGhgAutoMobile, valueEstimatedGhgAutoMobile;
    private int numOfTreesValueFurnace, numOfTreesValueAC;
    private TextView bookTestDriveButton;
    private TextView currentEstimatedAnnualEnergyCostValue;
    private TextView disclaimerTextView;
    private TextView optimalAnnualEnegyValue;
    private TextView estimatedAnnualenergyCostReductionValue;
    private AnimateHorizontalProgressBar currentEstimatedAnnualEnergyCostProgress;
    private AnimateHorizontalProgressBar optimalAnnualEnegyProgressBar;
    private AnimateHorizontalProgressBar estimatedAnnualenergyCostReduction;
    private SegmentedButtonGroup tabsView;
    private boolean showAuto;
    private Spinner selectionSpinner;
    private boolean furanceshow;
    private boolean isFromEditOrAdd;
    private boolean acaudit;
    private ProgressDialog progress;
    private long timeStamp;
    private ImageView settingsImageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_energy_report);

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);

        furnaceAuditModel = getIntent().getParcelableExtra("furnaceAuditModel");
        airConditionAuditModel = getIntent().getParcelableExtra("airConditionAuditModel");
        autoMobileAuditModel = getIntent().getParcelableExtra("autoMobileAuditModel");
        showAuto = getIntent().getBooleanExtra("showAuto", false);
        acaudit = getIntent().getBooleanExtra("acaudit", false);
        furanceshow = getIntent().getBooleanExtra("furanceshow", false);

        isFromEditOrAdd = getIntent().getBooleanExtra("isFromEditOrAdd", false);

        if (furnaceAuditModel != null) {
            dropdownOptionStrings.add(getString(R.string.furnace));
        }

        if (airConditionAuditModel != null) {
            dropdownOptionStrings.add(getString(R.string.air_conditioning));
        }

        if (autoMobileAuditModel != null) {
            dropdownOptionStrings.add(getString(R.string.automobile));
        }

        if (dropdownOptionStrings.size() > 1) {
            dropdownOptionStrings.add(getString(R.string.total));
        }

        setId();
    }

    private void setId() {
        TextView freeConsultasnButton = findViewById(R.id.freeConsultasnButton);
        bookTestDriveButton = findViewById(R.id.bookTestDriveButton);
        TextView takeFuranceAuditButton = findViewById(R.id.takeFuranceAuditButton);
        TextView takeAccAuditButton = findViewById(R.id.takeAccAuditButton);
        disclaimerTextView = findViewById(R.id.disclaimerTextView);
        currentEstimatedAnnualEnergyCostValue = findViewById(R.id.currentEstimatedAnnualEnergyCostValue);
        optimalAnnualEnegyValue = findViewById(R.id.optimalAnnualEnegyValue);
        estimatedAnnualenergyCostReductionValue = findViewById(R.id.estimatedAnnualenergyCostReductionValue);
        currentEstimatedAnnualEnergyCostProgress = findViewById(R.id.currentEstimatedAnnualEnergyCostProgress);
        optimalAnnualEnegyProgressBar = findViewById(R.id.optimalAnnualEnegyProgressBar);
        estimatedAnnualenergyCostReduction = findViewById(R.id.estimatedAnnualenergyCostReduction);
        ImageView backIcon = findViewById(R.id.backIcon);
        ImageView crossImageView = findViewById(R.id.crossImageView);
        SegmentedButton ghgButton = findViewById(R.id.ghgButton);
        SegmentedButton $$$Button = findViewById(R.id.buttonTwo);
        selectionSpinner = findViewById(R.id.selectionSpinner);
        treeValueTextView = findViewById(R.id.treeValueTextView);
        numOfTrees = findViewById(R.id.numOfTrees);
        tabsView = findViewById(R.id.tabsView);
        airCondiText = findViewById(R.id.airCondiText);
        TextView youHaveText = findViewById(R.id.youHaveText);
        naturalTextView = findViewById(R.id.naturalTextView);
        dataSourcesText = findViewById(R.id.dataSourcesText);
        text1 = findViewById(R.id.text1);
        text2 = findViewById(R.id.text2);
        text3 = findViewById(R.id.text3);
        /*ImageView shareImageView = findViewById(R.id.shareImageView);
        ImageView shareImageView2 = findViewById(R.id.shareImageView2);*/
        settingsImageView = findViewById(R.id.settingsImageView);

        settingsImageView.setOnClickListener(v -> {
            boolean isAirConditionAdded = getIntent().getBooleanExtra("isAirConditionAdded", false);
            if (isAirConditionAdded){
                Intent intent = new Intent(this, ACControlV1.class);
                intent.putExtra("isUpdateIntro", true);
                intent.putExtra("acUpdateModel", airConditionAuditModel);
                startActivityForResult(intent, 134);
            }else {
                Intent intent = new Intent(this, FurnaceControlV1.class);
                intent.putExtra("isUpdateIntro", true);
                intent.putExtra("furnaceUpdateModel", furnaceAuditModel);
                startActivityForResult(intent, 133);
            }
        });

        String userName = LutaPreferences.getInstance().getPref().getString(Commons.fullName, "");
        youHaveText.setText(getString(R.string.hello) + userName + getString(R.string.here_is_your));

        if (furnaceAuditModel != null || airConditionAuditModel != null) {
            freeConsultasnButton.setVisibility(View.VISIBLE);
        } else {
            freeConsultasnButton.setVisibility(View.GONE);
        }

        freeConsultasnButton.setVisibility(View.GONE);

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

        /*shareImageView.setOnClickListener(view -> {
            performShare();
        });

        shareImageView2.setOnClickListener(view -> {
            performShare();
        });*/

        if (autoMobileAuditModel != null) {
            bookTestDriveButton.setText(getString(R.string.book_test_text));
            bookTestDriveButton.setTextColor(getResources().getColor(R.color.white));
            bookTestDriveButton.setBackground(getResources().getDrawable(R.drawable.selected_button));
        } else {
            bookTestDriveButton.setText(getString(R.string.automobile_audit_text));
            bookTestDriveButton.setTextColor(getResources().getColor(R.color.appColor));
            bookTestDriveButton.setBackground(getResources().getDrawable(R.drawable.unselected_button));
        }
        bookTestDriveButton.setVisibility(View.GONE);

        tabsView.setOnPositionChangedListener(position -> {
            isGhgButtonSelected = position == 0;

            if (selectionSpinner.getSelectedItem().toString().equalsIgnoreCase(getString(R.string.furnace))) {
                setFurance();
                //tabsView.setVisibility(View.VISIBLE);
            } else if (selectionSpinner.getSelectedItem().toString().equalsIgnoreCase(getString(R.string.air_conditioning))) {
                setAirCondition();
                //tabsView.setVisibility(View.VISIBLE);
            } else if (selectionSpinner.getSelectedItem().toString().equalsIgnoreCase(getString(R.string.automobile))) {
                setAutomobile();
                //tabsView.setVisibility(View.INVISIBLE);
            } else if (selectionSpinner.getSelectedItem().toString().equalsIgnoreCase(getString(R.string.total))) {
                setTotal();
                //tabsView.setVisibility(View.VISIBLE);
            }
        });

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, R.layout.activity_spinner, dropdownOptionStrings);
        spinnerAdapter.setDropDownViewResource(R.layout.activity_spinner);
        selectionSpinner.setAdapter(spinnerAdapter);

        selectionSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {

                if (timeStamp + 500 < Calendar.getInstance().getTimeInMillis()) {
                    timeStamp = Calendar.getInstance().getTimeInMillis();
                } else {
                    return;
                }

                if (dropdownOptionStrings.get(i).equalsIgnoreCase(getString(R.string.furnace))) {
                    setFurance();
                    //tabsView.setVisibility(View.VISIBLE);
                } else if (dropdownOptionStrings.get(i).equalsIgnoreCase(getString(R.string.air_conditioning))) {
                    setAirCondition();
                    //tabsView.setVisibility(View.VISIBLE);
                } else if (dropdownOptionStrings.get(i).equalsIgnoreCase(getString(R.string.automobile))) {
                    setAutomobile();
                    //tabsView.setVisibility(View.INVISIBLE);
                } else if (dropdownOptionStrings.get(i).equalsIgnoreCase(getString(R.string.total))) {
                    setTotal();
                    //tabsView.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        String text = getString(R.string.disclaimer_text);
        text = "<b>" + getString(R.string.disclaimer) + "</b> " + text;
        disclaimerTextView.setText(Html.fromHtml(text));

        if (isFromEditOrAdd) {
            crossImageView.setVisibility(View.VISIBLE);
           // shareImageView2.setVisibility(View.VISIBLE);
            //shareImageView.setVisibility(View.GONE);
            backIcon.setOnClickListener(view -> super.onBackPressed());
            backIcon.setImageDrawable(getResources().getDrawable(R.drawable.left_right));
        } else {
            //shareImageView2.setVisibility(View.GONE);
            crossImageView.setVisibility(View.GONE);
            //shareImageView.setVisibility(View.VISIBLE);
            backIcon.setOnClickListener(view -> onBackPressed());
            backIcon.setImageDrawable(getResources().getDrawable(R.drawable.cancel));
        }

        crossImageView.setOnClickListener(view -> onBackPressed());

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
            if (bookTestDriveButton.getText().toString().trim().equalsIgnoreCase(getString(R.string.book_a_test_drive))) {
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
          //  selectionSpinner.setSelection(dropdownOptionStrings.indexOf(getString(R.string.furnace)));
            setFurance();
        } else if (acaudit) {
            //selectionSpinner.setSelection(dropdownOptionStrings.indexOf(getString(R.string.air_conditioning)));
            setAirCondition();
        } else {
            selectionSpinner.setSelection(dropdownOptionStrings.indexOf(getString(R.string.automobile)));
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

        String text = getResources().getString(R.string.disclaimer_text);
        text = "<b>" + getString(R.string.disclaimer) + "</b> " + text;
        disclaimerTextView.setText(Html.fromHtml(text));
        dataSourcesText.setVisibility(View.VISIBLE);
        naturalTextView.setVisibility(View.VISIBLE);
        setTextForToggle();

        airCondiText.setText(getString(R.string.total));

        int valueCurrentGhgTotal = valueCurrentGhgFurnace + valueCurrentGhgAC + valueCurrentGhgAutoMobile;
        int valueOptimalGhgTotal = valueOptimalGhgFurnace + valueOptimalGhgAc + valueOptimalGhgAutoMobile;
        int valueEstimatedGhgTotal = (valueEstimatedGhgFurnace + valueEstimatedGhgAC + valueEstimatedGhgAutoMobile);

        int valueCurrent$$$Total = valueCurrent$$$Furnace + valueCurrent$$$AC;
        int valueOptimal$$$Total = valueOptimal$$$Furnace + valueOptimal$$$AC;
        int valueEstimated$$$Total = valueEstimated$$$Furnace + valueEstimated$$$AC;

        int numOfTreesValue = (int) (numOfTreesValueFurnace + numOfTreesValueAC + valueEstimatedGhgAutoMobile / treesValue);

        if (isGhgButtonSelected) {
            currentEstimatedAnnualEnergyCostValue.setText(valueCurrentGhgTotal + getString(R.string.kg));
            optimalAnnualEnegyValue.setText(valueOptimalGhgTotal + getString(R.string.kg));
            estimatedAnnualenergyCostReductionValue.setText(valueEstimatedGhgTotal + getString(R.string.kg));

            currentEstimatedAnnualEnergyCostProgress.setProgress((valueCurrentGhgTotal * 100) / valueCurrentGhgTotal);
            optimalAnnualEnegyProgressBar.setProgress((valueOptimalGhgTotal * 100) / valueCurrentGhgTotal);
            estimatedAnnualenergyCostReduction.setProgress((valueEstimatedGhgTotal * 100) / valueCurrentGhgTotal);

            if (treeValueTextView.getVisibility() != View.VISIBLE) {
                treeValueTextView.setVisibility(View.VISIBLE);
            }

            if (numOfTreesValue < 1) {
                numOfTreesValue = 1;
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
        String text = getResources().getString(R.string.disclaimer_text_auto);
        text = "<b>" + getString(R.string.data_source) + "</b> " + text;
        disclaimerTextView.setText(Html.fromHtml(text));
        dataSourcesText.setVisibility(View.GONE);
        naturalTextView.setVisibility(View.GONE);
        setTextForToggle();

        airCondiText.setText(getString(R.string.automobile));
        if (autoMobileAuditModel != null) {
            valueCurrentGhgAutoMobile = (int) (Math.ceil(autoMobileAuditModel.current_car_ghg_emission * 1000));
            valueOptimalGhgAutoMobile = (int) (Math.ceil(autoMobileAuditModel.selected_car_ghg_emission * 1000));

            if (valueOptimalGhgAutoMobile > valueCurrentGhgAutoMobile && (valueOptimalGhgAutoMobile - valueCurrentGhgAutoMobile < 10)) {
                valueCurrentGhgAutoMobile = valueOptimalGhgAutoMobile;
            }
            valueEstimatedGhgAutoMobile = valueCurrentGhgAutoMobile - valueOptimalGhgAutoMobile;

            if (treeValueTextView.getVisibility() != View.VISIBLE) {
                treeValueTextView.setVisibility(View.VISIBLE);
            }

            int numTress = (int) Math.ceil(valueEstimatedGhgAutoMobile / treesValue);
            if (numTress < 1) {
                numTress = 1;
            }
            numOfTrees.setText(numTress + "");

            currentEstimatedAnnualEnergyCostValue.setText(valueCurrentGhgAutoMobile + getString(R.string.kg));
            optimalAnnualEnegyValue.setText(valueOptimalGhgAutoMobile + getString(R.string.kg));
            estimatedAnnualenergyCostReductionValue.setText(valueEstimatedGhgAutoMobile + getString(R.string.kg));

            if (valueCurrentGhgAutoMobile == 0) {
                valueCurrentGhgAutoMobile = 1;
            }
            currentEstimatedAnnualEnergyCostProgress.setProgress((valueCurrentGhgAutoMobile * 100) / valueCurrentGhgAutoMobile);
            optimalAnnualEnegyProgressBar.setProgress((valueOptimalGhgAutoMobile * 100) / valueCurrentGhgAutoMobile);
            estimatedAnnualenergyCostReduction.setProgress((valueEstimatedGhgAutoMobile * 100) / valueCurrentGhgAutoMobile);
        }
    }

    private void setAirCondition() {
        String text = getResources().getString(R.string.disclaimer_text_ac);
        text = "<b>" + getString(R.string.disclaimer) + "</b> " + text;
        disclaimerTextView.setText(Html.fromHtml(text));
        dataSourcesText.setVisibility(View.VISIBLE);
        naturalTextView.setVisibility(View.VISIBLE);
        setTextForToggle();

        airCondiText.setText(getString(R.string.air_conditioning));
        if (airConditionAuditModel != null) {

            valueCurrentGhgAC = (int) airConditionAuditModel.acAuditReportModel.existing_emmission;
            valueOptimalGhgAc = airConditionAuditModel.acAuditReportModel.new_emmission;
            valueEstimatedGhgAC = airConditionAuditModel.acAuditReportModel.savings_emmission;

            valueCurrent$$$AC = airConditionAuditModel.acAuditReportModel.current_emmissions_cost;
            valueOptimal$$$AC = airConditionAuditModel.acAuditReportModel.new_ac_cost;
            valueEstimated$$$AC = airConditionAuditModel.acAuditReportModel.savings_cost;

            if (valueCurrentGhgAC ==0){
                settingsImageView.performClick();
                return;
            }

            numOfTreesValueAC = (int) Math.ceil(valueEstimatedGhgAC / treesValue);

            if (isGhgButtonSelected) {
                currentEstimatedAnnualEnergyCostValue.setText(valueCurrentGhgAC + getString(R.string.kg));
                optimalAnnualEnegyValue.setText(valueOptimalGhgAc + getString(R.string.kg));
                estimatedAnnualenergyCostReductionValue.setText(valueEstimatedGhgAC + getString(R.string.kg));

                currentEstimatedAnnualEnergyCostProgress.setProgress((valueCurrentGhgAC * 100) / valueCurrentGhgAC);
                optimalAnnualEnegyProgressBar.setProgress((valueOptimalGhgAc * 100) / valueCurrentGhgAC);
                estimatedAnnualenergyCostReduction.setProgress((valueEstimatedGhgAC * 100) / valueCurrentGhgAC);

                if (treeValueTextView.getVisibility() != View.VISIBLE) {
                    treeValueTextView.setVisibility(View.VISIBLE);
                }
                if (numOfTreesValueAC < 1) {
                    numOfTreesValueAC = 1;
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
        String text = getResources().getString(R.string.disclaimer_text);
        text = "<b>" + getString(R.string.disclaimer) + "</b> " + text;
        disclaimerTextView.setText(Html.fromHtml(text));
        dataSourcesText.setVisibility(View.VISIBLE);
        naturalTextView.setVisibility(View.VISIBLE);
        setTextForToggle();

        airCondiText.setText(getString(R.string.furnace));
        if (furnaceAuditModel != null) {
            valueCurrentGhgFurnace = (int) furnaceAuditModel.furnaceAuditReportModel.existing_furance;
            valueOptimalGhgFurnace = furnaceAuditModel.furnaceAuditReportModel.new_furance;
            valueEstimatedGhgFurnace = valueCurrentGhgFurnace - valueOptimalGhgFurnace;

            valueCurrent$$$Furnace = furnaceAuditModel.furnaceAuditReportModel.current_emmissions_cost;
            valueOptimal$$$Furnace = furnaceAuditModel.furnaceAuditReportModel.new_furnace_cost;
            valueEstimated$$$Furnace = furnaceAuditModel.furnaceAuditReportModel.savings_cost;

            numOfTreesValueFurnace = (int) Math.ceil(valueEstimatedGhgFurnace / treesValue);

            if (isGhgButtonSelected) {
                currentEstimatedAnnualEnergyCostValue.setText(valueCurrentGhgFurnace + getString(R.string.kg));
                optimalAnnualEnegyValue.setText(valueOptimalGhgFurnace + getString(R.string.kg));
                estimatedAnnualenergyCostReductionValue.setText(valueEstimatedGhgFurnace + getString(R.string.kg));

                currentEstimatedAnnualEnergyCostProgress.setProgress((valueCurrentGhgFurnace * 100) / valueCurrentGhgFurnace);
                optimalAnnualEnegyProgressBar.setProgress((valueOptimalGhgFurnace * 100) / valueCurrentGhgFurnace);
                estimatedAnnualenergyCostReduction.setProgress((valueEstimatedGhgFurnace * 100) / valueCurrentGhgFurnace);

                if (treeValueTextView.getVisibility() != View.VISIBLE) {
                    treeValueTextView.setVisibility(View.VISIBLE);
                }
                if (numOfTreesValueFurnace < 1) {
                    numOfTreesValueFurnace = 1;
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
        /*Intent intent = new Intent(this, RBCHomeScreen.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);*/
        finish();
    }

    private void setTextForToggle() {
        if (selectionSpinner.getSelectedItem().toString().equalsIgnoreCase(getString(R.string.automobile))) {
            text1.setText(getString(R.string.ghg_foot_text));
            text2.setText(getString(R.string.planned_text));
            text3.setText(getString(R.string.estimated_annual_text));
        } else {
            if (isGhgButtonSelected) {
                text1.setText(getString(R.string.current_text));
                text2.setText(getString(R.string.optimal_text));
                text3.setText(getString(R.string.estimated_annu_text));
            } else {
                text1.setText(getString(R.string.current_esti_text));
                text2.setText(getString(R.string.optimal_annu_text));
                text3.setText(getString(R.string.estimated_ene_text));
            }
        }

    }

    private class DownloadFileFromURL extends AsyncTask<String, String, String> {
        private String name;
        File msg;

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            progress = ProgressDialog.show(EnergyReport.this);
        }

        @Override
        protected String doInBackground(String... f_url) {
            int count;
            try {
                URL url = new URL(f_url[0]);
                URLConnection connection = url.openConnection();
                connection.connect();

                name = Environment.getExternalStorageDirectory() + "/Luta/" + Calendar.getInstance().getTimeInMillis() + ".pdf";

                msg = new File(name);
                if (!msg.exists()) {
                    msg.getParentFile().mkdirs();
                }

                InputStream input = new BufferedInputStream(url.openStream(), 8192);
                OutputStream output = new FileOutputStream(name);

                byte[] data = new byte[1024];
                while ((count = input.read(data)) != -1) {
                    output.write(data, 0, count);
                }
                // flushing output
                output.flush();
                // closing streams
                output.close();
                input.close();
            } catch (Exception e) {
                Log.d("Error: ", e.getMessage());
            }
            return null;
        }

        @Override
        protected void onPostExecute(String file_url) {

            progress.dismiss();

            Uri pdfUri;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                pdfUri = FileProvider.getUriForFile(EnergyReport.this,
                        getPackageName() + ".fileprovider", msg);
            } else {
                pdfUri = Uri.fromFile(msg);
            }

            Intent share = new Intent();
            share.setAction(Intent.ACTION_SEND);
            share.setType("application/pdf");
            share.putExtra(Intent.EXTRA_STREAM, pdfUri);
            startActivityForResult(share, 108);
        }
    }

    private void performShare() {
        if (readWritePremissionCheck(this)) {
            callReadWritePermission(this);
            return;
        }

        String baseUrl = BuildConfig.BASE_URL + "downloadauditpdf/";
        //String baseUrl = ApiClient.BASE_URL + "downloadauditpdf/";
        if (selectionSpinner.getSelectedItem().toString().equalsIgnoreCase(getString(R.string.furnace))) {
            new DownloadFileFromURL().execute(baseUrl + furnaceAuditModel.id + "/0");
        } else if (selectionSpinner.getSelectedItem().toString().equalsIgnoreCase(getString(R.string.air_conditioning))) {
            new DownloadFileFromURL().execute(baseUrl + airConditionAuditModel.id + "/1");
        } else if (selectionSpinner.getSelectedItem().toString().equalsIgnoreCase(getString(R.string.automobile))) {
            new DownloadFileFromURL().execute(baseUrl + autoMobileAuditModel.id + "/2");
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if ((requestCode == 133 || requestCode == 134) && resultCode == RESULT_OK){
            setResult(RESULT_OK);
            finish();
        }
    }
}