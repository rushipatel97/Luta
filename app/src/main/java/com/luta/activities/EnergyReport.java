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

public class EnergyReport extends AppCompatActivity {

    private String[] dropdownOptionStrings = {"Furnace", "Automobile", "Total"};
    private boolean isGhgButtonSelected;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_energy_report);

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

        freeConsultasnButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(EnergyReport.this, BookFreeHomeConsultation.class);
                startActivity(intent);
            }
        });

        bookTestDriveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(EnergyReport.this, BookTestDriveAddress.class);
                startActivity(intent);
            }
        });

        ghgButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                isGhgButtonSelected =true;
            }
        });

        $$$Button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                isGhgButtonSelected =false;
            }
        });

        if (isGhgButtonSelected){
           //currentEstimatedAnnualEnergyCostValue.setText();
        }
    }
}