package com.luta.trees.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

import java.util.Calendar;

public class FoodControlV1 extends BaseActivity implements ResponseInterface {

    private int whichIndex = -1;
    private UserModel userModel;
    private TextView messageTextView;
    private TextView messageTextView2;
    private boolean isUpdateResponse;
    private ImageView oneTo5TextView;
    private ImageView sixTo10TextView;
    private ImageView sixTo11TextView;
    private ImageView noReadMeatImageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        isUpdateResponse = getIntent().getBooleanExtra("isUpdateResponse", false);
        if (isUpdateResponse) {
            setTheme(R.style.LoginAppTheme);
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.food_control_v1);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        oneTo5TextView = findViewById(R.id.oneTo5TextView);
        sixTo10TextView = findViewById(R.id.sixTo10TextView);
        sixTo11TextView = findViewById(R.id.sixTo11TextView);
        noReadMeatImageView = findViewById(R.id.noReadMeatImageView);
        TextView titleTextView = findViewById(R.id.titleTextView);
        TextView nextButton = findViewById(R.id.nextButton);
        messageTextView = findViewById(R.id.messageTextView);
        messageTextView2 = findViewById(R.id.messageTextView2);

        oneTo5TextView.setOnClickListener(view -> {
            whichIndex = 0;
            setView(oneTo5TextView, sixTo10TextView, sixTo11TextView, noReadMeatImageView);
        });

        noReadMeatImageView.setOnClickListener(view -> {
            whichIndex = 1;
            setView(noReadMeatImageView, sixTo11TextView, sixTo10TextView, oneTo5TextView);
        });

        sixTo10TextView.setOnClickListener(view -> {
            whichIndex = 2;
            setView(sixTo10TextView, oneTo5TextView, sixTo11TextView, noReadMeatImageView);
        });

        sixTo11TextView.setOnClickListener(view -> {
            whichIndex = 3;
            setView(sixTo11TextView, sixTo10TextView, oneTo5TextView, noReadMeatImageView);
        });
        TextView skipTextView = findViewById(R.id.skipTextView);

        skipTextView.setOnClickListener(view -> {
            Intent intent = new Intent(this, RBCHomeScreen.class);
            intent.putExtra("isFromSkipInterView", true);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
        nextButton.setOnClickListener(view -> {

            if (whichIndex == -1) {

                showMessage("Please select your diet");
                return;
            }

            userModel.eat_meat = String.valueOf(whichIndex);
            userModel.beef_or_lamb_status = "0";
            if (!isUpdateResponse) {
                userModel.boarding_step = 1;
            }
            updateUser(this, userModel, Commons.updateUser);
        });

        if (isUpdateResponse) {
            nextButton.setText("Save");
            titleTextView.setText("Initial Interview Response");
        }

        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        getUserDetailsById(this, userId, "getProfile");
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getProfile")) {
            userModel = UserModel.getUserModel(jsonElement);

            if (userModel != null && isUpdateResponse) {
                if (userModel.eat_meat.equalsIgnoreCase("0")) {
                    oneTo5TextView.performClick();
                } else if (userModel.eat_meat.equalsIgnoreCase("1")) {
                    noReadMeatImageView.performClick();
                } else if (userModel.eat_meat.equalsIgnoreCase("2")) {
                    sixTo10TextView.performClick();
                } else if (userModel.eat_meat.equalsIgnoreCase("3")) {
                    sixTo11TextView.performClick();
                }
            }
        } else if (apiTag.equalsIgnoreCase(Commons.updateUser)) {
            if (isUpdateResponse) {
                showMessage("Response updated");
                setResult(RESULT_OK);
                finish();
                return;
            }

            LutaPreferences.getInstance().getEditor().putBoolean(Commons.foodAdded, true).apply();
            LutaPreferences.getInstance().getEditor().putLong(Commons.foodDate, Calendar.getInstance().getTimeInMillis() - (2 * 60 * 60 * 1000)).apply();

            /*Intent intent = new Intent(this, RBCHomeScreen.class);
            startActivity(intent);
            finish();*/
            /*Intent intent = new Intent(this, ChooseYourInterest.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            intent.putExtra("userModel", userModel);
            intent.putExtra("isOnboarding", true);
            startActivity(intent);
            finish();*/

            Intent intent = new Intent(this, RBCHomeScreen.class);
            intent.putExtra("isFromOnBoarding", true);
            intent.putExtra("userModel", userModel);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        }
    }

    private void setView(ImageView imageView, ImageView unselected, ImageView unselected2, ImageView unselected3) {
        imageView.setImageDrawable(getResources().getDrawable(R.drawable.selected_radio_button));
        unselected.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
        unselected2.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));
        unselected3.setImageDrawable(getResources().getDrawable(R.drawable.unselected_radio_button));

        String kgs = "0";
        String message = "";
        if (whichIndex == 0) {
            kgs = "3,300";
            message = "Did you know that a vegetarian diet can save more than 1.6 tonnes (equivalent to planting 8 trees) of emissions annually?";
        } else if (whichIndex == 1) {
            message = "Did you know that a vegetarian diet has a lower impact compared to a non-vegetarian diet?";
            kgs = "1,900";
        } else if (whichIndex == 2) {
            message = "Well done! Compared to red meat eaters your diet saves more than 1.6 tonnes (equivalent to planting 8 trees) of emissions annually.";
            kgs = "1,700";
        } else if (whichIndex == 3) {
            //message = "Well done! Compared to red-meat eaters your diet saves more than 1.6 tonne (equivalent to planting 8 trees) of emissions annually?";
            message = "Well done! Compared to red meat eaters your diet saves more than 1.8 tonnes (equivalent to planting 9 trees) of emissions annually.";
            kgs = "1,500";
        }

        messageTextView.setText("Estimated annual impact based on your diet is " + kgs + " kg.");
        messageTextView2.setText(message);
    }
}