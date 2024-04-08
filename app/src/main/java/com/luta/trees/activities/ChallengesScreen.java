package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.userId;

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
import com.luta.trees.models.AddChallengesModel;
import com.luta.trees.models.ChallengesModel;
import com.luta.trees.utils.LutaPreferences;

import java.util.ArrayList;

public class ChallengesScreen extends BaseActivity implements ResponseInterface {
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
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getChallenge")) {
            challengesModelArrayList = ChallengesModel.getChallenges(jsonElement);
            if (challengesModelArrayList.isEmpty()) {
                noDataTextView.setVisibility(View.VISIBLE);
            } else {
                challengesModelArrayList.get(0).incentives = "$500 Apple Gift card. 3 Winners will be chosen by a random draw on 30th October 2024.";
                challengesModelArrayList.get(1).incentives = "$500 Apple Gift card. 3 Winners will be chosen by a random draw on 30th October 2024.";
                challengesModelArrayList.get(0).number_of_days = "7 days";
                challengesModelArrayList.get(1).number_of_days = "7 days";
                adapterChallenges = new AdapterChallenges(this, challengesModelArrayList);
                challengesRv.setLayoutManager(new LinearLayoutManager(this, RecyclerView.VERTICAL, false));
                challengesRv.setAdapter(adapterChallenges);
            }

        }
    }
}