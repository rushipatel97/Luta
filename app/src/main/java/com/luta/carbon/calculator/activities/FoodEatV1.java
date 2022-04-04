package com.luta.carbon.calculator.activities;

import static com.luta.carbon.calculator.utils.Commons.addFood;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.baseclass.BaseActivity;
import com.luta.carbon.calculator.interfaces.ResponseInterface;
import com.luta.carbon.calculator.models.FoodModel;

public class FoodEatV1 extends BaseActivity implements ResponseInterface {

    private int whichIndex = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.food_weekly_v1);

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

            FoodModel foodModel = new FoodModel();
            foodModel.eat_meat = "1";
            foodModel.eat_beef_or_lamb = String.valueOf(whichIndex);

            addFood(this, foodModel, addFood);
        });
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

        if (apiTag.equalsIgnoreCase(addFood)) {
            setResult(RESULT_OK);
            finish();
        }
    }

    private void setView(ImageView imageView, ImageView unselected){
        imageView.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        unselected.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
    }
}