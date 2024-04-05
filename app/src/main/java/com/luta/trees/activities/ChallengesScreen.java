package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.userId;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterChallenges;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.JoinChallenge;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.AddChallengesModel;
import com.luta.trees.models.ChallengesModel;
import com.luta.trees.models.ContestModel;
import com.luta.trees.utils.LutaPreferences;

import java.util.ArrayList;

public class ChallengesScreen extends BaseActivity implements ResponseInterface, JoinChallenge {
    private RecyclerView challengesRv;
    ArrayList<ChallengesModel> challengesModelArrayList;
    AdapterChallenges adapterChallenges = null;
    TextView noDataTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_challenges_screen);
        init();
        getChallenge(this, "getChallenge");
    }

    private void init() {
        ImageView backIcon = findViewById(R.id.backIcon);
        challengesRv = findViewById(R.id.challengesRv);
        noDataTextView = findViewById(R.id.noDataTextView);
        challengesModelArrayList = new ArrayList<>();
        backIcon.setOnClickListener(v -> {
            finish();
        });
    }

    @Override
    public void joinChallenges(int challengeId, String status) {
        int fkUserId = LutaPreferences.getInstance().getPref().getInt(userId, 0);
        int userStatus = Integer.parseInt(status) + 1;
        AddChallengesModel addChallengesModel = new AddChallengesModel(challengeId, fkUserId, String.valueOf(userStatus));
        addChallenges(this, addChallengesModel, "addChallenges");
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getChallenge")) {
            challengesModelArrayList = ChallengesModel.getChallenges(jsonElement);
            if (challengesModelArrayList.isEmpty()) {
                noDataTextView.setVisibility(View.VISIBLE);
            } else {
                challengesModelArrayList.get(0).incentives = "$500 Apple Gift card. 3 Winners will be chosen by a random draw on 30th October 2024.";
                challengesModelArrayList.get(0).number_of_days = "7 days";
                adapterChallenges = new AdapterChallenges(this, challengesModelArrayList);
                challengesRv.setLayoutManager(new LinearLayoutManager(this, RecyclerView.VERTICAL, false));
                challengesRv.setAdapter(adapterChallenges);
            }

        } else if (apiTag.equalsIgnoreCase("addChallenges")) {
            AddChallengesModel addChallengesModel = AddChallengesModel.getAddChallengesModel(jsonElement);
            if (!challengesModelArrayList.isEmpty() && adapterChallenges != null) {
                for (ChallengesModel challengesModel : challengesModelArrayList) {
                    if (challengesModel.id == addChallengesModel.fk_challenge_id) {
                        challengesModel.status = addChallengesModel.status;
                        if (addChallengesModel.status.equalsIgnoreCase("1")) {
                            challengesModel.currentChallengeDay = "1";
                        }
                    }
                }
                adapterChallenges.updateView(challengesModelArrayList);
            }
        }
    }
}