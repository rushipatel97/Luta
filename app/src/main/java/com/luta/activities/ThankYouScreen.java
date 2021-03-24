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
            String s = "Thanks!! Your request has been successfully placed. Someone will be in touch with you shortly.";
            String s2 = "Don't forget to claim your GHG coins after you complete your purchase from our partner who will be in touch with you.";
            thanksTextView.setText(s);
            text.setText(s2);
        } else if (isFromRedemption) {
            String s = "Thank You!! Redemption Request Placed.";
            String s2 = "Your Air Miles will be credited to your account within 5-7 days.";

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