package com.luta.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.adapters.AdapterChooseInterests;
import com.luta.baseclass.BaseActivity;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.UserCategoryInfoModel;
import com.luta.models.UserModel;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;

import java.util.ArrayList;

public class ChooseYourInterest extends BaseActivity implements ResponseInterface, AdapterChooseInterests.SendIds {
    /*  private ImageView imageView1, imageView2, imageView3, imageView4, imageView5, imageView6, imageView7;
      private TextView textView, textView1, textView2, textView3, textView4, textView5, textView6;
      private RelativeLayout heatingCoolingView, dailyTransView, sustainableFashionView, singleUsePlasticView, foodEmissionsView, travelView, waterView;
      private boolean isHeatingSelected, isDailyTransSelected, isSustainableFashionSelected, isSingleUsePlasticSelected,
              isFoodEmissionSelected, isTravelSelected, isWaterSelected;*/
    private UserModel userModel;
    private ArrayList<Integer> integers = new ArrayList<>();
    private AdapterChooseInterests adapterChooseInterests;
    private boolean isSignup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_choose_interest);

        userModel = getIntent().getParcelableExtra("userModel");
        isSignup = getIntent().getBooleanExtra("isSignup", false);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());
        TextView nextButton = findViewById(R.id.nextButton);
        RecyclerView recyclerView = findViewById(R.id.recyclerView);

        if (isSignup){
            backIcon.setVisibility(View.GONE);
        }

        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

        ArrayList<UserCategoryInfoModel> model = new ArrayList<>();
        model.add(new UserCategoryInfoModel(0, userId, "Heating & Cooling"));
        model.add(new UserCategoryInfoModel(1, userId, "Daily Transportation"));
        model.add(new UserCategoryInfoModel(2, userId, "Sustainable Fashion"));
        model.add(new UserCategoryInfoModel(3, userId, "Single-Use Items"));
        model.add(new UserCategoryInfoModel(4, userId, "Food Emissions"));
        model.add(new UserCategoryInfoModel(5, userId, "Travel"));
        model.add(new UserCategoryInfoModel(6, userId, "Water"));
        model.add(new UserCategoryInfoModel(7, userId, "Other"));

        nextButton.setOnClickListener(view -> {
            if (integers.size() == 0) {
                showMessage("Please select atleast one interest");
                return;
            }
            ArrayList<UserCategoryInfoModel> userCategoryInfoModels = new ArrayList<>();
            for (int i = 0; i < integers.size(); i++) {
                UserCategoryInfoModel userCategoryInfoModel = new UserCategoryInfoModel(0, userId, String.valueOf(integers.get(i)));
                userCategoryInfoModels.add(userCategoryInfoModel);
            }
            userModel.userCategoryInfo = userCategoryInfoModels;

            updateUser(this, userModel, "");
        });

        if (userModel.userCategoryInfo != null) {
            for (int i = 0; i < userModel.userCategoryInfo.size(); i++) {
                integers.add(Integer.valueOf(userModel.userCategoryInfo.get(i).category));
            }
        }

        adapterChooseInterests = new AdapterChooseInterests(this, model, integers);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapterChooseInterests);

                /*heatingCoolingView = findViewById(R.id.heatingCoolingView);
        dailyTransView = findViewById(R.id.dailyTransView);
        sustainableFashionView = findViewById(R.id.sustainableFashionView);
        singleUsePlasticView = findViewById(R.id.singleUsePlasticView);
        foodEmissionsView = findViewById(R.id.foodEmissionsView);
        travelView = findViewById(R.id.travelView);
        waterView = findViewById(R.id.waterView);*/


        /*imageView1 = findViewById(R.id.imageView1);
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
        textView6 = findViewById(R.id.textView6);*/



       /* isHeatingSelected = false;
        isDailyTransSelected = false;
        isFoodEmissionSelected = false;
        isWaterSelected = false;
        isSingleUsePlasticSelected = false;
        isTravelSelected = false;
        isSustainableFashionSelected = false;

        heatingCoolingView.setOnClickListener(view -> {
            setClicks(heatingCoolingView, isHeatingSelected, imageView1, textView);
            if (isHeatingSelected) {
                integers.remove(Integer.valueOf(0));
            } else {
                integers.add(0);
            }
            isHeatingSelected = !isHeatingSelected;
        });

        dailyTransView.setOnClickListener(view -> {
            setClicks(dailyTransView, isDailyTransSelected, imageView2, textView1);
            if (isDailyTransSelected) {
                integers.remove(Integer.valueOf(1));
            } else {
                integers.add(1);
            }
            isDailyTransSelected = !isDailyTransSelected;
        });

        sustainableFashionView.setOnClickListener(view -> {
            setClicks(sustainableFashionView, isSustainableFashionSelected, imageView3, textView2);
            if (isSustainableFashionSelected) {
                integers.remove(Integer.valueOf(2));
            } else {
                integers.add(2);
            }
            isSustainableFashionSelected = !isSustainableFashionSelected;
        });

        singleUsePlasticView.setOnClickListener(view -> {
            setClicks(singleUsePlasticView, isSingleUsePlasticSelected, imageView4, textView3);
            if (isSingleUsePlasticSelected) {
                integers.remove(Integer.valueOf(3));
            } else {
                integers.add(3);
            }
            isSingleUsePlasticSelected = !isSingleUsePlasticSelected;
        });

        foodEmissionsView.setOnClickListener(view -> {
            setClicks(foodEmissionsView, isFoodEmissionSelected, imageView5, textView4);
            if (isFoodEmissionSelected) {
                integers.remove(Integer.valueOf(4));
            } else {
                integers.add(4);
            }
            isFoodEmissionSelected = !isFoodEmissionSelected;
        });

        travelView.setOnClickListener(view -> {
            setClicks(travelView, isTravelSelected, imageView6, textView5);
            if (isTravelSelected) {
                integers.remove(Integer.valueOf(5));
            } else {
                integers.add(5);
            }
            isTravelSelected = !isTravelSelected;

        });

        waterView.setOnClickListener(view -> {
            setClicks(waterView, isWaterSelected, imageView7, textView6);
            if (isWaterSelected) {
                integers.remove(Integer.valueOf(6));
            } else {
                integers.add(6);
            }
            isWaterSelected = !isWaterSelected;
        });

        if (userModel.userCategoryInfo != null) {
            for (int i = 0; i < userModel.userCategoryInfo.size(); i++) {
                if (userModel.userCategoryInfo.get(i).category.equalsIgnoreCase("0")) {
                    isHeatingSelected = false;
                    heatingCoolingView.performClick();
                } else if (userModel.userCategoryInfo.get(i).category.equalsIgnoreCase("1")) {
                    isDailyTransSelected = false;
                    dailyTransView.performClick();
                } else if (userModel.userCategoryInfo.get(i).category.equalsIgnoreCase("2")) {
                    isFoodEmissionSelected = false;
                    foodEmissionsView.performClick();
                } else if (userModel.userCategoryInfo.get(i).category.equalsIgnoreCase("3")) {
                    isWaterSelected = false;
                    waterView.performClick();
                } else if (userModel.userCategoryInfo.get(i).category.equalsIgnoreCase("4")) {
                    isSingleUsePlasticSelected = false;
                    singleUsePlasticView.performClick();
                } else if (userModel.userCategoryInfo.get(i).category.equalsIgnoreCase("5")) {
                    isTravelSelected = false;
                    travelView.performClick();
                } else if (userModel.userCategoryInfo.get(i).category.equalsIgnoreCase("6")) {
                    isSustainableFashionSelected = false;
                    sustainableFashionView.performClick();
                }
            }
        }*/
    }

    /*private void setClicks(RelativeLayout relativeLayout, boolean isSelected,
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
    }*/

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        /*if (isSignup) {
            showMessage("Interests Added");
            Intent intent = new Intent(this, BottomNavigation.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        } else {*/
            showMessage("Interests Updated");
            setResult(RESULT_OK);
            finish();
        //}

    }

    @Override
    public void sendid(int id) {
        if (integers.contains(id)) {
            integers.remove(Integer.valueOf(id));
        } else {
            integers.add(id);
        }

        if (adapterChooseInterests != null) {
            adapterChooseInterests.integers = integers;
            adapterChooseInterests.notifyDataSetChanged();
        }
    }

    @Override
    public void onBackPressed() {
        if (!isSignup) {
            super.onBackPressed();
        }
    }
}