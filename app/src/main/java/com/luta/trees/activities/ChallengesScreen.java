package com.luta.trees.activities;

import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterChallenges;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.JoinChallenge;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.ChallengesModel;

import java.util.ArrayList;

public class ChallengesScreen extends BaseActivity implements ResponseInterface, JoinChallenge {
    private ImageView backIcon;
    private RecyclerView challengesRv;
    ArrayList<ChallengesModel> challengesModelArrayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_challenges_screen);
        init();
        setChallengeData();
    }

    private void setChallengeData() {
        challengesModelArrayList.add(new ChallengesModel("First Test Challenge", "First Test Challenge Description", "", "02 April, 2024", "02 April, 2024"));
        challengesModelArrayList.add(new ChallengesModel("Second Test Challenge", "Second Test Challenge Description", "", "02 April, 2024", "02 April, 2024"));

        AdapterChallenges adapterChallenges = new AdapterChallenges(this, challengesModelArrayList);
        challengesRv.setLayoutManager(new LinearLayoutManager(this, RecyclerView.VERTICAL, false));
        challengesRv.setAdapter(adapterChallenges);
    }

    private void init() {
        backIcon = findViewById(R.id.backIcon);
        challengesRv = findViewById(R.id.challengesRv);
        challengesModelArrayList = new ArrayList<>();
        backIcon.setOnClickListener(v -> {
            finish();
        });
    }

    @Override
    public void joinChallenges() {
        Log.e("joinChallenges", "joinChallenges: ");
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

    }
}