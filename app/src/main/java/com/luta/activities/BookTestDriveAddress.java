package com.luta.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import com.luta.R;

import static com.luta.R.layout.activity_book_test_drive_address;

public class BookTestDriveAddress extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(activity_book_test_drive_address);

        setId();
    }

    private void setId(){
        TextView nextButton = findViewById(R.id.nextButton);
        EditText postalEditText = findViewById(R.id.postalEditText);
        EditText carMakeEditText = findViewById(R.id.carMakeEditText);
        EditText carModelEditText = findViewById(R.id.carModelEditText);

        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(BookTestDriveAddress.this,BookTestDrive.class);
                startActivity(intent);
            }
        });
    }
}