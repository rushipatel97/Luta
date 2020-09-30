package com.luta.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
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

        freeConsultasnButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(EnergyReport.this,FreeConsultation.class);
                startActivity(intent);
            }
        });
    }
}