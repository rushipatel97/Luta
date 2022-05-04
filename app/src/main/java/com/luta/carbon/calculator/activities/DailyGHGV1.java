package com.luta.carbon.calculator.activities;

import static com.luta.carbon.calculator.utils.Commons.postDailyChallenge;
import static com.luta.carbon.calculator.utils.Commons.showSnackbar;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.addisonelliott.segmentedbutton.SegmentedButtonGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.JsonElement;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.adapters.AdapterDailyGHGChallenge;
import com.luta.carbon.calculator.baseclass.BaseActivity;
import com.luta.carbon.calculator.interfaces.ResponseInterface;
import com.luta.carbon.calculator.models.AverageEngagementModel;
import com.luta.carbon.calculator.models.DailyEngagementModel;
import com.luta.carbon.calculator.models.UserModel;
import com.luta.carbon.calculator.utils.Commons;
import com.luta.carbon.calculator.utils.LutaPreferences;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class DailyGHGV1 extends BaseActivity implements ResponseInterface, AdapterDailyGHGChallenge.DeleteDailyEntryLocal,
        AdapterDailyGHGChallenge.EditDailyEntryLocal {

    private RecyclerView recyclerView;
    private RelativeLayout myCarView, publicTransportView, carPoolView, motorBikeView, bikeView, walkView;
    private TextView myCarText, publicTransportText, carPoolText, motorBikeText, bikeText, walkText;
    private String carType = "";
    private String modeOfTransportation = "";
    private UserModel userModel;
    private ArrayList<DailyEngagementModel> dailyEngagementModels = new ArrayList<>();
    private ArrayList<AverageEngagementModel> averageEngagementModels = new ArrayList<>();
    private AdapterDailyGHGChallenge adapterDailyGHGChallenge;
    private int editPosition;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.daily_ghg_v1);

        setId();

        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        getUserDetailsById(this, userId, "getProfile");
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getProfile")) {
            userModel = UserModel.getUserModel(jsonElement);
        } else if (apiTag.equalsIgnoreCase(postDailyChallenge)) {
            LutaPreferences.getInstance().getEditor().putBoolean(Commons.dailyGhgAdded, true).apply();

            if (getIntent().getBooleanExtra("homeScreen", false)) {
                setResult(RESULT_OK);
                finish();
            } else {
                Intent intent = new Intent(this, FlightControlV1.class);
                startActivity(intent);
            }
        }
    }

    private void setId() {

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> {
            if (!getIntent().getBooleanExtra("homeScreen", false)) {
                finish();
            }
        });

        recyclerView = findViewById(R.id.ghgChallengeRecyclerView);
        TextView nextButton = findViewById(R.id.nextButton);
        LinearLayout dataSource = findViewById(R.id.dataSource);

        dataSource.setOnClickListener(view -> {
            showAlertMessage();
        });

        nextButton.setOnClickListener(view -> showAlert());

        showDialog(this, false);
    }

    public void showDialog(Context context, boolean isEdit) {
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        if (userId == 0) {
            showSnackbar(this, "Please login first", false);
            return;
        }
        final Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.popup_add_data);

        EditText kmsEditText = dialog.findViewById(R.id.kmsEditText);
        TextView addButton = dialog.findViewById(R.id.addButton);
        ImageView cancelIcon = dialog.findViewById(R.id.cancelIcon);
        ImageView infoImageView = dialog.findViewById(R.id.infoImageView);
        myCarView = dialog.findViewById(R.id.myCarView);
        publicTransportView = dialog.findViewById(R.id.publicTransportView);
        carPoolView = dialog.findViewById(R.id.carPoolView);
        motorBikeView = dialog.findViewById(R.id.motorBikeView);
        bikeView = dialog.findViewById(R.id.bikeView);
        walkView = dialog.findViewById(R.id.walkView);

        myCarText = dialog.findViewById(R.id.myCarText);
        publicTransportText = dialog.findViewById(R.id.publicTransportText);
        carPoolText = dialog.findViewById(R.id.carPoolText);
        motorBikeText = dialog.findViewById(R.id.motorBikeText);
        bikeText = dialog.findViewById(R.id.bikeText);
        walkText = dialog.findViewById(R.id.walkText);

        RelativeLayout carPoolExtraLayout = dialog.findViewById(R.id.carPoolExtraLayout);
        SegmentedButtonGroup tabsView1 = dialog.findViewById(R.id.tabsView1);
        SegmentedButtonGroup tabsView = dialog.findViewById(R.id.tabsView);

        kmsEditText.setHint("Estimate your average daily commute in kms.");

        cancelIcon.setOnClickListener(view -> dialog.cancel());
        infoImageView.setOnClickListener(view -> {
            showInfo();
        });

        myCarView.setOnClickListener(view -> {
            setPopupBoxBackground(1);
            if (carPoolExtraLayout.getVisibility() != View.GONE) {
                carPoolExtraLayout.setVisibility(View.GONE);
            }
            if (userModel == null || userModel.carModel == null) {
                Intent intent = new Intent(this, AddCar.class);
                startActivityForResult(intent, 111);
                return;
            }

            carType = userModel.carModel.car_type;
            modeOfTransportation = "0";
        });

        publicTransportView.setOnClickListener(view -> {
            setPopupBoxBackground(2);
            if (carPoolExtraLayout.getVisibility() != View.GONE) {
                carPoolExtraLayout.setVisibility(View.GONE);
            }
            modeOfTransportation = "1";
            carType = "";
        });

        carPoolView.setOnClickListener(view -> {
            setPopupBoxBackground(3);
            if (carPoolExtraLayout.getVisibility() != View.VISIBLE) {
                carPoolExtraLayout.setVisibility(View.VISIBLE);
            }
            modeOfTransportation = "2";
        });

        motorBikeView.setOnClickListener(view -> {
            setPopupBoxBackground(4);
            if (carPoolExtraLayout.getVisibility() != View.GONE) {
                carPoolExtraLayout.setVisibility(View.GONE);
            }

            modeOfTransportation = "3";
            carType = "";
        });

        bikeView.setOnClickListener(view -> {
            setPopupBoxBackground(5);
            if (carPoolExtraLayout.getVisibility() != View.GONE) {
                carPoolExtraLayout.setVisibility(View.GONE);
            }
            modeOfTransportation = "4";
            carType = "";
        });

        walkView.setOnClickListener(view -> {
            setPopupBoxBackground(6);
            if (carPoolExtraLayout.getVisibility() != View.GONE) {
                carPoolExtraLayout.setVisibility(View.GONE);
            }
            modeOfTransportation = "5";
            carType = "";
        });

        if (isEdit) {
            modeOfTransportation = dailyEngagementModels.get(editPosition).mode_of_transportation;
            addButton.setText(getResources().getString(R.string.update));
            kmsEditText.setText(dailyEngagementModels.get(editPosition).travel_kilometers);
            setPopupBoxBackground(Integer.parseInt(dailyEngagementModels.get(editPosition).mode_of_transportation) + 1);
        }

        addButton.setOnClickListener(view -> {
            String kms = kmsEditText.getText().toString().trim();
            if (kms.equalsIgnoreCase("")) {
                showSnackbar(this, getString(R.string.select_how_km_average), false);
                return;
            }

            int number = 0;
            if (modeOfTransportation.equalsIgnoreCase("2")) {
                if (tabsView.getPosition() == 2) {
                    carType = "0";
                } else if (tabsView.getPosition() == 1) {
                    carType = "1";
                } else {
                    carType = "2";
                }
                number = tabsView1.getPosition() + 2;
            }

            dialog.dismiss();

            AverageEngagementModel averageEngagementModel = new AverageEngagementModel(0,
                    userId, kms, modeOfTransportation, "",
                    carType, number, System.currentTimeMillis());

            if (isEdit) {
                averageEngagementModels.set(editPosition, averageEngagementModel);
            } else {
                averageEngagementModels.add(averageEngagementModel);
            }

            DailyEngagementModel dE = new DailyEngagementModel(0,
                    userId, getCurrentDateApi(), kms, modeOfTransportation, "",
                    carType, number, System.currentTimeMillis()/1000);

            if (isEdit) {
                dailyEngagementModels.set(editPosition, dE);
            } else {
                dailyEngagementModels.add(dE);
            }

            if (adapterDailyGHGChallenge == null) {
                adapterDailyGHGChallenge = new AdapterDailyGHGChallenge(this, dailyEngagementModels, false);
                adapterDailyGHGChallenge.isOnBoarding = true;
                recyclerView.setLayoutManager(new LinearLayoutManager(this));
                recyclerView.setAdapter(adapterDailyGHGChallenge);
            } else {
                adapterDailyGHGChallenge.notifyDataSetChanged();
            }
        });

        dialog.getWindow().setLayout(RelativeLayout.LayoutParams.MATCH_PARENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT);
        dialog.show();
    }

    public String getCurrentDateApi() {
        Date c = Calendar.getInstance().getTime();
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        return df.format(c);
    }

    private void setPopupBoxBackground(int i) {
        myCarView.setBackgroundResource(R.drawable.grey_box);
        publicTransportView.setBackgroundResource(R.drawable.grey_box);
        carPoolView.setBackgroundResource(R.drawable.grey_box);
        motorBikeView.setBackgroundResource(R.drawable.grey_box);
        bikeView.setBackgroundResource(R.drawable.grey_box);
        walkView.setBackgroundResource(R.drawable.grey_box);

        myCarText.setTextColor(getResources().getColor(R.color.black));
        publicTransportText.setTextColor(getResources().getColor(R.color.black));
        carPoolText.setTextColor(getResources().getColor(R.color.black));
        motorBikeText.setTextColor(getResources().getColor(R.color.black));
        bikeText.setTextColor(getResources().getColor(R.color.black));
        walkText.setTextColor(getResources().getColor(R.color.black));

        if (i == 1) {
            myCarView.setBackgroundResource(R.drawable.unselected_button);
            myCarText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (i == 2) {
            publicTransportView.setBackgroundResource(R.drawable.unselected_button);
            publicTransportText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (i == 3) {
            carPoolView.setBackgroundResource(R.drawable.unselected_button);
            carPoolText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (i == 4) {
            motorBikeView.setBackgroundResource(R.drawable.unselected_button);
            motorBikeText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (i == 5) {
            bikeView.setBackgroundResource(R.drawable.unselected_button);
            bikeText.setTextColor(getResources().getColor(R.color.appGreen));
        } else if (i == 6) {
            walkView.setBackgroundResource(R.drawable.unselected_button);
            walkText.setTextColor(getResources().getColor(R.color.appGreen));
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 333) {
            listAlert(this, Commons.listAlerts);
        } else if (requestCode == 111 && resultCode == RESULT_OK) {
            if (data != null) {
                if (this.userModel != null) {
                    modeOfTransportation = "0";
                    this.userModel.carModel = data.getParcelableExtra("carInfo");
                }
            }
        }
    }

    private void showAlert() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(getResources().getString(R.string.add_another_mode))
                .setCancelable(false)
                .setPositiveButton("Yes", (dialog, id) -> {
                    dialog.dismiss();
                    showDialog(this, false);
                })
                .setNegativeButton("No", (dialog, id) -> {
                    dialog.dismiss();
                    if (averageEngagementModels.size() == 0) {
                        showSnackbar(this, "Please enter atleast one", false);
                        return;
                    }
                    addUserAverageEngagement(this, averageEngagementModels, postDailyChallenge);
                });
        AlertDialog alert = builder.create();
        alert.show();
    }

    @Override
    public void deleteLocal(int pos) {
        dailyEngagementModels.remove(pos);
        averageEngagementModels.remove(pos);

        if (adapterDailyGHGChallenge != null) {
            adapterDailyGHGChallenge.notifyDataSetChanged();
        }
    }

    private void showAlertMessage() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("Data Source: My Car - Natural Resources Canada\n\nDisclaimer: For Public Transport and Motorcycles, Luta's research included a combination of data sources. If you are interested in knowing more, please contact us at: help@lutaapp.com.");
        AlertDialog alert = builder.create();
        alert.show();
    }

    @Override
    public void editLocal(int position) {
        this.editPosition = position;
        showDialog(this, true);
    }

    @Override
    public void onBackPressed() {

    }

    public void showInfo() {
        BottomSheetDialog changePwBottomSheet = new BottomSheetDialog(this, R.style.DialogStyle);
        changePwBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);

        View bottomSheetView = getLayoutInflater().inflate(R.layout.dialog_info_add, null);
        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        closeImageView.setOnClickListener(view -> {
            changePwBottomSheet.dismiss();
        });

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }
}