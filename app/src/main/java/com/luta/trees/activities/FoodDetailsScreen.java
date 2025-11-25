package com.luta.trees.activities;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterFood;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.FoodModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

import java.util.ArrayList;

public class FoodDetailsScreen extends BaseActivity implements ResponseInterface {

    private UserModel userModel;
    private RecyclerView recyclerView;
    private TextView nodataTextView;
    private AppCompatButton thisweekResponseButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_food_details);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        ImageView infoImageView = findViewById(R.id.infoImageView);

        infoImageView.setOnClickListener(view -> {
            showFoodDialogForPopUp();
        });

        /*TextView runningTotalTextView = findViewById(R.id.runningTotalTextView);
        TextView changeInitialResponse = findViewById(R.id.changeInitialResponse);
        TextView thisWeekTextWeek = findViewById(R.id.thisWeekTextWeek);*/
        nodataTextView = findViewById(R.id.nodataTextView);
        recyclerView = findViewById(R.id.recyclerView);
        thisweekResponseButton = findViewById(R.id.thisweekResponseButton);
        ImageView settingsImageView = findViewById(R.id.settingsImageView);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                thisweekResponseButton.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
            }
        }
        /*String foodValue = getIntent().getStringExtra("foodValue");
        runningTotalTextView.setText("Running Total\n" + foodValue);*/

        settingsImageView.setOnClickListener(view -> {

            Intent intent = new Intent(this, FoodControlV1.class);
            intent.putExtra("isUpdateResponse", true);
            startActivityForResult(intent, 121);

            //showDialogforOptions(this);
            /*AlertDialog.Builder builder = new AlertDialog.Builder(this);

            String[] titles = new String[]{"Change initial interview response"};

            builder.setItems(titles, (dialog, which) -> {
                if (which == 0) {
                    Intent intent = new Intent(this, FoodControlV1.class);
                    intent.putExtra("isUpdateResponse", true);
                    startActivityForResult(intent, 121);
                }
            });

            AlertDialog dialog = builder.create();
            dialog.show();*/
        });

        thisweekResponseButton.setOnClickListener(view -> {
            /*if (userModel != null && userModel.eat_meat.equalsIgnoreCase("1")) {*/
                Intent intent = new Intent(this, FoodEatV1.class);
                intent.putExtra("isUpdateResponse", true);
                intent.putExtra("eat_beef_or_lamb", userModel.eat_beef_or_lamb);
                startActivityForResult(intent, 121);
            //}
        });

        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        getUserDetailsById(this, userId, "getProfile");
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getProfile")) {
            userModel = UserModel.getUserModel(jsonElement);

            /*if (userModel.eat_meat.equalsIgnoreCase("1")) {
                thisweekResponseButton.setVisibility(View.VISIBLE);
            } else {
                thisweekResponseButton.setVisibility(View.GONE);
            }*/

            userFoodCalculator(this, "foodCalculator");
        } else if (apiTag.equalsIgnoreCase("foodCalculator")) {
            ArrayList<FoodModel> foodModels = FoodModel.getFood(jsonElement);

            AdapterFood adapterFood = new AdapterFood(this, foodModels);
            adapterFood.eat_beef_or_lamb = userModel.eat_beef_or_lamb;
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapterFood);

            if (foodModels.size() > 0) {
                nodataTextView.setVisibility(View.GONE);
            } else {
                nodataTextView.setVisibility(View.VISIBLE);
            }
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 121 && resultCode == RESULT_OK) {
            setResult(RESULT_OK);

            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            getUserDetailsById(this, userId, "getProfile");
        }
    }

    public void showFoodDialogForPopUp() {
        BottomSheetDialog changePwBottomSheet = new BottomSheetDialog(this, R.style.DialogStyle);
        changePwBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);

        View bottomSheetView = getLayoutInflater().inflate(R.layout.dialog_food_impact, null);
        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        closeImageView.setOnClickListener(view -> {
            changePwBottomSheet.dismiss();
        });

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }

    public void showDialogforOptions(Activity activity) {
        final Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.popup_options_response);

        TextView option1 = dialog.findViewById(R.id.option1);
        TextView option2 = dialog.findViewById(R.id.option2);
        ImageView cancelImageView = dialog.findViewById(R.id.cancelImageView);
        View viewLine = dialog.findViewById(R.id.viewLine);

        option2.setVisibility(View.GONE);
        viewLine.setVisibility(View.GONE);

        cancelImageView.setOnClickListener(view -> {
            dialog.dismiss();
        });

        option1.setOnClickListener(view -> {
            dialog.dismiss();

            Intent intent = new Intent(this, FoodControlV1.class);
            intent.putExtra("isUpdateResponse", true);
            startActivityForResult(intent, 121);
        });

        dialog.getWindow().setLayout(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
        dialog.show();
    }
}