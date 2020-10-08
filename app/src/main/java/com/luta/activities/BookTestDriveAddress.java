package com.luta.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.luta.R;
import com.luta.utils.Commons;

import static com.luta.R.layout.activity_book_test_drive_address;

public class BookTestDriveAddress extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(activity_book_test_drive_address);

        setId();
    }

    private void setId() {
        TextView nextButton = findViewById(R.id.nextButton);
        EditText postalEditText = findViewById(R.id.postalEditText);
        EditText carMakeEditText = findViewById(R.id.carMakeEditText);
        EditText carModelEditText = findViewById(R.id.carModelEditText);

        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String postalCodeString = postalEditText.getText().toString().trim();
                String carMakeString = carMakeEditText.getText().toString().trim();
                String carModelString = carModelEditText.getText().toString().trim();

                if (postalCodeString.equalsIgnoreCase("")) {
                    Commons.showSnackbar(BookTestDriveAddress.this, "Please Enter Postal Code", false);
                    return;
                }
                if (carMakeString.equalsIgnoreCase("")) {
                    Commons.showSnackbar(BookTestDriveAddress.this, "Please Enter Car Make", false);
                    return;
                }
                if (carModelString.equalsIgnoreCase("")) {
                    Commons.showSnackbar(BookTestDriveAddress.this, "Please Enter Car Model", false);
                    return;
                }
                Intent intent = new Intent(BookTestDriveAddress.this, BookTestDrive.class);
                startActivity(intent);
            }
        });
    }
}