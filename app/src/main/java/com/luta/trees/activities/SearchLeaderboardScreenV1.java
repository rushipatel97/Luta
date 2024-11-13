package com.luta.trees.activities;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterBranchesLeaderboard;
import com.luta.trees.adapters.AdapterCommunityLeaderboardUsers;
import com.luta.trees.adapters.AdapterLeaderboardUsers;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.BranchModel;
import com.luta.trees.models.LeaderBoardModel;
import com.luta.trees.models.UserModel;

import java.util.ArrayList;

public class SearchLeaderboardScreenV1 extends BaseActivity implements ResponseInterface {

    private AdapterLeaderboardUsers adapterLeaderboardUsers;
    public ArrayList<LeaderBoardModel> leaderBoardModels = new ArrayList<>();
    private AdapterCommunityLeaderboardUsers adapterCommunityLeaderboardUsers;
    public ArrayList<UserModel> communityLeaderBoardModels = new ArrayList<>();
    private AdapterBranchesLeaderboard adapterBranchesLeaderboard;
    public ArrayList<BranchModel> branchModels = new ArrayList<>();
    private String searchText = "";
    private boolean isCommunity;
    private int leaderboardType = 0;
    private TextView noDataFoundTv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_question_screen);

        EditText searchEditText = findViewById(R.id.searchEditText);
        RecyclerView queRecyclerView = findViewById(R.id.queRecyclerView);
        TextView cancelTextView = findViewById(R.id.cancelTextView);
        noDataFoundTv = findViewById(R.id.noDataFoundTv);
        cancelTextView.setOnClickListener(view -> finish());

        leaderboardType = getIntent().getIntExtra("leaderboardType", 0);
        boolean showRank = getIntent().getBooleanExtra("showRank", false);
        isCommunity = getIntent().getBooleanExtra("isCommunity", false);

        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (charSequence.length() > 1) {
                    reset();
                    searchText = charSequence.toString().trim();

                    if (isCommunity) {
                        /*if (leaderboardType == 1) {
                            searchbranchcommunityrank(SearchLeaderboardScreenV1.this, searchText, "searchbranches");
                        } else {*/
                        if (leaderboardType == 1) {
                            leaderboardType = 2;
                        }
                        int fk_group_id = getIntent().getIntExtra("fk_group_id", 0);
                        searchCommunityLeaderBoard(SearchLeaderboardScreenV1.this, searchText, leaderboardType, fk_group_id, "searchUsersCommunity");
                        //}
                    } else {
                        searchLeaderBoard(SearchLeaderboardScreenV1.this, searchText, leaderboardType, "searchUsers");
                    }
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        noDataFoundTv.setVisibility(View.GONE);

        if (isCommunity) {
            /*if (leaderboardType == 1) {
                adapterBranchesLeaderboard = new AdapterBranchesLeaderboard(this, branchModels, leaderboardType);
                adapterBranchesLeaderboard.isSearch = true;
                LinearLayoutManager mLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
                queRecyclerView.setLayoutManager(mLayoutManager);
                queRecyclerView.setAdapter(adapterBranchesLeaderboard);
            } else {*/
            adapterCommunityLeaderboardUsers = new AdapterCommunityLeaderboardUsers(this, communityLeaderBoardModels, leaderboardType);
            adapterCommunityLeaderboardUsers.isSearch = true;
            LinearLayoutManager mLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            queRecyclerView.setLayoutManager(mLayoutManager);
            queRecyclerView.setAdapter(adapterCommunityLeaderboardUsers);
            if (communityLeaderBoardModels.isEmpty()) {
                noDataFoundTv.setVisibility(View.VISIBLE);
            } else {
                noDataFoundTv.setVisibility(View.GONE);
            }
            //}
        } else {
            adapterLeaderboardUsers = new AdapterLeaderboardUsers(this, leaderBoardModels, leaderboardType, showRank);
            adapterLeaderboardUsers.isSearch = true;
            LinearLayoutManager mLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            queRecyclerView.setLayoutManager(mLayoutManager);
            queRecyclerView.setAdapter(adapterLeaderboardUsers);

            if (leaderBoardModels.isEmpty()) {
                noDataFoundTv.setVisibility(View.VISIBLE);
            } else {
                noDataFoundTv.setVisibility(View.GONE);
            }
        }
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

        if (apiTag.equalsIgnoreCase("searchbranches")) {
            ArrayList<BranchModel> questionModelsArr = BranchModel.getBranches(jsonElement);
            this.branchModels.clear();

            this.branchModels.addAll(questionModelsArr);
            adapterBranchesLeaderboard.notifyDataSetChanged();
        } else if (apiTag.equalsIgnoreCase("searchUsersCommunity")) {
            ArrayList<UserModel> questionModelsArr = UserModel.getUserModelList(jsonElement);
            this.communityLeaderBoardModels.clear();

            this.communityLeaderBoardModels.addAll(questionModelsArr);
            adapterCommunityLeaderboardUsers.notifyDataSetChanged();
            if (questionModelsArr.isEmpty()) {
                noDataFoundTv.setVisibility(View.VISIBLE);
            } else {
                noDataFoundTv.setVisibility(View.GONE);
            }
        } else if (apiTag.equalsIgnoreCase("searchUsers")) {
            ArrayList<LeaderBoardModel> questionModelsArr = LeaderBoardModel.getLeaderboardList(jsonElement);
            this.leaderBoardModels.clear();

            this.leaderBoardModels.addAll(questionModelsArr);
            adapterLeaderboardUsers.notifyDataSetChanged();

            if (questionModelsArr.isEmpty()) {
                noDataFoundTv.setVisibility(View.VISIBLE);
            } else {
                noDataFoundTv.setVisibility(View.GONE);
            }
        }
    }

    private void reset() {
        leaderBoardModels.clear();
        noDataFoundTv.setVisibility(View.GONE);
    }
}