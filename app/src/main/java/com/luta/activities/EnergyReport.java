package com.luta.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.addisonelliott.segmentedbutton.SegmentedButton;
import com.luta.R;

public class EnergyReport extends AppCompatActivity {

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
        ImageView backIcon = findViewById(R.id.backIcon);
        SegmentedButton ghgButton = findViewById(R.id.ghgButton);
        SegmentedButton $$$Button = findViewById(R.id.buttonTwo);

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
    }
}