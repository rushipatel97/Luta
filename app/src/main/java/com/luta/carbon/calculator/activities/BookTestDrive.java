package com.luta.carbon.calculator.activities;

import android.content.Intent;
import android.os.Bundle;
import android.telephony.PhoneNumberFormattingTextWatcher;
import android.text.InputFilter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.baseclass.BaseActivity;
import com.luta.carbon.calculator.interfaces.ResponseInterface;
import com.luta.carbon.calculator.models.TestDriveModel;
import com.luta.carbon.calculator.utils.Commons;
import com.luta.carbon.calculator.utils.LutaPreferences;

import static com.luta.carbon.calculator.activities.BookFreeHomeConsultation.filters;
import static com.luta.carbon.calculator.utils.Commons.bookTestDrive;

public class BookTestDrive extends BaseActivity implements ResponseInterface {

    private ImageView morningButton, afternoonButton, eveningButton, anytimeButton;
    private int bestTime = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_test_drive);

        setIds();
    }

    private void setIds() {
        TextView submitButton = findViewById(R.id.submitButton);
        morningButton = findViewById(R.id.morningButton);
        afternoonButton = findViewById(R.id.afternoonButton);
        eveningButton = findViewById(R.id.eveningButton);
        anytimeButton = findViewById(R.id.anytimeButton);
        EditText nameEditText = findViewById(R.id.nameEditText);
        EditText emailEditText = findViewById(R.id.emailEditText);
        EditText phNumEditText = findViewById(R.id.phNumEditText);
        EditText cityEditText = findViewById(R.id.cityEditText);
        EditText provinceEditText = findViewById(R.id.provinceEditText);
        EditText postalCodeEditText = findViewById(R.id.postalCodeEditText);
        EditText carModelEditText = findViewById(R.id.carModelEditText);
        EditText carMakeEditText = findViewById(R.id.carMakeEditText);

        ImageView backIcon = findViewById(R.id.backIcon);

        backIcon.setOnClickListener(view -> finish());

        postalCodeEditText.setText(getIntent().getStringExtra("postalCodeString"));
        nameEditText.setText(LutaPreferences.getInstance().getPref().getString(Commons.fullName, ""));
        emailEditText.setText(LutaPreferences.getInstance().getPref().getString(Commons.email, ""));
        carMakeEditText.setText(getIntent().getStringExtra("carMake"));
        carModelEditText.setText(getIntent().getStringExtra("carModel"));
        provinceEditText.setText(getIntent().getStringExtra("state"));

        // PhoneNumberUtils.formatNumber(phNumEditText.getText().toString(), "1");
        phNumEditText.addTextChangedListener(new PhoneNumberFormattingTextWatcher("CA"));
        phNumEditText.setFilters(new InputFilter[]{filters, new InputFilter.LengthFilter(14)});

        submitButton.setOnClickListener(view -> {
            String nameString = nameEditText.getText().toString().trim();
            String emailString = emailEditText.getText().toString().trim();
            String phNumString = phNumEditText.getText().toString().trim();
            String cityString = cityEditText.getText().toString().trim();
            String provinceString = provinceEditText.getText().toString().trim();
            String postalCodeString = postalCodeEditText.getText().toString().trim();
            String carModelString = carModelEditText.getText().toString().trim();
            String carMakeString = carMakeEditText.getText().toString().trim();

            if (nameString.equalsIgnoreCase("")) {
                Commons.showSnackbar(BookTestDrive.this, getString(R.string.enter_name_text), false);
                return;
            }
            if (emailString.equalsIgnoreCase("")) {
                Commons.showSnackbar(BookTestDrive.this, getString(R.string.email_t), false);
                return;
            }
            if (phNumString.equalsIgnoreCase("")) {
                Commons.showSnackbar(BookTestDrive.this, getString(R.string.phone_t), false);
                return;
            }
            if (cityString.equalsIgnoreCase("")) {
                Commons.showSnackbar(BookTestDrive.this, getString(R.string.city_t), false);
                return;
            }
            if (provinceString.equalsIgnoreCase("")) {
                Commons.showSnackbar(BookTestDrive.this, getString(R.string.province_t), false);
                return;
            }
            if (postalCodeString.equalsIgnoreCase("")) {
                Commons.showSnackbar(BookTestDrive.this, getString(R.string.postal_t), false);
                return;
            }
            if (carMakeString.equalsIgnoreCase("")) {
                Commons.showSnackbar(BookTestDrive.this, getString(R.string.car_t), false);
                return;
            }
            if (carModelString.equalsIgnoreCase("")) {
                Commons.showSnackbar(BookTestDrive.this, getString(R.string.car_model_t), false);
                return;
            }

            TestDriveModel bookTestDrive = new TestDriveModel();
            bookTestDrive.best_time_to_contact = String.valueOf(bestTime);
            bookTestDrive.name = nameString;
            bookTestDrive.email = emailString;
            bookTestDrive.phone_number = phNumString;
            bookTestDrive.city = cityString;
            bookTestDrive.province = provinceString;
            bookTestDrive.postal_code = postalCodeString;
            bookTestDrive.test_drive_brand = carMakeString;
            bookTestDrive.test_drive_model = carModelString;
            bookTestDrive.like_to_be_contacted = "0";

            addTestDrivebooking(this, bookTestDrive, Commons.bookTestDrive);
        });

        morningButton.setOnClickListener(view -> setRadioButtons(0));

        afternoonButton.setOnClickListener(view -> setRadioButtons(1));

        eveningButton.setOnClickListener(view -> setRadioButtons(2));

        anytimeButton.setOnClickListener(view -> setRadioButtons(3));
    }

    private void setRadioButtons(int i) {
        bestTime = i;
        morningButton.setImageResource(R.drawable.unselected_radio_button);
        afternoonButton.setImageResource(R.drawable.unselected_radio_button);
        eveningButton.setImageResource(R.drawable.unselected_radio_button);
        anytimeButton.setImageResource(R.drawable.unselected_radio_button);

        if (i == 0) {
            morningButton.setImageResource(R.drawable.selected_radio_button);
        } else if (i == 1) {
            afternoonButton.setImageResource(R.drawable.selected_radio_button);
        } else if (i == 2) {
            eveningButton.setImageResource(R.drawable.selected_radio_button);
        } else if (i == 3) {
            anytimeButton.setImageResource(R.drawable.selected_radio_button);
        }

    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(bookTestDrive)){
            Intent intent = new Intent(BookTestDrive.this, ThankYouScreen.class);
            intent.putExtra("isFromBooking", true);
            startActivity(intent);
            finish();
        }
    }
}