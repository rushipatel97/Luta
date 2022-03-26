package com.luta.activities;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.adapters.AdapterLeaderboardUsers;
import com.luta.baseclass.BaseActivity;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.LeaderBoardModel;

import java.util.ArrayList;

public class SearchLeaderboardScreenV1 extends BaseActivity implements ResponseInterface {

    private AdapterLeaderboardUsers adapterLeaderboardUsers;
    public ArrayList<LeaderBoardModel> leaderBoardModels = new ArrayList<>();
    private String searchText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_question_screen);

        EditText searchEditText = findViewById(R.id.searchEditText);
        RecyclerView queRecyclerView = findViewById(R.id.queRecyclerView);
        TextView cancelTextView = findViewById(R.id.cancelTextView);
        cancelTextView.setOnClickListener(view -> finish());

        int leaderboardType = getIntent().getIntExtra("leaderboardType", 0);
        boolean showRank = getIntent().getBooleanExtra("showRank", false);

        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (charSequence.length() > 1) {
                    reset();
                    searchText = charSequence.toString().trim();
                    searchLeaderBoard(SearchLeaderboardScreenV1.this, searchText, leaderboardType, "searchQuestion");
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        adapterLeaderboardUsers = new AdapterLeaderboardUsers(this, leaderBoardModels, leaderboardType, showRank);
        LinearLayoutManager mLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        queRecyclerView.setLayoutManager(mLayoutManager);
        queRecyclerView.setAdapter(adapterLeaderboardUsers);
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        ArrayList<LeaderBoardModel> questionModelsArr = LeaderBoardModel.getLeaderboardList(jsonElement);
        this.leaderBoardModels.addAll(questionModelsArr);
        adapterLeaderboardUsers.notifyDataSetChanged();
    }

    private void reset() {
        leaderBoardModels.clear();
    }
}