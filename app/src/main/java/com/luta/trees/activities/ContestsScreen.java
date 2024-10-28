package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.getAllActivityApi;
import static com.luta.trees.utils.Commons.getSystemLanguage;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterAccountActivity;
import com.luta.trees.adapters.AdapterContests;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.ContestModel;
import com.luta.trees.models.GetAllActivityAndGetEarningModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.luta.trees.utils.ProgressDialog;

import java.util.ArrayList;

public class ContestsScreen extends BaseActivity implements ResponseInterface {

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
    private RelativeLayout topRelativeLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contests_screen);
        setIds();
    }

    private void setIds() {
        ImageView backButton = findViewById(R.id.backIcon);
        backButton.setOnClickListener(view -> finish());
        topRelativeLayout = findViewById(R.id.topRelativeLayout);
        String systemLanguage = getSystemLanguage();
        if (systemLanguage.equalsIgnoreCase("fr")) {
            int heightInPixels = Commons.dpToPixels(125, this);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) topRelativeLayout.getLayoutParams();
            layoutParams.height = heightInPixels;
            topRelativeLayout.setLayoutParams(layoutParams);
        }
        View currentContests = findViewById(R.id.currentContests);
        View upcomingContests = findViewById(R.id.upcomingContests);
        View pastContests = findViewById(R.id.pastContests);
        activeRecyclerView = currentContests.findViewById(R.id.recyclerView);
        futureRecyclerView = upcomingContests.findViewById(R.id.recyclerView);
        pastRecyclerView = pastContests.findViewById(R.id.recyclerView);
        TextView currentTextView = currentContests.findViewById(R.id.textView);
        TextView futureTextView = upcomingContests.findViewById(R.id.textView);
        TextView pastTextView = pastContests.findViewById(R.id.textView);
        TextView youHaveText = findViewById(R.id.youHaveText);
        futurenodataTextView = upcomingContests.findViewById(R.id.nodataTextView);
        pastnodataTextView = pastContests.findViewById(R.id.nodataTextView);
        activenodataTextView = currentContests.findViewById(R.id.nodataTextView);
        //LinearLayoutCompat howToPlayButton = findViewById(R.id.howToPlay);
        ImageView howToPlayImageView = findViewById(R.id.howToPlayImageView);
        currentRightArrowIv = currentContests.findViewById(R.id.rightArrowIv);
        futureRightArrowIv = upcomingContests.findViewById(R.id.rightArrowIv);
        pastRightArrowIv = pastContests.findViewById(R.id.rightArrowIv);

        String userName = LutaPreferences.getInstance().getPref().getString(Commons.userName, "");

        if (Commons.isEcoShiftEnable()) {
            userName = LutaPreferences.getInstance().getPref().getString(Commons.fullName, "");
        }
        youHaveText.setText(getString(R.string.str_hey) + " " + userName + getString(R.string.str_let_s_play));
        currentTextView.setText(getString(R.string.str_ongoing));
        futureTextView.setText(getString(R.string.str_upcoming));
        pastTextView.setText(getString(R.string.str_past));

        progressDialog = ProgressDialog.show(this);

        getActiveContest(this, "activeContest");
        getPastContest(this, "pastContest");
        getFutureContest(this, "futureContest");

        howToPlayImageView.setOnClickListener(v -> {
            Intent intent = new Intent(this, ContestInstructionsScreen.class);
            intent.putExtra("webview", 24);
            startActivity(intent);
        });
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

        if (apiTag.equalsIgnoreCase("activeContest")) {
            ArrayList<ContestModel> contestModels = ContestModel.getContests(jsonElement);

            if (contestModels.size() == 0) {
                activenodataTextView.setVisibility(View.VISIBLE);
            }

            int isAllKnowladgeTestCompleted = 1;
            ArrayList<ContestModel> rearrangedList = new ArrayList<>();

            for (int i = 0; i < contestModels.size(); i++) {
                ContestModel contest = contestModels.get(i);

                if (contest.is_knowledge_test.equals("1") && contest.isUserCompletedKnowlwdgeTestQuestions == 0) {
                    isAllKnowladgeTestCompleted = 0;
                    rearrangedList.add(contest);
                }
            }

            for (int i = 0; i < contestModels.size(); i++) {
                ContestModel contest = contestModels.get(i);
                if (!(contest.is_knowledge_test.equals("1") && contest.isUserCompletedKnowlwdgeTestQuestions == 0)) {
                    rearrangedList.add(contest);
                }
            }

            contestModels.clear();
            contestModels.addAll(rearrangedList);

            AdapterContests adapterContests = new AdapterContests(this, contestModels, 1, isAllKnowladgeTestCompleted);
            activeRecyclerView.setLayoutManager(new LinearLayoutManager(this, RecyclerView.HORIZONTAL, false));
            activeRecyclerView.setAdapter(adapterContests);

            if (activeRecyclerView.getOnFlingListener() != null) {
                activeRecyclerView.setOnFlingListener(null);
            }

            SnapHelper snapHelper = new LinearSnapHelper();
            snapHelper.attachToRecyclerView(activeRecyclerView);

            if (contestModels.size() > 1) {
                currentRightArrowIv.setVisibility(View.VISIBLE);
                getCurrentVisibleItem(activeRecyclerView, (LinearLayoutManager) activeRecyclerView.getLayoutManager(), currentRightArrowIv, contestModels.size());
                currentRightArrowIv.setOnClickListener(v -> {
                    int itemPosition = ((LinearLayoutManager) activeRecyclerView.getLayoutManager()).findFirstVisibleItemPosition();
                    activeRecyclerView.smoothScrollToPosition(itemPosition + 1);
                });
            }

            dismissDialog();
        } else if (apiTag.equalsIgnoreCase("pastContest")) {
            ArrayList<ContestModel> contestModels = ContestModel.getContests(jsonElement);

            if (contestModels.size() == 0) {
                pastnodataTextView.setVisibility(View.VISIBLE);
            }

            int isAllKnowladgeTestCompleted = 1;
            for (int i = 0; i < contestModels.size(); i++) {
                if (contestModels.get(i).is_knowledge_test.equals("1") && contestModels.get(i).isUserCompletedKnowlwdgeTestQuestions == 0) {
                    isAllKnowladgeTestCompleted = 0;
                    break;
                }
            }

            AdapterContests adapterContests = new AdapterContests(this, contestModels, 2, isAllKnowladgeTestCompleted);
            pastRecyclerView.setLayoutManager(new LinearLayoutManager(this, RecyclerView.HORIZONTAL, false));
            pastRecyclerView.setAdapter(adapterContests);

            if (pastRecyclerView.getOnFlingListener() != null) {
                pastRecyclerView.setOnFlingListener(null);
            }

            SnapHelper snapHelper = new LinearSnapHelper();
            snapHelper.attachToRecyclerView(pastRecyclerView);

            if (contestModels.size() > 1) {
                pastRightArrowIv.setVisibility(View.VISIBLE);
                getCurrentVisibleItem(pastRecyclerView, (LinearLayoutManager) pastRecyclerView.getLayoutManager(), pastRightArrowIv, contestModels.size());
                pastRightArrowIv.setOnClickListener(v -> {
                    int itemPosition = ((LinearLayoutManager) pastRecyclerView.getLayoutManager()).findFirstVisibleItemPosition();
                    pastRecyclerView.smoothScrollToPosition(itemPosition + 1);
                });
            }

            dismissDialog();
        } else if (apiTag.equalsIgnoreCase("futureContest")) {
            ArrayList<ContestModel> contestModels = ContestModel.getContests(jsonElement);

            if (contestModels.size() == 0) {
                futurenodataTextView.setVisibility(View.VISIBLE);
            }

            int isAllKnowladgeTestCompleted = 1;
            for (int i = 0; i < contestModels.size(); i++) {
                if (contestModels.get(i).is_knowledge_test.equals("1") && contestModels.get(i).isUserCompletedKnowlwdgeTestQuestions == 0) {
                    isAllKnowladgeTestCompleted = 0;
                    break;
                }
            }

            AdapterContests adapterContests = new AdapterContests(this, contestModels, 3, isAllKnowladgeTestCompleted);
            futureRecyclerView.setLayoutManager(new LinearLayoutManager(this, RecyclerView.HORIZONTAL, false));
            futureRecyclerView.setAdapter(adapterContests);

            SnapHelper snapHelper = new LinearSnapHelper();
            snapHelper.attachToRecyclerView(futureRecyclerView);

            if (contestModels.size() > 1) {
                futureRightArrowIv.setVisibility(View.VISIBLE);
                getCurrentVisibleItem(futureRecyclerView, (LinearLayoutManager) futureRecyclerView.getLayoutManager(), futureRightArrowIv, contestModels.size());
                futureRightArrowIv.setOnClickListener(v -> {
                    int itemPosition = ((LinearLayoutManager) futureRecyclerView.getLayoutManager()).findFirstVisibleItemPosition();
                    futureRecyclerView.smoothScrollToPosition(itemPosition + 1);
                });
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

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 111 && resultCode == RESULT_OK) {
            getActiveContest(this, "activeContest");
            getPastContest(this, "pastContest");
        }
    }
}