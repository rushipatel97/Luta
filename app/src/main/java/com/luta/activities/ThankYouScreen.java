package com.luta.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.luta.R;

public class ThankYouScreen extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_thank_you_screen);

        TextView thanksTextView = findViewById(R.id.thanksTextView);
        TextView text = findViewById(R.id.text);
        TextView signUpButtonButton = findViewById(R.id.signUpButtonButton);

        boolean isFromBooking = getIntent().getBooleanExtra("isFromBooking", false);
        boolean isFromRedemption = getIntent().getBooleanExtra("isFromRedemption", false);
        boolean isRedeemTrees = getIntent().getBooleanExtra("isRedeemTrees", false);
        if (isFromBooking) {
            String s = getString(R.string.your_req_text);
            String s2 = getString(R.string.dont_forget_text);
            thanksTextView.setText(s);
            text.setText(s2);
        } else if (isFromRedemption) {
            String s = getString(R.string.req_palced);
            String s2 = getString(R.string.air_miles_text);

            if (isRedeemTrees) {
                int numberOfTrees = getIntent().getIntExtra("numberOfTrees", 0);
                s2 = "Your request to plant " + numberOfTrees + " trees has been submitted successfully. You will hear within 72 hours on your request by email.";
            }
            thanksTextView.setText(s);
            text.setText(s2);
        }

        signUpButtonButton.setOnClickListener(view -> onBackPressed());
    }

    @Override
    public void onBackPressed() {
        Intent intent = new Intent(this, BottomNavigation.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}