package com.luta.trees.activities;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;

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

        futurenodataTextView.setText(getString(R.string.no_challenges_event));
        pastnodataTextView.setText(getString(R.string.no_challenges_event));
        activenodataTextView.setText(getString(R.string.no_challenges_event));

        currentTextView.setText(getString(R.string.str_ongoing));
        futureTextView.setText(getString(R.string.availabletojoin));
        pastTextView.setText(getString(R.string.str_past));

        progressDialog = ProgressDialog.show(this);

        backIcon.setOnClickListener(v -> finish());
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getActiveChallenge")) {
            ArrayList<ChallengesModel> challengeList = ChallengesModel.getChallenges(jsonElement);
            if (challengeList.isEmpty()) {
                activenodataTextView.setVisibility(View.VISIBLE);
            } else {
                AdapterChallenges adapterChallenges = new AdapterChallenges(this, challengeList);
                activeRecyclerView.setLayoutManager(new LinearLayoutManager(this, RecyclerView.HORIZONTAL, false));
                activeRecyclerView.setAdapter(adapterChallenges);

                SnapHelper snapHelper = new LinearSnapHelper();
                snapHelper.attachToRecyclerView(activeRecyclerView);

                if (challengeList.size() > 1) {
                    currentRightArrowIv.setVisibility(View.VISIBLE);
                    getCurrentVisibleItem(activeRecyclerView, (LinearLayoutManager) activeRecyclerView.getLayoutManager(), currentRightArrowIv, challengeList.size());
                    currentRightArrowIv.setOnClickListener(v -> {
                        int itemPosition = ((LinearLayoutManager) activeRecyclerView.getLayoutManager()).findFirstVisibleItemPosition();
                        activeRecyclerView.smoothScrollToPosition(itemPosition + 1);
                    });
                }
            }
            dismissDialog();
        } else if (apiTag.equalsIgnoreCase("getPastChallenge")) {
            ArrayList<ChallengesModel> challengeList = ChallengesModel.getChallenges(jsonElement);
            if (challengeList.isEmpty()) {
                pastnodataTextView.setVisibility(View.VISIBLE);
            } else {
                AdapterChallenges adapterChallenges = new AdapterChallenges(this, challengeList);
                pastRecyclerView.setLayoutManager(new LinearLayoutManager(this, RecyclerView.HORIZONTAL, false));
                pastRecyclerView.setAdapter(adapterChallenges);

                SnapHelper snapHelper = new LinearSnapHelper();
                snapHelper.attachToRecyclerView(pastRecyclerView);

                if (challengeList.size() > 1) {
                    pastRightArrowIv.setVisibility(View.VISIBLE);
                    getCurrentVisibleItem(pastRecyclerView, (LinearLayoutManager) pastRecyclerView.getLayoutManager(), pastRightArrowIv, challengeList.size());
                    pastRightArrowIv.setOnClickListener(v -> {
                        int itemPosition = ((LinearLayoutManager) pastRecyclerView.getLayoutManager()).findFirstVisibleItemPosition();
                        pastRecyclerView.smoothScrollToPosition(itemPosition + 1);
                    });
                }
            }
            dismissDialog();
        } else if (apiTag.equalsIgnoreCase("getFutureChallenge")) {
            ArrayList<ChallengesModel> challengeList = ChallengesModel.getChallenges(jsonElement);
            if (challengeList.isEmpty()) {
                futurenodataTextView.setVisibility(View.VISIBLE);
            } else {
                AdapterChallenges adapterChallenges = new AdapterChallenges(this, challengeList);
                futureRecyclerView.setLayoutManager(new LinearLayoutManager(this, RecyclerView.HORIZONTAL, false));
                futureRecyclerView.setAdapter(adapterChallenges);

                SnapHelper snapHelper = new LinearSnapHelper();
                snapHelper.attachToRecyclerView(futureRecyclerView);

                if (challengeList.size() > 1) {
                    futureRightArrowIv.setVisibility(View.VISIBLE);
                    getCurrentVisibleItem(futureRecyclerView, (LinearLayoutManager) futureRecyclerView.getLayoutManager(), futureRightArrowIv, challengeList.size());
                    futureRightArrowIv.setOnClickListener(v -> {
                        int itemPosition = ((LinearLayoutManager) futureRecyclerView.getLayoutManager()).findFirstVisibleItemPosition();
                        futureRecyclerView.smoothScrollToPosition(itemPosition + 1);
                    });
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

    public void getCurrentVisibleItem(RecyclerView recyclerView, LinearLayoutManager layoutManager, ImageView arrowIcon, int size) {
        final int[] lastDisplayedItemPosition = {RecyclerView.NO_POSITION, RecyclerView.NO_POSITION};
        ArrayList<Integer> displayItemList = new ArrayList<>();
        final int[] lastDx = {0};

        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                int firstVisibleItemPosition = layoutManager.findFirstVisibleItemPosition();
                int lastVisibleItemPosition = layoutManager.findLastVisibleItemPosition();

                if (firstVisibleItemPosition != RecyclerView.NO_POSITION && lastVisibleItemPosition != RecyclerView.NO_POSITION) {
                    int totalVisibleItems = lastVisibleItemPosition - firstVisibleItemPosition + 1;
                    int currentDisplayedItemPosition = 0;
                    if (firstVisibleItemPosition <= 1) {
                        currentDisplayedItemPosition = (firstVisibleItemPosition + lastVisibleItemPosition) / 2;
                    } else {
                        currentDisplayedItemPosition = firstVisibleItemPosition + (totalVisibleItems / 2);
                    }
                    if (currentDisplayedItemPosition != lastDisplayedItemPosition[0]) {
                        lastDisplayedItemPosition[0] = currentDisplayedItemPosition;
                        if (currentDisplayedItemPosition == size - 1) {
                            arrowIcon.setVisibility(View.GONE);
                        } else {
                            arrowIcon.setVisibility(View.VISIBLE);
                        }
                        if (dx > 0 && lastDx[0] <= 0) {
                            displayItemList.clear();
                        } else if (dx < 0 && lastDx[0] >= 0) {
                            displayItemList.clear();
                        }

                        lastDx[0] = dx;

                    }

                }

            }
        });
    }
}