package com.luta.trees.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.UsersListAdapter;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.FollowUnfollowInterface;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.UserModel;

import java.util.ArrayList;

public class FollowingUnFollowingActivity extends BaseActivity implements ResponseInterface,
        FollowUnfollowInterface {

    private RecyclerView recyclerView;
    private TextView noDataFound;
    private boolean isFrom = false;
    private boolean isSearchPeople = false;
    private int userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_following_un_following);

        recyclerView = findViewById(R.id.recyclerView);
        isFrom = getIntent().getBooleanExtra("isFrom", false);
        isSearchPeople = getIntent().getBooleanExtra("isSearchPeople", false);

        TextView labelTextView = findViewById(R.id.labelTextView);
        noDataFound = findViewById(R.id.noDataFound);
        EditText searchEditText = findViewById(R.id.searchEditText);
        ImageView backIcon = findViewById(R.id.backIcon);

        boolean isFollow = getIntent().getBooleanExtra("isFollow", false);
        userId = getIntent().getIntExtra("userId", 0);

        if (isSearchPeople) {
            labelTextView.setText(getString(R.string.str_search_people));
        } else if (isFollow) {
            labelTextView.setText(getString(R.string.str_following));
            listfollowing(this, userId, "getFollowing");
        } else {
            labelTextView.setText(getString(R.string.str_followers));
            listFollowers(this, userId, "getFollowers");
        }

        noDataFound.setVisibility(View.VISIBLE);

        backIcon.setOnClickListener(v -> finish());

        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                if (isSearchPeople) {
                    searchusersuggestion(FollowingUnFollowingActivity.this, s.toString(), "getsearchUsers");
                } else if (isFollow) {
                    searchuserfollow(FollowingUnFollowingActivity.this, s.toString(), "1", "getFollowersSearch");
                } else {
                    searchuserfollow(FollowingUnFollowingActivity.this, s.toString(), "2", "getFollowingSearch");
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 888 && resultCode == RESULT_OK) {
            finish();
        }
    }

    @Override
    public void success(JsonElement jsonElement, String tag) {
        ArrayList<UserModel> usersListModels;
        if (tag.equalsIgnoreCase("getFollowers")) {
            usersListModels = UserModel.getUsersFollowList(jsonElement, 1);

            UsersListAdapter usersListAdapter = new UsersListAdapter(usersListModels, FollowingUnFollowingActivity.this, true);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(FollowingUnFollowingActivity.this);
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.setAdapter(usersListAdapter);

            if (usersListModels.isEmpty()) {
                noDataFound.setVisibility(View.VISIBLE);
            } else {
                noDataFound.setVisibility(View.GONE);
            }
        } else if (tag.equalsIgnoreCase("getFollowing")) {
            usersListModels = UserModel.getUsersFollowList(jsonElement, 2);

            UsersListAdapter usersListAdapter = new UsersListAdapter(usersListModels, FollowingUnFollowingActivity.this, true);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(FollowingUnFollowingActivity.this);
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.setAdapter(usersListAdapter);

            if (usersListModels.isEmpty()) {
                noDataFound.setVisibility(View.VISIBLE);
            } else {
                noDataFound.setVisibility(View.GONE);
            }
        } else if (tag.equalsIgnoreCase("getsearchUsers")) {
            usersListModels = UserModel.getUsersFollowList(jsonElement, 3);

            UsersListAdapter usersListAdapter = new UsersListAdapter(usersListModels, FollowingUnFollowingActivity.this, true);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(FollowingUnFollowingActivity.this);
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.setAdapter(usersListAdapter);

            if (usersListModels.isEmpty()) {
                noDataFound.setVisibility(View.VISIBLE);
            } else {
                noDataFound.setVisibility(View.GONE);
            }
        } else if (tag.equalsIgnoreCase("getFollowersSearch")) {
            usersListModels = UserModel.getUserModelList(jsonElement);

            UsersListAdapter usersListAdapter = new UsersListAdapter(usersListModels, FollowingUnFollowingActivity.this, true);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(FollowingUnFollowingActivity.this);
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.setAdapter(usersListAdapter);

            if (usersListModels.isEmpty()) {
                noDataFound.setVisibility(View.VISIBLE);
            } else {
                noDataFound.setVisibility(View.GONE);
            }
        } else if (tag.equalsIgnoreCase("getFollowingSearch")) {
            usersListModels = UserModel.getUserModelList(jsonElement);

            UsersListAdapter usersListAdapter = new UsersListAdapter(usersListModels, FollowingUnFollowingActivity.this, true);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(FollowingUnFollowingActivity.this);
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.setAdapter(usersListAdapter);

            if (usersListModels.isEmpty()) {
                noDataFound.setVisibility(View.VISIBLE);
            } else {
                noDataFound.setVisibility(View.GONE);
            }
        }
    }

    @Override
    public void sendId(int id, String text) {
        setResult(RESULT_OK);
        if (text.equalsIgnoreCase(getString(R.string.str_follow))) {
            deleteFollowing(FollowingUnFollowingActivity.this, id, "followunfollow");
        } else {
            followUser(FollowingUnFollowingActivity.this, id, "followunfollow");
        }
    }
}