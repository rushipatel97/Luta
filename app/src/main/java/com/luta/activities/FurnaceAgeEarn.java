package com.luta.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.luta.R;

public class FurnaceAgeEarn extends AppCompatActivity {
    private ImageView oneTo5TextView, sixTo10TextView, elevenTo15TextView, fifteenPlusText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_furnace_age_earn);

        setIds();
    }

    private void setIds() {
        oneTo5TextView = findViewById(R.id.oneTo5TextView);
        sixTo10TextView = findViewById(R.id.sixTo10TextView);
        elevenTo15TextView = findViewById(R.id.elevenTo15TextView);
        fifteenPlusText = findViewById(R.id.fifteenPlusText);
        TextView nextButton = findViewById(R.id.nextButton);
        ImageView backIcon = findViewById(R.id.backIcon);

        backIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(FurnaceAgeEarn.this, FurnaceSelectImage.class);
                startActivity(intent);
            }
        });

        oneTo5TextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setRadioButtons(0);
            }
        });

        sixTo10TextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setRadioButtons(1);
            }
        });

        elevenTo15TextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setRadioButtons(2);
            }
        });

        fifteenPlusText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setRadioButtons(3);
            }
        });


    }

    private void setRadioButtons(int i) {
        oneTo5TextView.setImageResource(R.drawable.unselected_radio_button);
        sixTo10TextView.setImageResource(R.drawable.unselected_radio_button);
        elevenTo15TextView.setImageResource(R.drawable.unselected_radio_button);
        fifteenPlusText.setImageResource(R.drawable.unselected_radio_button);

        if (i == 0) {
            oneTo5TextView.setImageResource(R.drawable.selected_radio_button);
        } else if (i == 1) {
            sixTo10TextView.setImageResource(R.drawable.selected_radio_button);
        } else if (i == 2) {
            elevenTo15TextView.setImageResource(R.drawable.selected_radio_button);
        } else if (i == 3) {
            fifteenPlusText.setImageResource(R.drawable.selected_radio_button);
        }

    }
}