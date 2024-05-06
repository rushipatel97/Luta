package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.userId;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatButton;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.AddChallengesModel;
import com.luta.trees.models.ChallengesModel;
import com.luta.trees.utils.LutaPreferences;
import com.tylersuehr.socialtextview.SocialTextView;

import java.util.concurrent.TimeUnit;

public class ChallengesDetailsScreen extends BaseActivity implements ResponseInterface {
    private ImageView shareIv;
    private TextView challengesNameTv;
    private TextView startDateTextView;
    private TextView endDateTextView;
    private TextView noOfDaysTextView;
    private TextView incentivesTextView;
    private SocialTextView descriptionTextView;
    private TextView daysCountTextView;
    private AppCompatButton forfeitButton;
    private AppCompatButton joinButton;
    private ChallengesModel challengesModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_challenges_details_screen);
        init();
    }

    private void init() {
        ImageView backIcon = findViewById(R.id.backIcon);
        shareIv = findViewById(R.id.shareIv);
        challengesNameTv = findViewById(R.id.challengesNameTv);
        startDateTextView = findViewById(R.id.startDateTextView);
        endDateTextView = findViewById(R.id.endDateTextView);
        noOfDaysTextView = findViewById(R.id.noOfDaysTextView);
        incentivesTextView = findViewById(R.id.incentivesTextView);
        descriptionTextView = findViewById(R.id.descriptionTextView);
        daysCountTextView = findViewById(R.id.daysCountTextView);
        forfeitButton = findViewById(R.id.forfeitButton);
        AppCompatButton participantsButton = findViewById(R.id.participantsButton);
        joinButton = findViewById(R.id.joinButton);
        Gson gson = new Gson();
        challengesModel = gson.fromJson(getIntent().getStringExtra("challengesModel"), ChallengesModel.class);

        setUI();

        backIcon.setOnClickListener(v -> finish());

        shareIv.setOnClickListener(v -> createLinkForChallengesShare());

        forfeitButton.setOnClickListener(v -> showAlert());

        joinButton.setOnClickListener(v -> addChallengeApiCall());

        participantsButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, ParticipantsScreen.class);
            intent.putExtra("challengeId", challengesModel.id);
            startActivity(intent);
        });

    }

    private void addChallengeApiCall() {
        int fkUserId = LutaPreferences.getInstance().getPref().getInt(userId, 0);
        int userStatus = Integer.parseInt(challengesModel.status) + 1;
        AddChallengesModel addChallengesModel = new AddChallengesModel(challengesModel.id, fkUserId, String.valueOf(userStatus));
        addChallenges(this, addChallengesModel, "addChallenges");
    }

    private void setUI() {
        challengesNameTv.setText(challengesModel.challenge_name);
        startDateTextView.setText(challengesModel.start_date);
        endDateTextView.setText(challengesModel.end_Date);
        noOfDaysTextView.setText(challengesModel.number_of_days);
        incentivesTextView.setText(challengesModel.incentives);
        descriptionTextView.setText(challengesModel.challenge_description);
        descriptionTextView.setLinkText(challengesModel.challenge_description);

        descriptionTextView.setOnLinkClickListener((linkType, matchedText) -> {
            Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(matchedText));
            startActivity(browserIntent);
        });


        String message = getResources().getString(R.string.str_challenge_day, String.valueOf(challengesModel.currentChallengeDay));
        daysCountTextView.setText(message);

        if (challengesModel.status.equalsIgnoreCase("0")) {
            forfeitButton.setVisibility(View.GONE);
            daysCountTextView.setVisibility(View.GONE);
            long differenceInStartDays = getStartDateDifference();

            if (differenceInStartDays >= 1) {
                joinButton.setVisibility(View.VISIBLE);
            } else {
                joinButton.setVisibility(View.GONE);
            }
        } else if (challengesModel.status.equalsIgnoreCase("1")) {
            forfeitButton.setVisibility(View.VISIBLE);
            daysCountTextView.setVisibility(View.VISIBLE);
            joinButton.setVisibility(View.GONE);
            long differenceInEndDays = getEndDateDifference();

            if (differenceInEndDays >= 1) {
                forfeitButton.setVisibility(View.VISIBLE);
            } else {
                forfeitButton.setVisibility(View.GONE);
            }
        } else {
            forfeitButton.setVisibility(View.GONE);
            joinButton.setVisibility(View.GONE);
            daysCountTextView.setVisibility(View.GONE);
        }
        if (challengesModel.status.equals("1")) {
            shareIv.setVisibility(View.VISIBLE);
        } else {
            shareIv.setVisibility(View.GONE);
        }


    }

    private long getStartDateDifference() {
        long currentTimeStamp = System.currentTimeMillis() / 1000;
        long differentTimeStamp = (challengesModel.challenge_start_date) - (currentTimeStamp);
        long differenceInDays = TimeUnit.SECONDS.toDays(differentTimeStamp);
        long differenceInHour = TimeUnit.SECONDS.toHours(differentTimeStamp);
        if (differenceInDays == 0 && differenceInHour > 0) {
            differenceInDays++;
        }
        return differenceInDays;
    }

    private long getEndDateDifference() {
        long currentTimeStamp = System.currentTimeMillis() / 1000;
        long differentTimeStamp = (challengesModel.challenge_end_date) - (currentTimeStamp);
        long differenceInDays = TimeUnit.SECONDS.toDays(differentTimeStamp);
        long differenceInHour = TimeUnit.SECONDS.toHours(differentTimeStamp);
        if (differenceInDays == 0 && differenceInHour > 0) {
            differenceInDays++;
        }
        return differenceInDays;
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("addChallenges")) {
            AddChallengesModel addChallengesModel = AddChallengesModel.getAddChallengesModel(jsonElement);
            challengesModel.status = addChallengesModel.status;
            if (addChallengesModel.status.equalsIgnoreCase("1")) {
                challengesModel.currentChallengeDay = "1";
            }
            setUI();
        }

    }

    private void showAlert() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(getResources().getString(R.string.str_we_ll_miss_you_in_the_challenge_are_you_sure_you_want_to_withdraw))
                .setCancelable(false)
                .setPositiveButton(getResources().getString(R.string.str_yes), (dialog, id) -> {
                    dialog.dismiss();

                    addChallengeApiCall();
                })
                .setNegativeButton(getResources().getString(R.string.str_no), (dialog, id) -> dialog.dismiss());
        AlertDialog alert = builder.create();
        alert.show();
    }
}