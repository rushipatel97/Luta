package com.luta.trees.activities;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.luta.trees.R;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

public class ThankYouScreen extends AppCompatActivity {

    private boolean isFromContest;
    private boolean isRedeemTrees;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_thank_you_screen);

        TextView thanksTextView = findViewById(R.id.thanksTextView);
        TextView text = findViewById(R.id.text);
        TextView signUpButtonButton = findViewById(R.id.signUpButtonButton);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                signUpButtonButton.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
                thanksTextView.setTextColor(backgroundColor);
            }
        }
        boolean isFromBooking = getIntent().getBooleanExtra("isFromBooking", false);
        boolean isFromRedemption = getIntent().getBooleanExtra("isFromRedemption", false);
        boolean isFromEcoChampRedemption = getIntent().getBooleanExtra("isFromEcoChampRedemption", false);
        isRedeemTrees = getIntent().getBooleanExtra("isRedeemTrees", false);
        isFromContest = getIntent().getBooleanExtra("isFromContest", false);

        if (isRedeemTrees) {
            setResult(RESULT_OK);
            String s = getString(R.string.req_palced_thankyou);
            int numberOfTrees = getIntent().getIntExtra("numberOfTrees", 0);
            String s2 = getString(R.string.your_request) + numberOfTrees + getString(R.string.processed);

            thanksTextView.setText(s);
            text.setText(s2);
        } else if (isFromBooking) {
            String s = getString(R.string.your_req_text);
            // String s2 = getString(R.string.dont_forget_text);
            String s2 = "";
            thanksTextView.setText(s);
            text.setText(s2);
        } else if (isFromRedemption) {
            String s = getString(R.string.req_palced);
            String s2 = getString(R.string.air_miles_text);

            if (isRedeemTrees) {
                int numberOfTrees = getIntent().getIntExtra("numberOfTrees", 0);
                s2 = getString(R.string.your_request) + numberOfTrees + getString(R.string.submitted_successfully);
            }
            thanksTextView.setText(s);
            text.setText(s2);
        } else if (isFromEcoChampRedemption) {
            String s = getString(R.string.req_palced);
            String s2 = getString(R.string.our_team_is_going_through_it_check_back_after_some_time_for_the_credited_rewards_points);

            thanksTextView.setText(s);
            text.setText(s2);
        } else if (isFromContest) {
            String s = getString(R.string.str_well_done_you_are_done_with_all_the_questions_for_now);
            String s2 = getString(R.string.str_come_back_later_to_check_out_more_questions);
            thanksTextView.setText(s);
            text.setText(s2);
        }

        signUpButtonButton.setOnClickListener(view -> onBackPressed());
    }

    @Override
    public void onBackPressed() {
        if (isFromContest) {
            super.onBackPressed();
        } else {
            Intent intent = new Intent(this, HomeScreen.class);
            if (isRedeemTrees) {
                int numberOfTrees = getIntent().getIntExtra("numberOfTrees", 0);
                intent.putExtra("isFromCarbonNeutralPayment", true);
                intent.putExtra("number_of_trees", String.valueOf(numberOfTrees));
            }
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        }
    }
}