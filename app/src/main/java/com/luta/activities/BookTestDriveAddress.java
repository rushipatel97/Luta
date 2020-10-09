package com.luta.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.luta.R;
import com.luta.models.AutoMobileAuditModel;
import com.luta.utils.Commons;

import static com.luta.R.layout.activity_book_test_drive_address;

public class BookTestDriveAddress extends AppCompatActivity {

    private String carMake;
    private String carModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(activity_book_test_drive_address);

        AutoMobileAuditModel automobileAudit = getIntent().getParcelableExtra("automobileAudit");

        if (automobileAudit != null) {
            carMake = automobileAudit.vincentricCarModel.car_make;
            carModel = automobileAudit.vincentricCarModel.car_model;
        }

        setId();
    }

    private void setId() {
        TextView nextButton = findViewById(R.id.nextButton);
        EditText postalEditText = findViewById(R.id.postalEditText);
        ImageView backIcon = findViewById(R.id.backIcon);

        backIcon.setOnClickListener(view -> finish());

        nextButton.setOnClickListener(view -> {
            String postalCodeString = postalEditText.getText().toString().trim();

            if (postalCodeString.equalsIgnoreCase("")) {
                Commons.showSnackbar(BookTestDriveAddress.this, "Please Enter Postal Code", false);
                return;
            }

            Intent intent = new Intent(BookTestDriveAddress.this, BookTestDrive.class);
            intent.putExtra("postalCodeString", postalCodeString);
            intent.putExtra("carMake", carMake);
            intent.putExtra("carModel", carModel);
            startActivity(intent);
        });
    }
}