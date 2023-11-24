package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.isFromCanada;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.luta.trees.utils.NDSpinner;

import java.util.ArrayList;

public class UserInformationScreen extends BaseActivity implements ResponseInterface {

    private boolean isFirst = true;
    private boolean ageBool = true;
    private boolean genderBool = true;
    private UserModel userModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_information);

        ArrayList<String> provinces = new ArrayList<>();
        provinces.add("Alberta");
        provinces.add("British Columbia");
        provinces.add("Manitoba");
        provinces.add("New Brunswick");
        provinces.add("Newfoundland and Labrador");
        provinces.add("Northwest Territories");
        provinces.add("Nova Scotia");
        provinces.add("Nunavut");
        provinces.add("Ontario");
        provinces.add("Prince Edward Island");
        provinces.add("Quebec");
        provinces.add("Saskatchewan");
        provinces.add("Yukon");
        provinces.add("I don’t live in Canada");
        /*provinces.add("Prefer not to disclose");*/

        ArrayList<String> age = new ArrayList<>();
        age.add("Under 18");
        age.add("18-24");
        age.add("25-34");
        age.add("35-44");
        age.add("45-54");
        age.add("55-64");
        age.add("65+");
        age.add("Prefer not to disclose");

        ArrayList<String> gender = new ArrayList<>();
        gender.add("Female");
        gender.add("Male");
        gender.add("Other");
        gender.add("Prefer not to disclose");

        EditText provinceEditText = findViewById(R.id.provinceEditText);
        EditText ageEditText = findViewById(R.id.ageEditText);
        EditText identifyEditText = findViewById(R.id.identifyEditText);
        NDSpinner provinceSpinner = findViewById(R.id.provinceSpinner);
        NDSpinner ageSpinner = findViewById(R.id.ageSpinner);
        NDSpinner identifySpinner = findViewById(R.id.identifySpinner);

        TextView nextButton = findViewById(R.id.nextButton);
        TextView skipTextView = findViewById(R.id.skipTextView);
        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(v -> finish());
        provinceEditText.setOnClickListener(view -> provinceSpinner.performClick());

        skipTextView.setOnClickListener(view -> {
            Intent intent = new Intent(this, RBCHomeScreen.class);
            intent.putExtra("isFromSkipInterView", true);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, R.layout.activity_spinner, provinces);
        spinnerAdapter.setDropDownViewResource(R.layout.activity_spinner);
        provinceSpinner.setAdapter(spinnerAdapter);

        provinceSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (isFirst) {
                    isFirst = false;
                    return;
                }
                provinceEditText.setText(provinces.get(i));

                if (provinces.get(i).equalsIgnoreCase("I don’t live in Canada")) {
                    Commons.setBoolean(isFromCanada, false);
                    showDialogForInfo(UserInformationScreen.this);
                } else {
                    Commons.setBoolean(isFromCanada, true);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        ageEditText.setOnClickListener(view -> ageSpinner.performClick());

        ArrayAdapter<String> spinnerAdapter2 = new ArrayAdapter<>(this, R.layout.activity_spinner, age);
        spinnerAdapter2.setDropDownViewResource(R.layout.activity_spinner);
        ageSpinner.setAdapter(spinnerAdapter2);

        ageSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (ageBool) {
                    ageBool = false;
                    return;
                }
                ageEditText.setText(age.get(i));
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        identifyEditText.setOnClickListener(view -> identifySpinner.performClick());

        ArrayAdapter<String> spinnerAdapter3 = new ArrayAdapter<>(this, R.layout.activity_spinner, gender);
        spinnerAdapter3.setDropDownViewResource(R.layout.activity_spinner);
        identifySpinner.setAdapter(spinnerAdapter3);

        identifySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (genderBool) {
                    genderBool = false;
                    return;
                }
                identifyEditText.setText(gender.get(i));
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        nextButton.setOnClickListener(view -> {

            String provinceStr = provinceEditText.getText().toString().trim();
            String ageStr = ageEditText.getText().toString().trim();
            String identityStr = identifyEditText.getText().toString().trim();

            if (provinceStr.equalsIgnoreCase("")) {
                showMessage("Please select province");
                return;
            }

            if (ageStr.equalsIgnoreCase("")) {
                showMessage("Please select age");
                return;
            }

            if (identityStr.equalsIgnoreCase("")) {
                showMessage("Please select identity");
                return;
            }

            userModel.province_territory_livein = provinceStr;
            userModel.your_age = ageStr;
            userModel.identify_as = identityStr;

            updateUser(this, userModel, Commons.updateUser);
        });

        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        getUserDetailsById(this, userId, "getProfile");
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getProfile")) {
            userModel = UserModel.getUserModel(jsonElement);
        } else if (apiTag.equalsIgnoreCase(Commons.updateUser)) {
            LutaPreferences.getInstance().getEditor().putBoolean(Commons.userInfoAdded, true).apply();

           /* Intent intent = new Intent(UserInformationScreen.this, FurnaceControlV1.class);
            //intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);*/
            Intent intent = new Intent(this, RBCHomeScreen.class);
            if (getIntent().getExtras() != null && getIntent().getExtras().containsKey("notification_id")) {
                intent = getHomeIntent(intent);
            } else if (getIntent().getExtras() != null && getIntent().getStringExtra("notification_id") != null) {
                intent = getHomeIntent(intent);
            }
            startActivity(intent);
            finish();
        }
    }
    private Intent getHomeIntent(Intent home) {
        home.putExtra("fromNotification", true);
        home.putExtra("notification_id", getIntent().getExtras().get("notification_id").toString());
        if (getIntent().getExtras().get("alert_id") != null) {
            home.putExtra("alert_id", getIntent().getExtras().get("alert_id").toString());
        }
        home.putExtra("notifyType", isQuestion());
        if (getIntent().getExtras() != null && (getIntent().hasExtra("notification_type"))) {
            String nType = getIntent().getExtras().getString("notification_type");
            if (nType != null) {
                home.putExtra("type", nType);
            } else {
                home.putExtra("type", "");
            }
        } else {
            home.putExtra("type", "");
        }
        home.putExtra("followUser", isFollowUser());
        return home;
    }
    private boolean isQuestion() {
        if (getIntent().getExtras() != null && (getIntent().hasExtra("notification_type"))) {
            String nType = getIntent().getExtras().getString("notification_type");
            if (nType != null) {
                return nType.equalsIgnoreCase("9") || nType.equalsIgnoreCase("10") || nType.equalsIgnoreCase("11") || nType.equalsIgnoreCase("12") || nType.equalsIgnoreCase("13") || nType.equalsIgnoreCase("17") || nType.equalsIgnoreCase("18") || nType.equalsIgnoreCase("19") || nType.equalsIgnoreCase("20") || nType.equalsIgnoreCase("21")
                        || nType.equalsIgnoreCase("26") || nType.equalsIgnoreCase("27") || nType.equalsIgnoreCase("28");
            }
        } else if (getIntent().getExtras().containsKey("notifyType")) {
            return getIntent().getBooleanExtra("notifyType", false);
        }
        return false;
    }

    private boolean isFollowUser() {
        if (getIntent().getExtras() != null && (getIntent().hasExtra("notification_type"))) {
            String nType = getIntent().getExtras().getString("notification_type");
            if (nType != null) {
                return nType.equalsIgnoreCase("13");
            }
        }
        return false;
    }

    public void showDialogForInfo(Activity activity) {
        final Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.popup_info_province);

        ImageView cancelImageView = dialog.findViewById(R.id.cancelImageView);

        cancelImageView.setOnClickListener(view -> {
            dialog.dismiss();
        });

        dialog.getWindow().setLayout(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
        dialog.show();
    }
}