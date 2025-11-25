package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.addFood;
import static com.luta.trees.utils.Commons.getStringArrayList;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterFoodQuestions;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.FoodModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

import java.util.ArrayList;

public class FoodEatV1 extends BaseActivity implements ResponseInterface {

    private int whichIndex = -1;
    private FoodModel foodM;
    private UserModel userModel;
    private RecyclerView recyclerView;
    private boolean isEdit;
    private EditText ouncesEditText;
    private TextView ouncesTextView;
    private boolean enterOunces;
    private boolean check_eat_meat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        boolean isUpdateResponse = getIntent().getBooleanExtra("isUpdateResponse", false);
        if (isUpdateResponse) {
            setTheme(R.style.LoginAppTheme);
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.food_weekly_v1);

        /*ImageView oneTo5TextView = findViewById(R.id.oneTo5TextView);
        ImageView sixTo10TextView = findViewById(R.id.sixTo10TextView);*/
        TextView nextButton = findViewById(R.id.nextButton);
        ImageView backIcon = findViewById(R.id.backIcon);
        recyclerView = findViewById(R.id.recyclerView);
        backIcon.setOnClickListener(view -> finish());
        ouncesEditText = findViewById(R.id.ouncesEditText);
        ouncesTextView = findViewById(R.id.ouncesTextView);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                nextButton.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
            }
        }
        isEdit = getIntent().getBooleanExtra("isEdit", false);
        /*oneTo5TextView.setOnClickListener(view -> {
            whichIndex = 0;
            setView(oneTo5TextView, sixTo10TextView);
        });

        sixTo10TextView.setOnClickListener(view -> {
            whichIndex = 1;
            setView(sixTo10TextView, oneTo5TextView);
        });*/

        if (isEdit) {
            foodM = getIntent().getParcelableExtra("model");

            /*if (foodM.eat_beef_or_lamb.equalsIgnoreCase("0")) {
                oneTo5TextView.performClick();
            } else {
                sixTo10TextView.performClick();
            }*/

            if (foodM.eat_meat.equalsIgnoreCase("0")) {

                if (foodM.eat_beef_or_lamb.equalsIgnoreCase("0")) {
                    if (foodM.ounces == 0) {
                        ouncesEditText.setText("16");
                    }
                } else if (foodM.eat_beef_or_lamb.equalsIgnoreCase("1")) {
                    ouncesEditText.setText(foodM.ounces + "");
                }
            } else if (foodM.eat_meat.equalsIgnoreCase("1")) {
                ouncesEditText.setText(foodM.ounces + "");
            }

            nextButton.setText("Save");
        }


        if (isUpdateResponse) {
            String eat_beef_or_lamb = getIntent().getStringExtra("eat_beef_or_lamb");
            /*if (eat_beef_or_lamb != null && eat_beef_or_lamb.equalsIgnoreCase("0")) {
                oneTo5TextView.performClick();
            } else {
                sixTo10TextView.performClick();
            }*/
        }

        nextButton.setOnClickListener(view -> {

            if (whichIndex == -1) {
                showMessage(getString(R.string.str_please_select_option));
                return;
            }

            String ouncesEditTextStr = ouncesEditText.getText().toString().trim();
            if (check_eat_meat && enterOunces) {
                if (ouncesEditTextStr.equalsIgnoreCase("")) {
                    showMessage(getString(R.string.str_please_enter_the_estimated_ounces_you_ate));
                    return;
                }
            } else {
                ouncesEditTextStr = "0";
            }

            if (isEdit) {
                //foodM.eat_meat = "1";
                foodM.eat_beef_or_lamb = String.valueOf(whichIndex);
                foodM.ounces = Integer.parseInt(ouncesEditTextStr);
                updateFood(this, foodM, "updateFood");
            } else {
                if (isUpdateResponse) {
                    //userModel.eat_meat = "1";
                    userModel.eat_beef_or_lamb = String.valueOf(whichIndex);
                    userModel.ounces = Integer.parseInt(ouncesEditTextStr);
                    userModel.beef_or_lamb_status = "1";
                    updateUser(this, userModel, Commons.updateUser);
                } else {
                    FoodModel foodModel = new FoodModel();
                    foodModel.eat_meat = userModel.eat_meat;
                    foodModel.eat_beef_or_lamb = String.valueOf(whichIndex);
                    foodModel.ounces = Integer.parseInt(ouncesEditTextStr);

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

            if (isEdit) {
                ArrayList<String> strings = getStringArrayList(foodM.eat_meat,this);

                if (foodM.eat_meat.equalsIgnoreCase("0")) {
                    check_eat_meat = true;
                } else if (foodM.eat_meat.equalsIgnoreCase("1")) {
                    check_eat_meat = true;
                } else if (foodM.eat_meat.equalsIgnoreCase("2") || foodM.eat_meat.equalsIgnoreCase("3")) {
                    check_eat_meat = false;
                }

                int selectedIndex = -1;
                if (isEdit) {
                    foodM = getIntent().getParcelableExtra("model");
                    selectedIndex = Integer.parseInt(foodM.eat_beef_or_lamb);
                }

                if (check_eat_meat) {
                    if (selectedIndex == 0 || selectedIndex == 1) {
                        enterOunces = true;
                        ouncesEditText.setVisibility(View.VISIBLE);
                        ouncesTextView.setVisibility(View.VISIBLE);

                        if (foodM.ounces == 0) {
                            ouncesEditText.setText("16");
                        } else {
                            ouncesEditText.setText(foodM.ounces + "");
                        }
                    }
                }
                AdapterFoodQuestions adapterFoodQuestions = new AdapterFoodQuestions(this, strings);
                adapterFoodQuestions.selectedIndex = selectedIndex;
                recyclerView.setLayoutManager(new LinearLayoutManager(this));
                recyclerView.setAdapter(adapterFoodQuestions);
            } else {
                ArrayList<String> strings = getStringArrayList(userModel.eat_meat,this);

                if (userModel.eat_meat.equalsIgnoreCase("0")) {
                    check_eat_meat = true;
                } else if (userModel.eat_meat.equalsIgnoreCase("1")) {
                    check_eat_meat = true;
                } else if (userModel.eat_meat.equalsIgnoreCase("2") || userModel.eat_meat.equalsIgnoreCase("3")) {
                    check_eat_meat = false;
                }

                int selectedIndex = -1;
                if (isEdit) {
                    foodM = getIntent().getParcelableExtra("model");
                    selectedIndex = Integer.parseInt(foodM.eat_beef_or_lamb);
                }

                boolean isUpdateResponse = getIntent().getBooleanExtra("isUpdateResponse", false);

                if (isUpdateResponse) {
                    String selectedIndexStr = getIntent().getStringExtra("eat_beef_or_lamb");
                    if (!selectedIndexStr.equalsIgnoreCase("")) {
                        selectedIndex = Integer.parseInt(selectedIndexStr);
                    }
                }

                if (check_eat_meat) {
                    if (selectedIndex == 0 || selectedIndex == 1) {
                        enterOunces = true;
                        ouncesEditText.setVisibility(View.VISIBLE);
                        ouncesTextView.setVisibility(View.VISIBLE);

                        ouncesEditText.setText(userModel.ounces + "");
                    }
                }
                AdapterFoodQuestions adapterFoodQuestions = new AdapterFoodQuestions(this, strings);
                adapterFoodQuestions.selectedIndex = selectedIndex;
                recyclerView.setLayoutManager(new LinearLayoutManager(this));
                recyclerView.setAdapter(adapterFoodQuestions);
            }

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

    public void setFood(int position) {
        whichIndex = position;
        if (check_eat_meat) {
            if (whichIndex == 0 || whichIndex == 1) {
                enterOunces = true;
                ouncesEditText.setVisibility(View.VISIBLE);
                ouncesTextView.setVisibility(View.VISIBLE);
                if (whichIndex == 0) {
                    ouncesEditText.setText("16");
                } else if (whichIndex == 1) {
                    ouncesEditText.setText("0");
                }
            } else {
                enterOunces = false;
                ouncesEditText.setVisibility(View.GONE);
                ouncesTextView.setVisibility(View.GONE);
            }
        } else {
            enterOunces = false;
            ouncesEditText.setVisibility(View.GONE);
            ouncesTextView.setVisibility(View.GONE);
        }
    }
}