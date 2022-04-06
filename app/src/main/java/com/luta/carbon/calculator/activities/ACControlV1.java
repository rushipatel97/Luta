package com.luta.carbon.calculator.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.baseclass.BaseActivity;

public class ACControlV1 extends BaseActivity {

    private int whichIndex = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ac_control_v1);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        ImageView oneTo5TextView = findViewById(R.id.oneTo5TextView);
        ImageView sixTo10TextView = findViewById(R.id.sixTo10TextView);
        TextView nextButton = findViewById(R.id.nextButton);

        oneTo5TextView.setOnClickListener(view -> {
            whichIndex = 1;
            setView(oneTo5TextView, sixTo10TextView);
        });

        sixTo10TextView.setOnClickListener(view -> {
            whichIndex = 0;
            setView(sixTo10TextView, oneTo5TextView);
        });

        nextButton.setOnClickListener(view -> {

            if (whichIndex == 1) {
                Intent intent = new Intent(this, ACAddressV1.class);
                startActivity(intent);
            } else {
                Intent intent = new Intent(this, ACBuildingV1.class);
                startActivity(intent);
            }
        });
    }

    private void setView(ImageView imageView, ImageView unselected){
        imageView.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        unselected.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
    }
}