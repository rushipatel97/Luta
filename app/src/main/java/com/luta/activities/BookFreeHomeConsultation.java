package com.luta.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.luta.R;
import com.luta.utils.Commons;

public class BookFreeHomeConsultation extends AppCompatActivity {
    private ImageView morningButton, afternoonButton, eveningButton, anytimeButton, phoneButton, emailButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_free_home_consultation);
        setIds();
    }

    private void setIds() {
        morningButton = findViewById(R.id.morningButton);
        afternoonButton = findViewById(R.id.afternoonButton);
        eveningButton = findViewById(R.id.eveningButton);
        anytimeButton = findViewById(R.id.anytimeButton);
        phoneButton = findViewById(R.id.phoneButton);
        emailButton = findViewById(R.id.emailButton);
        TextView submitButton = findViewById(R.id.submitButton);
        EditText nameEdtText = findViewById(R.id.nameEdtText);
        EditText addressLineOneEditText = findViewById(R.id.addressLineOneEditText);
        EditText addressLineTwoEditText = findViewById(R.id.addressLineTwoEditText);
        EditText cityEditText = findViewById(R.id.cityEditText);
        EditText provinceEditText = findViewById(R.id.provinceEditText);
        EditText postalCodeEditText = findViewById(R.id.postalCodeEditText);
        EditText phoneNumEditText = findViewById(R.id.phoneNumEditText);
        EditText emailEditText = findViewById(R.id.emailEditText);

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nameString = nameEdtText.getText().toString().trim();
                String addressLineOneString = addressLineOneEditText.getText().toString().trim();
                String addressLineTwoString = addressLineTwoEditText.getText().toString().trim();
                String cityString = cityEditText.getText().toString().trim();
                String provinceString = provinceEditText.getText().toString().trim();
                String postalCodeString = postalCodeEditText.getText().toString().trim();
                String phoneNumString = phoneNumEditText.getText().toString().trim();
                String emailString = emailEditText.getText().toString().trim();

                if (nameString.equalsIgnoreCase("")) {
                    Commons.showSnackbar(BookFreeHomeConsultation.this, "Please Enter Name", false);
                    return;
                }
                if (addressLineOneString.equalsIgnoreCase("")) {
                    Commons.showSnackbar(BookFreeHomeConsultation.this, "Please Enter Address", false);
                    return;
                }
                if (addressLineTwoString.equalsIgnoreCase("")) {
                    Commons.showSnackbar(BookFreeHomeConsultation.this, "Please Enter Address", false);
                    return;
                }
                if (cityString.equalsIgnoreCase("")) {
                    Commons.showSnackbar(BookFreeHomeConsultation.this, "Please Enter City", false);
                    return;
                }
                if (provinceString.equalsIgnoreCase("")) {
                    Commons.showSnackbar(BookFreeHomeConsultation.this, "Please Enter Province", false);
                    return;
                }
                if (postalCodeString.equalsIgnoreCase("")) {
                    Commons.showSnackbar(BookFreeHomeConsultation.this, "Please Enter Postal Code", false);
                    return;
                }
                if (phoneNumString.equalsIgnoreCase("")) {
                    Commons.showSnackbar(BookFreeHomeConsultation.this, "Please Enter Phone Number", false);
                    return;
                }
                if (emailString.equalsIgnoreCase("")) {
                    Commons.showSnackbar(BookFreeHomeConsultation.this, "Please Enter Email", false);
                    return;
                }
            }
        });

        morningButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setRadioButtons(0);
            }
        });

        afternoonButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setRadioButtons(1);
            }
        });

        eveningButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setRadioButtons(2);
            }
        });

        anytimeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setRadioButtons(3);
            }
        });

        phoneButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setPhoneEmailButton(0);
            }
        });

        emailButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setPhoneEmailButton(1);
            }
        });
    }

    private void setRadioButtons(int i) {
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

    private void setPhoneEmailButton(int j) {
        phoneButton.setImageResource(R.drawable.unselected_radio_button);
        emailButton.setImageResource(R.drawable.unselected_radio_button);

        if (j == 0) {
            morningButton.setImageResource(R.drawable.selected_radio_button);
        } else if (j == 1) {
            afternoonButton.setImageResource(R.drawable.selected_radio_button);
        }
    }
}