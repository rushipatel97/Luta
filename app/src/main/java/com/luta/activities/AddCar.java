package com.luta.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.addisonelliott.segmentedbutton.SegmentedButton;
import com.luta.R;
import com.luta.baseclass.BaseActivity;
import com.luta.models.CarModel;
import com.luta.utils.Commons;

public class AddCar extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_car);

        ImageView backButton = findViewById(R.id.backIcon);
        TextView titleText = findViewById(R.id.titleText);
        TextView carYearText = findViewById(R.id.carYearText);
        TextView carMakeText = findViewById(R.id.carMakeText);
        TextView carModelText = findViewById(R.id.carModelText);
        TextView nextButton = findViewById(R.id.nextButton);
        SegmentedButton gasolineText = findViewById(R.id.gasolineText);
        SegmentedButton hybridText = findViewById(R.id.hybridText);
        SegmentedButton electricText = findViewById(R.id.electricText);

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        boolean updateCar = getIntent().getBooleanExtra("updateCar",true);

        if (updateCar){
            titleText.setText("Update Car");
        }else {
            titleText.setText("Add Car");
        }

        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (carYearText.getText().equals("")){
                    Commons.showSnackbar(AddCar.this,"Please Enter Car Year",false);
                }else if (carMakeText.getText().equals("")){
                    Commons.showSnackbar(AddCar.this,"Please Enter Car Make",false);
                }else if (carModelText.getText().equals("")){
                    Commons.showSnackbar(AddCar.this,"Please Enter Car Model",false);
                }else {
                    CarModel carModel = new CarModel();
                    addUserCar(AddCar.this, carModel,"addCar");
                }
            }
        });

    }

}