package com.luta.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.addisonelliott.segmentedbutton.SegmentedButton;
import com.luta.R;
import com.luta.models.AirConditionAuditModel;
import com.luta.models.AutoMobileAuditModel;
import com.luta.models.FurnaceAuditModel;

public class EnergyReport extends AppCompatActivity {

    private String[] dropdownOptionStrings = {"Furnace", "Automobile", "Total"};
    private boolean isGhgButtonSelected;
    private boolean isFuranceAdded;
    private boolean isAirConditionAdded;
    private boolean isAutoMobileAdded;
    public AutoMobileAuditModel autoMobileAuditModel;
    public AirConditionAuditModel airConditionAuditModel;
    public FurnaceAuditModel furnaceAuditModel;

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
        //TextView dropDownOptionText = findViewById(R.id.dropDownOptionText);
        ImageView backIcon = findViewById(R.id.backIcon);
        SegmentedButton ghgButton = findViewById(R.id.ghgButton);
        SegmentedButton $$$Button = findViewById(R.id.buttonTwo);
        Spinner selectionSpinner = findViewById(R.id.selectionSpinner);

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

        ghgButton.setOnClickListener(view -> isGhgButtonSelected =true);

        $$$Button.setOnClickListener(view -> isGhgButtonSelected =false);

        if (isGhgButtonSelected){
           //currentEstimatedAnnualEnergyCostValue.setText();
        }
    }
}