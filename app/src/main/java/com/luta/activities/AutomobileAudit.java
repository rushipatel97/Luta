package com.luta.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.addisonelliott.segmentedbutton.SegmentedButton;
import com.luta.R;

public class AutomobileAudit extends AppCompatActivity {
    private ImageView carChoiceOneButton, carChoiceTwoButton;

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
        TextView provinceTextData = findViewById(R.id.provinceTextData);
        TextView suggestedCarTextOne = findViewById(R.id.suggestedCarTextOne);
        TextView suggestedCarTextTwo = findViewById(R.id.suggestedCarTextTwo);
        TextView yearTextData1 = findViewById(R.id.yearTextData1);
        TextView yearTextData2 = findViewById(R.id.yearTextData2);
        TextView makeTextData1 = findViewById(R.id.makeTextData1);
        TextView makeTextData2 = findViewById(R.id.makeTextData2);
        TextView modelTextData1 = findViewById(R.id.modelTextData1);
        TextView modelTextData2 = findViewById(R.id.modelTextData2);
        TextView trimDataText1 = findViewById(R.id.trimDataText1);
        TextView trimDataText2 = findViewById(R.id.trimDataText2);
        TextView chooseYourOwnButton1 = findViewById(R.id.chooseYourOwnButton1);
        TextView chooseYourOwnButton2 = findViewById(R.id.chooseYourOwnButton2);
        TextView annualGHGEmissionTextAmount1 = findViewById(R.id.annualGHGEmissionTextAmount1);
        TextView annualGHGEmissionTextDta = findViewById(R.id.annualGHGEmissionTextDta);
        TextView totalCostTextData1 = findViewById(R.id.totalCostTextData1);
        TextView totalCostTextData2 = findViewById(R.id.totalCostTextData2);
        TextView saveButton = findViewById(R.id.saveButton);

        totalCostTextData1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(AutomobileAudit.this,TotalCostofOwnership.class);
                startActivity(intent);
            }
        });

        totalCostTextData2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(AutomobileAudit.this,TotalCostofOwnership.class);
                startActivity(intent);
            }
        });

        backIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        carChoiceOneButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setRadioButtonClick(0);
            }
        });

        carChoiceTwoButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setRadioButtonClick(1);
            }
        });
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
}