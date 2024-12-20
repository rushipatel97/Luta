package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.inhomeConsultation;
import static com.luta.trees.utils.Commons.isFromCanada;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.InHomeConsultationModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.luta.trees.utils.NDSpinner;

import java.util.ArrayList;

public class HomeConsultationEcoShiftActivity extends BaseActivity implements ResponseInterface {
    private TextView selectProvinceEditText;
    private NDSpinner provinceSpinner;
    private EditText nameEdtText;
    private EditText addressLineOneEditText;
    private EditText cityEditText;
    private EditText postalCodeEditText;
    private EditText phoneNumEditText;
    private EditText emailEditText;
    private EditText messageEditText;
    private TextView submitButton;
    private TextView consultationTypeText, selectConsultationTypeEditText;
    private NDSpinner consultationTypeSpinner;
    private ImageView consultationTypeArrowImage;

    private UserModel userModel;
    private int fromWhichScreen = -1;
    private int selectedConsultationType = -1;

    // 0 -> Heat&cool, 1 -> solar, 2 -> EV

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_consultation_eco_shift);
        init();
        openHomeConsultationDialog();
    }

    private void openHomeConsultationDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(getString(R.string.home_consultation_dialog))
                .setCancelable(false)
                .setPositiveButton(getResources().getString(R.string.proceed), (dialog, id) -> {
                    dialog.dismiss();

                })
                .setNegativeButton(getResources().getString(R.string.cancel), (dialog, id) -> {
                    dialog.dismiss();
                    finish();
                });
        AlertDialog alert = builder.create();
        alert.show();
    }

    private void init() {
        selectProvinceEditText = findViewById(R.id.selectProvinceEditText);
        provinceSpinner = findViewById(R.id.provinceSpinner);
        nameEdtText = findViewById(R.id.nameEdtText);
        addressLineOneEditText = findViewById(R.id.addressLineOneEditText);
        cityEditText = findViewById(R.id.cityEditText);
        postalCodeEditText = findViewById(R.id.postalCodeEditText);
        phoneNumEditText = findViewById(R.id.phoneNumEditText);
        emailEditText = findViewById(R.id.emailEditText);
        messageEditText = findViewById(R.id.messageEditText);
        submitButton = findViewById(R.id.submitButton);
        consultationTypeText = findViewById(R.id.consultationTypeText);
        consultationTypeSpinner = findViewById(R.id.consultationTypeSpinner);
        selectConsultationTypeEditText = findViewById(R.id.selectConsultationTypeEditText);
        consultationTypeArrowImage = findViewById(R.id.consultationTypeArrowImage);
        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(v -> finish());

        userModel = getIntent().getParcelableExtra("userModel");
        fromWhichScreen = getIntent().getIntExtra("fromWhichScreen", -1);

        ArrayList<String> provinces = new ArrayList<>();
        provinces.add(getString(R.string.str_alberta));
        provinces.add(getString(R.string.str_british_columbia));
        provinces.add(getString(R.string.str_manitoba));
        provinces.add(getString(R.string.str_new_brunswick));
        provinces.add(getString(R.string.str_newfoundland_and_labrador));
        provinces.add(getString(R.string.str_northwest_territories));
        provinces.add(getString(R.string.str_nova_scotia));
        provinces.add(getString(R.string.str_nunavut));
        provinces.add(getString(R.string.str_ontario));
        provinces.add(getString(R.string.str_prince_edward_island));
        provinces.add(getString(R.string.str_quebec));
        provinces.add(getString(R.string.str_saskatchewan));
        provinces.add(getString(R.string.str_yukon));
        provinces.add(getString(R.string.str_i_don_t_live_in_canada));

        ArrayList<String> consultationTypeList = new ArrayList<>();
        consultationTypeList.add(getString(R.string.str_heating_and_cooling));
        consultationTypeList.add(getString(R.string.str_solar));
        consultationTypeList.add(getString(R.string.str_electric_vehicals2));

        if (fromWhichScreen == -1) {
            consultationTypeText.setVisibility(View.VISIBLE);
            consultationTypeSpinner.setVisibility(View.VISIBLE);
            selectConsultationTypeEditText.setVisibility(View.VISIBLE);
            consultationTypeArrowImage.setVisibility(View.VISIBLE);

            ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, R.layout.activity_spinner, consultationTypeList);
            spinnerAdapter.setDropDownViewResource(R.layout.activity_spinner);
            consultationTypeSpinner.setAdapter(spinnerAdapter);
            consultationTypeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                boolean isFirstSelection = true;

                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                    if (isFirstSelection) {
                        isFirstSelection = false;
                    } else {
                        selectConsultationTypeEditText.setText(consultationTypeList.get(i));
                        selectedConsultationType = i;
                    }

                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });
        }

        selectProvinceEditText.setOnClickListener(view -> provinceSpinner.performClick());

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, R.layout.activity_spinner, provinces);
        spinnerAdapter.setDropDownViewResource(R.layout.activity_spinner);
        provinceSpinner.setAdapter(spinnerAdapter);
        provinceSpinner.setSelection(8);

        provinceSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {

                selectProvinceEditText.setText(provinces.get(i));

            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        if (userModel.full_name != null) {
            nameEdtText.setText(userModel.full_name);
        }
        /*if (userModel.city != null && !userModel.city.equals("0")) {
            cityEditText.setText(userModel.city);
        }*/

        cityEditText.setText(getResources().getString(R.string.str_oakville));

       /* if (userModel.province != null) {
            selectProvinceEditText.setText(userModel.province);
        }*/

        if (userModel.email_address != null) {
            emailEditText.setText(userModel.email_address);
        }

        if (userModel.postalcode != null && !userModel.postalcode.equals("0")) {
            postalCodeEditText.setText(userModel.postalcode);
        }
        submitButton.setOnClickListener(v -> {
            String nameString = nameEdtText.getText().toString().trim();
            String addressLineOneString = addressLineOneEditText.getText().toString().trim();
            String cityString = cityEditText.getText().toString().trim();
            String provinceString = selectProvinceEditText.getText().toString().trim();
            String postalCodeString = postalCodeEditText.getText().toString().trim();
            String phoneNumString = phoneNumEditText.getText().toString().trim();
            String emailString = emailEditText.getText().toString().trim();
            String messageString = messageEditText.getText().toString().trim();

            if (nameString.equalsIgnoreCase("")) {
                Commons.showSnackbar(this, getString(R.string.enter_name_string), false);
                return;
            }

            if (phoneNumString.equalsIgnoreCase("")) {
                Commons.showSnackbar(this, getString(R.string.enter_ph_num), false);
                return;
            }

            if (emailString.equalsIgnoreCase("")) {
                Commons.showSnackbar(this, getString(R.string.enter_email), false);
                return;
            }

            if (provinceString.equalsIgnoreCase("")) {
                Commons.showSnackbar(this, getString(R.string.province_t), false);
                return;
            }

            if (cityString.equalsIgnoreCase("")) {
                Commons.showSnackbar(this, getString(R.string.city_t), false);
                return;
            }

            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);


            InHomeConsultationModel inHomeConsultationModel = new InHomeConsultationModel();
            inHomeConsultationModel.city = cityString;
            inHomeConsultationModel.name = nameString;
            inHomeConsultationModel.email = emailString;
            inHomeConsultationModel.address_line_1 = addressLineOneString;
            inHomeConsultationModel.province = provinceString;
            inHomeConsultationModel.postal_code = postalCodeString;
            inHomeConsultationModel.phone_number = phoneNumString;
            inHomeConsultationModel.message = messageString;
            inHomeConsultationModel.fk_user_id = userId;

            if (fromWhichScreen != -1) {
                inHomeConsultationModel.consultation_type = String.valueOf(fromWhichScreen);
            } else {
                if (selectedConsultationType == -1) {
                    Commons.showSnackbar(this, getString(R.string.str_select_option_consultation_type), false);
                    return;
                }
                inHomeConsultationModel.consultation_type = String.valueOf(selectedConsultationType);
            }

            addInHomeConsultation(this, inHomeConsultationModel, inhomeConsultation);
        });
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(inhomeConsultation)) {
            Intent intent = new Intent(HomeConsultationEcoShiftActivity.this, ThankYouScreen.class);
            intent.putExtra("isFromHomeBooking", true);
            startActivity(intent);
            finish();
        }
    }
}