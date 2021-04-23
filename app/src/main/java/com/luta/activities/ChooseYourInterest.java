package com.luta.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.luta.R;

public class ChooseYourInterest extends AppCompatActivity {
    private ImageView imageView1, imageView2, imageView3, imageView4, imageView5, imageView6, imageView7;
    private TextView textView, textView1, textView2, textView3, textView4, textView5, textView6;
    private RelativeLayout heatingCoolingView, dailyTransView, sustainableFashionView, singleUsePlasticView, foodEmissionsView, travelView, waterView;
    private boolean isHeatingSelected, isDailyTransSelected, isSustainableFashionSelected, isSingleUsePlasticSelected,
            isFoodEmissionSelected, isTravelSelected, isWaterSelected;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_choose_interest);

        heatingCoolingView = findViewById(R.id.heatingCoolingView);
        dailyTransView = findViewById(R.id.dailyTransView);
        sustainableFashionView = findViewById(R.id.sustainableFashionView);
        singleUsePlasticView = findViewById(R.id.singleUsePlasticView);
        foodEmissionsView = findViewById(R.id.foodEmissionsView);
        travelView = findViewById(R.id.travelView);
        waterView = findViewById(R.id.waterView);

        imageView1 = findViewById(R.id.imageView1);
        imageView2 = findViewById(R.id.imageView2);
        imageView3 = findViewById(R.id.imageView3);
        imageView4 = findViewById(R.id.imageView4);
        imageView5 = findViewById(R.id.imageView5);
        imageView6 = findViewById(R.id.imageView6);
        imageView7 = findViewById(R.id.imageView7);

        textView = findViewById(R.id.textView);
        textView1 = findViewById(R.id.textView1);
        textView2 = findViewById(R.id.textView2);
        textView3 = findViewById(R.id.textView3);
        textView4 = findViewById(R.id.textView4);
        textView5 = findViewById(R.id.textView5);
        textView6 = findViewById(R.id.textView6);

        isHeatingSelected = false;
        isDailyTransSelected = false;
        isFoodEmissionSelected = false;
        isWaterSelected = false;
        isSingleUsePlasticSelected = false;
        isTravelSelected = false;
        isSustainableFashionSelected = false;

        heatingCoolingView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                setClicks(heatingCoolingView, isHeatingSelected,
                        imageView1, textView);
                isHeatingSelected = !isHeatingSelected;
            }
        });

        dailyTransView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                setClicks(dailyTransView, isDailyTransSelected,
                        imageView2, textView1);
                isDailyTransSelected = !isDailyTransSelected;
            }
        });

        sustainableFashionView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                setClicks(sustainableFashionView, isSustainableFashionSelected,
                        imageView3, textView2);
                isSustainableFashionSelected = !isSustainableFashionSelected;
            }
        });

        singleUsePlasticView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                setClicks(singleUsePlasticView, isSingleUsePlasticSelected,
                        imageView4, textView3);
                isSingleUsePlasticSelected = !isSingleUsePlasticSelected;
            }
        });

        foodEmissionsView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                setClicks(foodEmissionsView, isFoodEmissionSelected,
                        imageView5, textView4);
                isFoodEmissionSelected = !isFoodEmissionSelected;
            }
        });

        travelView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                setClicks(travelView, isTravelSelected,
                        imageView6, textView5);
                isTravelSelected = !isTravelSelected;

            }
        });

        waterView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                setClicks(waterView, isWaterSelected,
                        imageView7, textView6);
                isWaterSelected = !isWaterSelected;
            }
        });


    }

    private void setClicks(RelativeLayout relativeLayout, boolean isSelected,
                           ImageView imageView, TextView textView) {
        if (!isSelected) {
            imageView.setImageResource(R.drawable.check);
            relativeLayout.setBackground(getDrawable(R.drawable.selected_button));
            textView.setTextColor(getResources().getColor(R.color.white));
        } else {
            imageView.setImageResource(R.drawable.add_circle);
            relativeLayout.setBackground(getDrawable(R.drawable.grey_box));
            textView.setTextColor(getResources().getColor(R.color.black));
        }
    }
}