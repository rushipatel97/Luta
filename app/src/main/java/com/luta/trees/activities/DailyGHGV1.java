package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.postDailyChallenge;
import static com.luta.trees.utils.Commons.showSnackbar;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.addisonelliott.segmentedbutton.SegmentedButtonGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterDailyGHGChallenge;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.AverageEngagementModel;
import com.luta.trees.models.DailyEngagementModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class DailyGHGV1 extends BaseActivity implements ResponseInterface, AdapterDailyGHGChallenge.DeleteDailyEntryLocal, AdapterDailyGHGChallenge.EditDailyEntryLocal {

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
    private boolean editResponse;
    //private TextView labelTextView;
    int number = 0;
    boolean weekdaysSelected = false;
    private boolean isPersonalRadio = true;
    private boolean isWorkRadio = false;
    private boolean radio1 = false;
    private boolean radio2 = false;
    private boolean radio3 = false;
    private boolean radio4 = false;
    private boolean radio5 = false;
    private boolean radio6 = false;
    private boolean radio7 = false;
    private String kms = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.daily_ghg_v1);

        editResponse = getIntent().getBooleanExtra("editResponse", false);

        TextView textView = findViewById(R.id.textView);
        if (editResponse) {
            textView.setText(getResources().getString(R.string.str_initial_interview_response));
        }

        setId();

        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        getUserDetailsById(this, userId, "getProfile");
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getProfile")) {
            userModel = UserModel.getUserModel(jsonElement);

            if (editResponse) {
                getAveragedailytravel(this, "getAveragedailytravel");
            }
        } else if (apiTag.equalsIgnoreCase("getAveragedailytravel")) {
            averageEngagementModels = AverageEngagementModel.getAverageEngagements(jsonElement);


            for (int i = 0; i < averageEngagementModels.size(); i++) {
                int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);

                int number = 0;
                if (averageEngagementModels.get(i).mode_of_transport.equalsIgnoreCase("2")) {
                    number = 2;
                }

                DailyEngagementModel dE = new DailyEngagementModel(0, userId, getCurrentDateApi(), averageEngagementModels.get(i).averagekms, averageEngagementModels.get(i).mode_of_transport, "", averageEngagementModels.get(i).car_type, number, averageEngagementModels.get(i).creationTimestamp);
                dE.is_travelling_monday = averageEngagementModels.get(i).is_travelling_monday;
                dE.is_travelling_tuesday = averageEngagementModels.get(i).is_travelling_tuesday;
                dE.is_travelling_wednesday = averageEngagementModels.get(i).is_travelling_wednesday;
                dE.is_travelling_thursday = averageEngagementModels.get(i).is_travelling_thursday;
                dE.is_travelling_friday = averageEngagementModels.get(i).is_travelling_friday;
                dE.is_travelling_saturday = averageEngagementModels.get(i).is_travelling_saturday;
                dE.is_travelling_sunday = averageEngagementModels.get(i).is_travelling_sunday;
                dE.travel_type = averageEngagementModels.get(i).travel_type;

                dailyEngagementModels.add(dE);
            }

            adapterDailyGHGChallenge = new AdapterDailyGHGChallenge(this, dailyEngagementModels, false);
            adapterDailyGHGChallenge.isOnBoarding = true;
            adapterDailyGHGChallenge.isOnBoardingEdit = editResponse;
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapterDailyGHGChallenge);
        } else if (apiTag.equalsIgnoreCase(postDailyChallenge)) {

            if (editResponse) {
                setResult(RESULT_OK);
                finish();
                return;
            }
            LutaPreferences.getInstance().getEditor().putBoolean(Commons.dailyGhgAdded, true).apply();

            if (getIntent().getBooleanExtra("homeScreen", false)) {
                setResult(RESULT_OK);
                finish();
            } else {
                Intent intent = new Intent(this, FoodControlV1.class);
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
        ImageView addIcon = findViewById(R.id.addIcon);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                nextButton.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
            }
        }
        addIcon.setOnClickListener(v -> {
            reset();
            showDialog(this, false, "");
        });

        dataSource.setOnClickListener(view -> {
            showAlertMessage();
        });

        nextButton.setOnClickListener(view -> {
            if (averageEngagementModels.size() == 0) {
                showSnackbar(this, getString(R.string.str_please_enter_atleast_one), false);
                return;
            }
            addUserAverageEngagement(this, averageEngagementModels, postDailyChallenge);
            //showAlert();
        });

        if (editResponse) {
            nextButton.setText(getResources().getString(R.string.str_save));
        }

        if (!editResponse) {
            showDialog(this, false, "");
        }
        TextView skipTextView = findViewById(R.id.skipTextView);

        skipTextView.setOnClickListener(view -> {
            Intent intent = new Intent(this, HomeScreen.class);
            intent.putExtra("isFromSkipInterView", true);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }

    public void showDialog(Context context, boolean isEdit, String transport) {
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        if (userId == 0) {
            showSnackbar(this, getResources().getString(R.string.str_please_login_first), false);
            return;
        }
        final Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.popup_add_data);

        RadioButton personalRadio = dialog.findViewById(R.id.personalRadio);
        RadioButton workRadio = dialog.findViewById(R.id.workRadio);

        EditText kmsEditText = dialog.findViewById(R.id.kmsEditText);
        TextView titleText = dialog.findViewById(R.id.titleText);
        TextView addButton = dialog.findViewById(R.id.addButton);
        ImageView cancelIcon = dialog.findViewById(R.id.cancelIcon);
        ImageView infoImageView = dialog.findViewById(R.id.infoImageView);

        CheckBox checkBox1 = dialog.findViewById(R.id.checkbox1);
        CheckBox checkBox2 = dialog.findViewById(R.id.checkbox2);
        CheckBox checkBox3 = dialog.findViewById(R.id.checkbox3);
        CheckBox checkBox4 = dialog.findViewById(R.id.checkbox4);
        CheckBox checkBox5 = dialog.findViewById(R.id.checkbox5);
        CheckBox checkBox6 = dialog.findViewById(R.id.checkbox6);
        CheckBox checkBox7 = dialog.findViewById(R.id.checkbox7);
        AppCompatButton weekdaysSelect = dialog.findViewById(R.id.weekdaysSelect);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                addButton.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
            }
        }
        kmsEditText.setHint(getString(R.string.str_average_daily_kms_travelled));

        weekdaysSelect.setOnClickListener(v -> {
            weekdaysSelected = !weekdaysSelected;

            if (weekdaysSelected) {
                weekdaysSelect.setTextColor(context.getResources().getColor(R.color.white));
                weekdaysSelect.setBackgroundTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.appColor)));
                if (Commons.isLutaDemoEnable()) {
                    if (LutaPreferences.getInstance().hasCustomAppColor()) {
                        int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                        weekdaysSelect.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
                    }
                }
            } else {
                weekdaysSelect.setTextColor(context.getResources().getColor(R.color.black));
                weekdaysSelect.setBackgroundTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.grey3)));
            }

            checkBox1.setChecked(weekdaysSelected);
            checkBox2.setChecked(weekdaysSelected);
            checkBox3.setChecked(weekdaysSelected);
            checkBox4.setChecked(weekdaysSelected);
            checkBox5.setChecked(weekdaysSelected);
        });

        personalRadio.setOnCheckedChangeListener((buttonView, isChecked) -> {
            workRadio.setChecked(!isChecked);
        });

        workRadio.setOnCheckedChangeListener((buttonView, isChecked) -> {
            personalRadio.setChecked(!isChecked);
        });

        infoImageView.setOnClickListener(view -> showInfo());

        titleText.setOnClickListener(view -> {
            dialog.dismiss();
            kms = kmsEditText.getText().toString().trim();
            isPersonalRadio = personalRadio.isChecked();
            isWorkRadio = workRadio.isChecked();
            radio1 = checkBox1.isChecked();
            radio2 = checkBox2.isChecked();
            radio3 = checkBox3.isChecked();
            radio4 = checkBox4.isChecked();
            radio5 = checkBox5.isChecked();
            radio6 = checkBox6.isChecked();
            radio7 = checkBox7.isChecked();
            showDialogForModeSelect(context, isEdit, isEdit ? dailyEngagementModels.get(editPosition) : null);
        });

        cancelIcon.setOnClickListener(view -> dialog.cancel());

        if (isEdit) {
            modeOfTransportation = dailyEngagementModels.get(editPosition).mode_of_transportation;
            if (transport.equalsIgnoreCase("")) {
                transport = modeOfTransportation;
            }else{
                modeOfTransportation = transport;
            }
            addButton.setText(getResources().getString(R.string.update));
            kmsEditText.setText(dailyEngagementModels.get(editPosition).travel_kilometers);

            checkBox1.setChecked(dailyEngagementModels.get(editPosition).is_travelling_monday.equalsIgnoreCase("1"));
            checkBox2.setChecked(dailyEngagementModels.get(editPosition).is_travelling_tuesday.equalsIgnoreCase("1"));
            checkBox3.setChecked(dailyEngagementModels.get(editPosition).is_travelling_wednesday.equalsIgnoreCase("1"));
            checkBox4.setChecked(dailyEngagementModels.get(editPosition).is_travelling_thursday.equalsIgnoreCase("1"));
            checkBox5.setChecked(dailyEngagementModels.get(editPosition).is_travelling_friday.equalsIgnoreCase("1"));
            checkBox6.setChecked(dailyEngagementModels.get(editPosition).is_travelling_saturday.equalsIgnoreCase("1"));
            checkBox7.setChecked(dailyEngagementModels.get(editPosition).is_travelling_sunday.equalsIgnoreCase("1"));

            kms = kmsEditText.getText().toString().trim();
            isPersonalRadio = personalRadio.isChecked();
            isWorkRadio = workRadio.isChecked();
            radio1 = checkBox1.isChecked();
            radio2 = checkBox2.isChecked();
            radio3 = checkBox3.isChecked();
            radio4 = checkBox4.isChecked();
            radio5 = checkBox5.isChecked();
            radio6 = checkBox6.isChecked();
            radio7 = checkBox7.isChecked();
        }

        if (transport.equalsIgnoreCase("0")) {
            titleText.setText(context.getString(R.string.my_car_text));
        } else if (transport.equalsIgnoreCase("1")) {
            titleText.setText(context.getString(R.string.public_tran_text));
        } else if (transport.equalsIgnoreCase("2")) {
            titleText.setText(context.getString(R.string.car_pool_t));
        } else if (transport.equalsIgnoreCase("3")) {
            titleText.setText(context.getString(R.string.motor_bike_t));
        } else if (transport.equalsIgnoreCase("4")) {
            titleText.setText(context.getString(R.string.bike_text));
        } else if (transport.equalsIgnoreCase("5")) {
            titleText.setText(context.getString(R.string.walking_text));
        }

        checkBox1.setChecked(radio1);
        checkBox2.setChecked(radio2);
        checkBox3.setChecked(radio3);
        checkBox4.setChecked(radio4);
        checkBox5.setChecked(radio5);
        checkBox6.setChecked(radio6);
        checkBox7.setChecked(radio7);
        personalRadio.setChecked(isPersonalRadio);
        workRadio.setChecked(isWorkRadio);
        kmsEditText.setText(kms);

        addButton.setOnClickListener(view -> {
            String kmss = kmsEditText.getText().toString().trim();
            if (kmss.equalsIgnoreCase("")) {
                showSnackbar(this, getString(R.string.select_how_km), false);
                return;
            }

            if (modeOfTransportation.equalsIgnoreCase("")) {
                showSnackbar(this, getString(R.string.str_please_select_mode_of_transport), false);
                return;
            }

            CheckBox[] checkboxes = {checkBox1, checkBox2, checkBox3, checkBox4, checkBox5, checkBox6, checkBox7};
            boolean isAtLeastOneChecked = false;
            for (CheckBox checkbox : checkboxes) {
                if (checkbox.isChecked()) {
                    isAtLeastOneChecked = true;
                    break;
                }
            }
            if (!isAtLeastOneChecked) {
                showSnackbar(this, getString(R.string.select_how_days), false);
                return;
            }

            AverageEngagementModel averageEngagementModel = new AverageEngagementModel(0, userId, kmss, modeOfTransportation, "", carType, number, System.currentTimeMillis());
            averageEngagementModel.is_travelling_monday = checkBox1.isChecked() ? "1" : "0";
            averageEngagementModel.is_travelling_tuesday = checkBox2.isChecked() ? "1" : "0";
            averageEngagementModel.is_travelling_wednesday = checkBox3.isChecked() ? "1" : "0";
            averageEngagementModel.is_travelling_thursday = checkBox4.isChecked() ? "1" : "0";
            averageEngagementModel.is_travelling_friday = checkBox5.isChecked() ? "1" : "0";
            averageEngagementModel.is_travelling_saturday = checkBox6.isChecked() ? "1" : "0";
            averageEngagementModel.is_travelling_sunday = checkBox7.isChecked() ? "1" : "0";
            if (personalRadio.isChecked()) {
                averageEngagementModel.travel_type = "0";
            } else {
                averageEngagementModel.travel_type = "1";
            }

            if (isEdit) {
                averageEngagementModel.id = averageEngagementModels.get(editPosition).id;
                averageEngagementModels.set(editPosition, averageEngagementModel);
            } else {
                averageEngagementModels.add(averageEngagementModel);
            }

            DailyEngagementModel dE = new DailyEngagementModel(0, userId, getCurrentDateApi(), kmss, modeOfTransportation, "", carType, number, System.currentTimeMillis() / 1000);
            dE.is_travelling_monday = checkBox1.isChecked() ? "1" : "0";
            dE.is_travelling_tuesday = checkBox2.isChecked() ? "1" : "0";
            dE.is_travelling_wednesday = checkBox3.isChecked() ? "1" : "0";
            dE.is_travelling_thursday = checkBox4.isChecked() ? "1" : "0";
            dE.is_travelling_friday = checkBox5.isChecked() ? "1" : "0";
            dE.is_travelling_saturday = checkBox6.isChecked() ? "1" : "0";
            dE.is_travelling_sunday = checkBox7.isChecked() ? "1" : "0";
            if (personalRadio.isChecked()) {
                dE.travel_type = "0";
            } else {
                dE.travel_type = "1";
            }

            if (isEdit) {
                dailyEngagementModels.set(editPosition, dE);
            } else {
                dailyEngagementModels.add(dE);
            }

            if (adapterDailyGHGChallenge == null) {
                adapterDailyGHGChallenge = new AdapterDailyGHGChallenge(this, dailyEngagementModels, false);
                adapterDailyGHGChallenge.isOnBoarding = true;
                adapterDailyGHGChallenge.isOnBoardingEdit = editResponse;
                recyclerView.setLayoutManager(new LinearLayoutManager(this));
                recyclerView.setAdapter(adapterDailyGHGChallenge);
            } else {
                adapterDailyGHGChallenge.notifyDataSetChanged();
            }

            reset();

            dialog.dismiss();
        });

        dialog.getWindow().setLayout(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
        dialog.show();
    }

    private void reset(){
        carType = "";
        modeOfTransportation = "";
        number = 0;
        weekdaysSelected = false;
        isPersonalRadio = true;
        isWorkRadio = false;
        radio1 = false;
        radio2 = false;
        radio3 = false;
        radio4 = false;
        radio5 = false;
        radio6 = false;
        radio7 = false;
        kms = "";
    }

   /* public void showDialog2(Context context, boolean isEdit, AverageEngagementModel averageEngagementModel, DailyEngagementModel dailyEngagementModel) {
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
        TextView titleText2 = dialog.findViewById(R.id.titleText2);
        RelativeLayout daysRelativeLayout = dialog.findViewById(R.id.daysRelativeLayout);
        titleText2.setVisibility(View.GONE);
        daysRelativeLayout.setVisibility(View.GONE);

        RelativeLayout carPoolExtraLayout = dialog.findViewById(R.id.carPoolExtraLayout);
        SegmentedButtonGroup tabsView1 = dialog.findViewById(R.id.tabsView1);
        SegmentedButtonGroup tabsView = dialog.findViewById(R.id.tabsView);

        kmsEditText.setHint("Estimate your average daily personal commute in kms.");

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
            addButton.setText(getResources().getString(R.string.update));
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


            if (isEdit) {
                averageEngagementModels.set(editPosition, averageEngagementModel);
            } else {
                averageEngagementModels.set(averageEngagementModels.size()-1, averageEngagementModel);
            }


            if (isEdit) {
                dailyEngagementModels.set(editPosition, dailyEngagementModel);
            } else {
                dailyEngagementModels.set(dailyEngagementModels.size()-1, dailyEngagementModel);
            }

            if (adapterDailyGHGChallenge == null) {
                adapterDailyGHGChallenge = new AdapterDailyGHGChallenge(this, dailyEngagementModels, false);
                adapterDailyGHGChallenge.isOnBoarding = true;
                adapterDailyGHGChallenge.isOnBoardingEdit = editResponse;
                recyclerView.setLayoutManager(new LinearLayoutManager(this));
                recyclerView.setAdapter(adapterDailyGHGChallenge);
            } else {
                adapterDailyGHGChallenge.notifyDataSetChanged();
            }
        });

        dialog.getWindow().setLayout(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
        dialog.show();
    }*/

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
            myCarText.setTextColor(getResources().getColor(R.color.appColor));
            if (Commons.isLutaDemoEnable()) {
                if (LutaPreferences.getInstance().hasCustomAppColor()) {
                    int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                    GradientDrawable background = (GradientDrawable) myCarView.getBackground();
                    background.setStroke(2, backgroundColor);
                    myCarText.setTextColor(backgroundColor);
                }
            }
        } else if (i == 2) {
            publicTransportView.setBackgroundResource(R.drawable.unselected_button);
            publicTransportText.setTextColor(getResources().getColor(R.color.appColor));
            if (Commons.isLutaDemoEnable()) {
                if (LutaPreferences.getInstance().hasCustomAppColor()) {
                    int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                    GradientDrawable background = (GradientDrawable) publicTransportView.getBackground();
                    background.setStroke(2, backgroundColor);
                    publicTransportText.setTextColor(backgroundColor);
                }
            }
        } else if (i == 3) {
            carPoolView.setBackgroundResource(R.drawable.unselected_button);
            carPoolText.setTextColor(getResources().getColor(R.color.appColor));
            if (Commons.isLutaDemoEnable()) {
                if (LutaPreferences.getInstance().hasCustomAppColor()) {
                    int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                    GradientDrawable background = (GradientDrawable) carPoolView.getBackground();
                    background.setStroke(2, backgroundColor);
                    carPoolText.setTextColor(backgroundColor);
                }
            }
        } else if (i == 4) {
            motorBikeView.setBackgroundResource(R.drawable.unselected_button);
            motorBikeText.setTextColor(getResources().getColor(R.color.appColor));
            if (Commons.isLutaDemoEnable()) {
                if (LutaPreferences.getInstance().hasCustomAppColor()) {
                    int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                    GradientDrawable background = (GradientDrawable) motorBikeView.getBackground();
                    background.setStroke(2, backgroundColor);
                    motorBikeText.setTextColor(backgroundColor);
                }
            }
        } else if (i == 5) {
            bikeView.setBackgroundResource(R.drawable.unselected_button);
            bikeText.setTextColor(getResources().getColor(R.color.appColor));
            if (Commons.isLutaDemoEnable()) {
                if (LutaPreferences.getInstance().hasCustomAppColor()) {
                    int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                    GradientDrawable background = (GradientDrawable) bikeView.getBackground();
                    background.setStroke(2, backgroundColor);
                    bikeText.setTextColor(backgroundColor);
                }
            }
        } else if (i == 6) {
            walkView.setBackgroundResource(R.drawable.unselected_button);
            walkText.setTextColor(getResources().getColor(R.color.appColor));
            if (Commons.isLutaDemoEnable()) {
                if (LutaPreferences.getInstance().hasCustomAppColor()) {
                    int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                    GradientDrawable background = (GradientDrawable) walkView.getBackground();
                    background.setStroke(2, backgroundColor);
                    walkText.setTextColor(backgroundColor);
                }
            }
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
        builder.setMessage(getResources().getString(R.string.add_another_mode)).setCancelable(false).setPositiveButton(getResources().getString(R.string.str_yes), (dialog, id) -> {
            dialog.dismiss();
            reset();
            showDialog(this, false, "");
        }).setNegativeButton(getResources().getString(R.string.str_no), (dialog, id) -> {
            dialog.dismiss();
            if (averageEngagementModels.size() == 0) {
                showSnackbar(this, getString(R.string.str_please_enter_atleast_one), false);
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
        showDialogforOptions(this);
        /*AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("Data Source: My Car - Natural Resources Canada\n\nDisclaimer: For Public Transport and Motorcycles, Luta's research included a combination of data sources. If you are interested in knowing more, please contact us at: help@lutaapp.com.");
        AlertDialog alert = builder.create();
        alert.show();*/
    }

    @Override
    public void editLocal(int position) {
        reset();
        this.editPosition = position;
        showDialog(this, true, "");
    }

    @Override
    public void onBackPressed() {
        if (editResponse){
            super.onBackPressed();
        }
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


    public void showDialogforOptions(Activity activity) {
        final Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.popup_options_response);

        TextView option1 = dialog.findViewById(R.id.option1);
        TextView option2 = dialog.findViewById(R.id.option2);
        ImageView cancelImageView = dialog.findViewById(R.id.cancelImageView);
        View viewLine = dialog.findViewById(R.id.viewLine);
        View viewLine2 = dialog.findViewById(R.id.viewLine2);

        option1.setText(getString(R.string.str_data_source_my_car_natural_resources_canada_disclaimer_for_public_transport_and_motorcycles_luta_s_research_included_a_combination_of_data_sources_if_you_are_interested_in_knowing_more_please_contact_us_at_help_lutaapp_com));

        option2.setVisibility(View.GONE);
        viewLine.setVisibility(View.GONE);
        viewLine2.setVisibility(View.GONE);

        cancelImageView.setOnClickListener(view -> dialog.dismiss());

        dialog.getWindow().setLayout(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
        dialog.show();
    }

    public void showDialogForModeSelect(Context context, boolean isEdit, DailyEngagementModel dailyEngagementModel) {
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        if (userId == 0) {
            showSnackbar(this, getString(R.string.str_please_login_first), false);
            return;
        }
        final Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.popup_add_data_mode);

        TextView addButton = dialog.findViewById(R.id.addButton);
        ImageView cancelIcon = dialog.findViewById(R.id.cancelIcon);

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

        cancelIcon.setOnClickListener(view -> dialog.cancel());
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                addButton.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
            }
        }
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

        carPoolView.setOnClickListener(view -> {
            setPopupBoxBackground(3);
            if (carPoolExtraLayout.getVisibility() != View.VISIBLE) {
                carPoolExtraLayout.setVisibility(View.VISIBLE);
            }
            modeOfTransportation = "2";
        });

        if (isEdit) {
            modeOfTransportation = dailyEngagementModel.mode_of_transportation;
            addButton.setText(getResources().getString(R.string.update));
            setPopupBoxBackground(Integer.parseInt(dailyEngagementModel.mode_of_transportation) + 1);
        }

        addButton.setOnClickListener(view -> {

            if (modeOfTransportation.equalsIgnoreCase("2")) {
                if (tabsView.getPosition() == 3){
                    showSnackbar(this, getString(R.string.str_please_select_your_vehicle_type), false);
                    return;
                }

                if (tabsView1.getPosition() == 3){
                    showSnackbar(this, getString(R.string.str_please_select_number_of_people), false);
                    return;
                }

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

            showDialog(context, isEdit, modeOfTransportation);
        });

        dialog.getWindow().setLayout(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
        dialog.show();
    }
}