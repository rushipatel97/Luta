package com.luta.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.fonts.FontFamily;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;

import com.luta.R;

public class EnergyReport extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_energy_report2);

        setId();
    }

    private void setId(){
        TextView freeConsultasnButton = findViewById(R.id.freeConsultasnButton);
        TextView bookTestDriveButton = findViewById(R.id.bookTestDriveButton);
        TextView disclaimerText = findViewById(R.id.disclaimerText);

        freeConsultasnButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(EnergyReport.this,FreeConsultation.class);
                startActivity(intent);
            }
        });

        bookTestDriveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(EnergyReport.this,BookTestDriveAddress.class);
                startActivity(intent);
            }
        });
    }
}