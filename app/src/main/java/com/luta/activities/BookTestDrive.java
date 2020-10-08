package com.luta.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.luta.R;
import com.luta.utils.Commons;

public class BookTestDrive extends AppCompatActivity {
    private ImageView morningButton, afternoonButton, eveningButton, anytimeButton;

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

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nameString = nameEditText.getText().toString().trim();
                String emailString = emailEditText.getText().toString().trim();
                String phNumString = phNumEditText.getText().toString().trim();
                String cityString = cityEditText.getText().toString().trim();
                String provinceString = provinceEditText.getText().toString().trim();
                String postalCodeString = postalCodeEditText.getText().toString().trim();
                String carModelString = carModelEditText.getText().toString().trim();
                String carMakeString = carMakeEditText.getText().toString().trim();

                if (nameString.equalsIgnoreCase("")) {
                    Commons.showSnackbar(BookTestDrive.this, "Please Enter Name", false);
                    return;
                }
                if (emailString.equalsIgnoreCase("")) {
                    Commons.showSnackbar(BookTestDrive.this, "Please Enter Email Address", false);
                    return;
                }
                if (phNumString.equalsIgnoreCase("")) {
                    Commons.showSnackbar(BookTestDrive.this, "Please Enter Phone Number", false);
                    return;
                }
                if (cityString.equalsIgnoreCase("")) {
                    Commons.showSnackbar(BookTestDrive.this, "Please Enter City", false);
                    return;
                }
                if (provinceString.equalsIgnoreCase("")) {
                    Commons.showSnackbar(BookTestDrive.this, "Please Enter Province", false);
                    return;
                }
                if (postalCodeString.equalsIgnoreCase("")) {
                    Commons.showSnackbar(BookTestDrive.this, "Please Enter Postal Code", false);
                    return;
                }
                if (carMakeString.equalsIgnoreCase("")) {
                    Commons.showSnackbar(BookTestDrive.this, "Please Enter Car Make ", false);
                    return;
                }
                if (carModelString.equalsIgnoreCase("")) {
                    Commons.showSnackbar(BookTestDrive.this, "Please Enter Car Model", false);
                    return;
                }

                Intent intent = new Intent(BookTestDrive.this, ThankYouScreen.class);
                startActivity(intent);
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
}