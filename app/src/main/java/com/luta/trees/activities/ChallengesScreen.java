package com.luta.trees.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterChallenges;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.ChallengesModel;
import com.luta.trees.utils.ProgressDialog;

import java.util.ArrayList;

public class ChallengesScreen extends BaseActivity implements ResponseInterface {
    private RecyclerView activeRecyclerView;
    private RecyclerView pastRecyclerView;
    private RecyclerView futureRecyclerView;
    private TextView futurenodataTextView;
    private TextView pastnodataTextView;
    private TextView activenodataTextView;
    private ProgressDialog progressDialog;
    private ImageView currentRightArrowIv;
    private ImageView pastRightArrowIv;
    private ImageView futureRightArrowIv;
    private int apiCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_challenges_screen);
        init();
        getActiveChallenge(this, "getActiveChallenge");
        getPastChallenge(this, "getPastChallenge");
        getFutureChallenge(this, "getFutureChallenge");
    }

    private void init() {
        ImageView backIcon = findViewById(R.id.backIcon);
        View currentChallenge = findViewById(R.id.currentChallenge);
        View upcomingChallenge = findViewById(R.id.upcomingChallenge);
        View pastChallenge = findViewById(R.id.pastChallenge);
        activeRecyclerView = currentChallenge.findViewById(R.id.recyclerView);
        currentRightArrowIv = currentChallenge.findViewById(R.id.rightArrowIv);
        futureRecyclerView = upcomingChallenge.findViewById(R.id.recyclerView);
        futureRightArrowIv = upcomingChallenge.findViewById(R.id.rightArrowIv);
        pastRecyclerView = pastChallenge.findViewById(R.id.recyclerView);
        pastRightArrowIv = pastChallenge.findViewById(R.id.rightArrowIv);
        TextView currentTextView = currentChallenge.findViewById(R.id.textView);
        TextView futureTextView = upcomingChallenge.findViewById(R.id.textView);
        TextView pastTextView = pastChallenge.findViewById(R.id.textView);
        futurenodataTextView = upcomingChallenge.findViewById(R.id.nodataTextView);
        pastnodataTextView = pastChallenge.findViewById(R.id.nodataTextView);
        activenodataTextView = currentChallenge.findViewById(R.id.nodataTextView);

        currentTextView.setText(getString(R.string.str_ongoing));
        futureTextView.setText(getString(R.string.str_upcoming));
        pastTextView.setText(getString(R.string.str_past));

        progressDialog = ProgressDialog.show(this);

        backIcon.setOnClickListener(v -> {
            finish();
        });
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getActiveChallenge")) {
            ArrayList<ChallengesModel> challengeList = ChallengesModel.getChallenges(jsonElement);
            if (challengeList.isEmpty()) {
                activenodataTextView.setVisibility(View.VISIBLE);
            } else {
                for (ChallengesModel infoModel : challengeList) {
                    infoModel.incentives = "$500 Apple Gift card. 3 Winners will be chosen by a random draw on 30th October 2024.";
                    infoModel.number_of_days = "7 days";
                }
                AdapterChallenges adapterChallenges = new AdapterChallenges(this, challengeList);
                activeRecyclerView.setLayoutManager(new LinearLayoutManager(this, RecyclerView.HORIZONTAL, false));
                activeRecyclerView.setAdapter(adapterChallenges);

                if (challengeList.size() > 1) {
                    currentRightArrowIv.setVisibility(View.VISIBLE);
                }
            }
            dismissDialog();
        } else if (apiTag.equalsIgnoreCase("getPastChallenge")) {
            ArrayList<ChallengesModel> challengeList = ChallengesModel.getChallenges(jsonElement);
            if (challengeList.isEmpty()) {
                pastnodataTextView.setVisibility(View.VISIBLE);
            } else {
                for (ChallengesModel infoModel : challengeList) {
                    infoModel.incentives = "$500 Apple Gift card. 3 Winners will be chosen by a random draw on 30th October 2024.";
                    infoModel.number_of_days = "7 days";
                }
                AdapterChallenges adapterChallenges = new AdapterChallenges(this, challengeList);
                pastRecyclerView.setLayoutManager(new LinearLayoutManager(this, RecyclerView.HORIZONTAL, false));
                pastRecyclerView.setAdapter(adapterChallenges);

                if (challengeList.size() > 1) {
                    pastRightArrowIv.setVisibility(View.VISIBLE);
                }
            }
            dismissDialog();
        } else if (apiTag.equalsIgnoreCase("getFutureChallenge")) {
            ArrayList<ChallengesModel> challengeList = ChallengesModel.getChallenges(jsonElement);
            if (challengeList.isEmpty()) {
                futurenodataTextView.setVisibility(View.VISIBLE);
            } else {
                for (ChallengesModel infoModel : challengeList) {
                    infoModel.incentives = "$500 Apple Gift card. 3 Winners will be chosen by a random draw on 30th October 2024.";
                    infoModel.number_of_days = "7 days";
                }
                AdapterChallenges adapterChallenges = new AdapterChallenges(this, challengeList);
                futureRecyclerView.setLayoutManager(new LinearLayoutManager(this, RecyclerView.HORIZONTAL, false));
                futureRecyclerView.setAdapter(adapterChallenges);

                if (challengeList.size() > 1) {
                    futureRightArrowIv.setVisibility(View.VISIBLE);
                }
            }
            dismissDialog();
        }
    }

    private void dismissDialog() {
        apiCount = apiCount + 1;
        if (apiCount == 3) {
            if (!isFinishing() && !isDestroyed() && progressDialog != null && progressDialog.isShowing()) {
                progressDialog.dismiss();
            }
        }
    }
}