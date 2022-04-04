package com.luta.carbon.calculator.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.adapters.AdapterChooseInterests;
import com.luta.carbon.calculator.baseclass.BaseActivity;
import com.luta.carbon.calculator.interfaces.ResponseInterface;
import com.luta.carbon.calculator.models.UserCategoryInfoModel;
import com.luta.carbon.calculator.models.UserModel;
import com.luta.carbon.calculator.utils.Commons;
import com.luta.carbon.calculator.utils.LutaPreferences;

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
    private boolean isOnboarding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_choose_interest);

        userModel = getIntent().getParcelableExtra("userModel");
        isSignup = getIntent().getBooleanExtra("isSignup", false);
        isOnboarding = getIntent().getBooleanExtra("isOnboarding", false);

        TextView titleTextView = findViewById(R.id.titleTextView);
        TextView chooseInterestText = findViewById(R.id.chooseInterestText);
        TextView selectAll = findViewById(R.id.selectAll);
        ImageView backIcon = findViewById(R.id.backIcon);

        if (isOnboarding) {
            backIcon.setVisibility(View.GONE);
        }

        selectAll.setOnClickListener(view -> {
            if (selectAll.getText().toString().equalsIgnoreCase("Select All")) {
                selectAll();
                selectAll.setText("Deselect All");
            } else {
                selectAll.setText("Select All");
                deselectAll();
            }
        });

        backIcon.setOnClickListener(view -> {
            if (isSignup) {
                Intent intent = new Intent();
                intent.putExtra("notSelected", true);
                setResult(RESULT_OK, intent);
            }
            finish();
        });
        TextView nextButton = findViewById(R.id.nextButton);
        RecyclerView recyclerView = findViewById(R.id.recyclerView);

        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

        ArrayList<UserCategoryInfoModel> model = new ArrayList<>();
        model.add(new UserCategoryInfoModel(0, userId, getString(R.string.heating_cooling_add)));
        //model.add(new UserCategoryInfoModel(1, userId, getString(R.string.daily_transportation)));
        model.add(new UserCategoryInfoModel(2, userId, getString(R.string.sustainable_fashion)));
        model.add(new UserCategoryInfoModel(3, userId, getString(R.string.single_use_items)));
        model.add(new UserCategoryInfoModel(4, userId, getString(R.string.food_emissions)));
        model.add(new UserCategoryInfoModel(8, userId, getString(R.string.renewable_energy)));
        //model.add(new UserCategoryInfoModel(9, userId, getString(R.string.edi_sustainability)));
        model.add(new UserCategoryInfoModel(5, userId, getString(R.string.travel)));
        model.add(new UserCategoryInfoModel(6, userId, getString(R.string.water)));
        model.add(new UserCategoryInfoModel(10, userId, getString(R.string.greenTips)));
        model.add(new UserCategoryInfoModel(7, userId, getString(R.string.other)));

        nextButton.setOnClickListener(view -> {
            if (integers.size() < 3) {
                showMessage(getString(R.string.select_three_intrest));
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

            if (integers.size() == model.size()) {
                selectAll.setText("Deselect All");
            }
        }

        adapterChooseInterests = new AdapterChooseInterests(this, model, integers);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapterChooseInterests);
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        /*if (isSignup) {
            showMessage("Interests Added");
            Intent intent = new Intent(this, BottomNavigation.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        } else {*/

        if (isOnboarding) {
            showMessage(getString(R.string.interests_add));

            Intent intent = new Intent(this, RBCHomeScreen.class);
            intent.putExtra("isFromOnBoarding", true);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        } else {
            showMessage(getString(R.string.interests_update_text));
            setResult(RESULT_OK);
            finish();
        }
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
        if (!isOnboarding) {
            if (!isSignup) {
                super.onBackPressed();
            } else {
                Intent intent = new Intent();
                intent.putExtra("notSelected", true);
                setResult(RESULT_OK, intent);
                finish();
            }
        }
    }

    private void selectAll() {
        if (adapterChooseInterests != null) {
            integers.clear();
            for (int i = 0; i < adapterChooseInterests.models.size(); i++) {
                integers.add(adapterChooseInterests.models.get(i).id);
            }

            adapterChooseInterests.integers = integers;
            adapterChooseInterests.notifyDataSetChanged();
        }
    }

    private void deselectAll() {
        if (adapterChooseInterests != null) {

            integers.clear();
            adapterChooseInterests.integers = integers;
            adapterChooseInterests.notifyDataSetChanged();
        }
    }
}