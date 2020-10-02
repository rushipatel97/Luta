package com.luta.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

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