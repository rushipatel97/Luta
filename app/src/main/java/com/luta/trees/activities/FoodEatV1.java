package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.addFood;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.FoodModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

public class FoodEatV1 extends BaseActivity implements ResponseInterface {

    private int whichIndex = 1;
    private FoodModel foodM;
    private UserModel userModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.food_weekly_v1);

        ImageView oneTo5TextView = findViewById(R.id.oneTo5TextView);
        ImageView sixTo10TextView = findViewById(R.id.sixTo10TextView);
        TextView nextButton = findViewById(R.id.nextButton);
        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        boolean isEdit = getIntent().getBooleanExtra("isEdit", false);
        oneTo5TextView.setOnClickListener(view -> {
            whichIndex = 0;
            setView(oneTo5TextView, sixTo10TextView);
        });

        sixTo10TextView.setOnClickListener(view -> {
            whichIndex = 1;
            setView(sixTo10TextView, oneTo5TextView);
        });

        if (isEdit) {
            foodM = getIntent().getParcelableExtra("model");

            if (foodM.eat_beef_or_lamb.equalsIgnoreCase("0")) {
                oneTo5TextView.performClick();
            } else {
                sixTo10TextView.performClick();
            }
            nextButton.setText("Save");
        }

        boolean isUpdateResponse = getIntent().getBooleanExtra("isUpdateResponse", false);

        if (isUpdateResponse) {
            String eat_beef_or_lamb = getIntent().getStringExtra("eat_beef_or_lamb");
            if (eat_beef_or_lamb != null && eat_beef_or_lamb.equalsIgnoreCase("0")) {
                oneTo5TextView.performClick();
            } else {
                sixTo10TextView.performClick();
            }
        }


        nextButton.setOnClickListener(view -> {
            if (isEdit) {
                foodM.eat_meat = "1";
                foodM.eat_beef_or_lamb = String.valueOf(whichIndex);
                updateFood(this, foodM, "updateFood");
            } else {


                if (isUpdateResponse) {
                    userModel.eat_meat = "1";
                    userModel.eat_beef_or_lamb = String.valueOf(whichIndex);
                    updateUser(this, userModel, Commons.updateUser);
                } else {
                    FoodModel foodModel = new FoodModel();
                    foodModel.eat_meat = "1";
                    foodModel.eat_beef_or_lamb = String.valueOf(whichIndex);

                    addFood(this, foodModel, addFood);
                }
            }
        });

        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        getUserDetailsById(this, userId, "getProfile");
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getProfile")) {
            userModel = UserModel.getUserModel(jsonElement);
        } else if (apiTag.equalsIgnoreCase(Commons.updateUser)) {
            setResult(RESULT_OK);
            finish();
        } else if (apiTag.equalsIgnoreCase(addFood)) {
            setResult(RESULT_OK);
            finish();
        } else if (apiTag.equalsIgnoreCase("updateFood")) {
            setResult(RESULT_OK);
            finish();
        }
    }

    private void setView(ImageView imageView, ImageView unselected) {
        imageView.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        unselected.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
    }
}