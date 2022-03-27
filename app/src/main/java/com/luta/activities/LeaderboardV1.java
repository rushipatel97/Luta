package com.luta.activities;

import static com.luta.utils.Commons.round;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.addisonelliott.segmentedbutton.SegmentedButtonGroup;
import com.bumptech.glide.Glide;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.adapters.AdapterLeaderboardUsers;
import com.luta.baseclass.BaseActivity;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.LeaderBoardModel;
import com.luta.models.UserLeaderBoardModel;
import com.luta.models.UserModel;
import com.luta.utils.Commons;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

public class LeaderboardV1 extends BaseActivity implements ResponseInterface {

    private RecyclerView recyclerView;
    private UserModel userModel;
    private UserModel userModel1;
    private UserModel userModel2;
    private UserModel userModel3;
    private TextView firstRankUserName;
    private TextView secondRankUserName;
    private TextView thirdRankUserName;
    private TextView secondScoreTextView;
    private TextView firstScoreTextView;
    private TextView thirdScoreTextView;
    private CircleImageView thirdserImageView;
    private CircleImageView oneImageView;
    private CircleImageView secondserImageView;
    private CircleImageView userImageView;
    private TextView rankChangeTextView;
    private TextView userNameTextView;
    private TextView followersTextView;
    private TextView rankingsTextView;
    private ImageView rankwhite;
    private NestedScrollView scrollView;
    private SegmentedButtonGroup tabsViewUsers;
    private RelativeLayout nodataRelativeLayout;
    private TextView noRankingTextView;
    private SegmentedButtonGroup tabsView;

    public int pageNumber = 1;
    private boolean isLoading = true;
    private boolean isLastPage = true;
    private ArrayList<LeaderBoardModel> leaderBoardModelsFinal = new ArrayList<>();
    private AdapterLeaderboardUsers adapterLeaderboardUsers;
    private boolean isChanged = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.leaderboard_v1);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        scrollView = findViewById(R.id.scrollView);

        nodataRelativeLayout = findViewById(R.id.nodataRelativeLayout);
        noRankingTextView = findViewById(R.id.noRankingTextView);

        firstRankUserName = findViewById(R.id.firstRankUserName);
        secondRankUserName = findViewById(R.id.secondRankUserName);
        thirdRankUserName = findViewById(R.id.thirdRankUserName);

        thirdScoreTextView = findViewById(R.id.thirdScoreTextView);
        firstScoreTextView = findViewById(R.id.firstScoreTextView);
        secondScoreTextView = findViewById(R.id.secondScoreTextView);

        oneImageView = findViewById(R.id.oneImageView);
        secondserImageView = findViewById(R.id.secondserImageView);
        thirdserImageView = findViewById(R.id.thirdserImageView);

        userImageView = findViewById(R.id.userImageView);
        userNameTextView = findViewById(R.id.userNameTextView);
        followersTextView = findViewById(R.id.followersTextView);
        rankingsTextView = findViewById(R.id.rankingsTextView);
        rankChangeTextView = findViewById(R.id.rankChangeTextView);
        rankwhite = findViewById(R.id.rankwhite);

        tabsView = findViewById(R.id.tabsView);
        tabsViewUsers = findViewById(R.id.tabsViewUsers);
        recyclerView = findViewById(R.id.recyclerView);

        ImageView infoIcon = findViewById(R.id.infoIcon);
        ImageView searchIcon = findViewById(R.id.searchIcon);

        infoIcon.setOnClickListener(view -> {
            showFlightDialogForLeaderboard();
        });

        searchIcon.setOnClickListener(view -> {
            Intent intent = new Intent(this, SearchLeaderboardScreenV1.class);
            intent.putExtra("leaderboardType", tabsView.getPosition());
            intent.putExtra("showRank", tabsViewUsers.getPosition() == 0);
            startActivity(intent);
        });

        tabsView.setOnPositionChangedListener(position -> {
            reset();

            int leaderboardType = 1;
            if (position == 1) {
                leaderboardType = 2;
            } else if (position == 2) {
                leaderboardType = 0;
            }
            getUserleaderboardrank(this, leaderboardType, "userRank");
        });

        tabsViewUsers.setOnPositionChangedListener(position -> {
            reset();
            if (tabsView.getPosition() == 0) {
                getweeklyleaderboard(this, position, pageNumber, "weeklyleaderboard");
            } else if (tabsView.getPosition() == 1) {
                getmonthlyleaderboard(this, position, pageNumber, "monthlyleaderboard");
            } else {
                getalltimeleaderboard(this, position, pageNumber, "alltimeleaderboard");
            }
        });

        getUserleaderboardrank(this, 1, "userRank");
        //getweeklyleaderboard(this, tabsViewUsers.getPosition(), pageNumber, "weeklyleaderboard");

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            scrollView.setOnScrollChangeListener((View.OnScrollChangeListener) (view, scrollX, scrollY, oldScrollX, oldScrollY) -> {

                View lastChild = scrollView.getChildAt(scrollView.getChildCount() - 1);
                if (lastChild != null) {

                    if ((scrollY >= (lastChild.getMeasuredHeight() - scrollView.getMeasuredHeight())) && scrollY > oldScrollY && !isLoading && !isLastPage) {
                        isLastPage = true;
                        isLoading = true;
                        pageNumber = pageNumber + 1;

                        if (tabsView.getPosition() == 0) {
                            getweeklyleaderboard(this, tabsViewUsers.getPosition(), pageNumber, "weeklyleaderboard");
                        } else if (tabsView.getPosition() == 1) {
                            getmonthlyleaderboard(this, tabsViewUsers.getPosition(), pageNumber, "monthlyleaderboard");
                        } else if (tabsView.getPosition() == 2) {
                            getalltimeleaderboard(this, tabsViewUsers.getPosition(), pageNumber, "alltimeleaderboard");
                        }
                    }
                }
            });
        }
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("userRank")) {

            UserLeaderBoardModel userLeaderBoardModel = UserLeaderBoardModel.getUserLeaderboard(jsonElement);

            if (userLeaderBoardModel != null) {

                noRankingTextView.setVisibility(View.GONE);
                nodataRelativeLayout.setVisibility(View.VISIBLE);

                rankingsTextView.setText(userLeaderBoardModel.current_rank + "");
                int rank = userLeaderBoardModel.current_rank - userLeaderBoardModel.previous_rank;
                rankChangeTextView.setText(round(userLeaderBoardModel.co2consumption, 2) + "kg");

                if (rank > 0) {
                    rankwhite.setImageDrawable(getResources().getDrawable(R.drawable.rankup));
                } else if (rank < 0) {
                    rankwhite.setImageDrawable(getResources().getDrawable(R.drawable.rankdown));
                } else {
                    rankwhite.setImageDrawable(getResources().getDrawable(R.drawable.rankwhite));
                }

            } else {
                noRankingTextView.setVisibility(View.VISIBLE);
                nodataRelativeLayout.setVisibility(View.GONE);
            }

            UserModel userModel = getIntent().getParcelableExtra("userModel");
            if (userModel != null) {
                userNameTextView.setText(userModel.username);
                Glide.with(this).load(userModel.profile_image).placeholder(R.drawable.default_user).into(userImageView);
                followersTextView.setText(userModel.UserFollowersInfo + " followers");
            }

            if (tabsView.getPosition() == 0) {
                getweeklyleaderboard(this, tabsViewUsers.getPosition(), pageNumber, "weeklyleaderboard");
            } else if (tabsView.getPosition() == 1) {
                getmonthlyleaderboard(this, tabsViewUsers.getPosition(), pageNumber, "monthlyleaderboard");
            } else if (tabsView.getPosition() == 2) {
                getalltimeleaderboard(this, tabsViewUsers.getPosition(), pageNumber, "alltimeleaderboard");
            }
        } else if (apiTag.equalsIgnoreCase("weeklyleaderboard")) {
            ArrayList<LeaderBoardModel> leaderBoardModels = LeaderBoardModel.getLeaderboardList(jsonElement);

            rankingLogic(leaderBoardModels, 1);
            setAdapter(leaderBoardModels, 1);
        } else if (apiTag.equalsIgnoreCase("monthlyleaderboard")) {
            ArrayList<LeaderBoardModel> leaderBoardModels = LeaderBoardModel.getLeaderboardList(jsonElement);

            rankingLogic(leaderBoardModels, 2);
            setAdapter(leaderBoardModels, 2);
        } else if (apiTag.equalsIgnoreCase("alltimeleaderboard")) {
            ArrayList<LeaderBoardModel> leaderBoardModels = LeaderBoardModel.getLeaderboardList(jsonElement);

            rankingLogic(leaderBoardModels, 3);
            setAdapter(leaderBoardModels, 3);
        }
    }

    private void setAdapter(ArrayList<LeaderBoardModel> leaderBoardModels, int which) {

        if (isChanged) {
            isChanged = false;
            this.leaderBoardModelsFinal.clear();
        }
        this.leaderBoardModelsFinal.addAll(leaderBoardModels);

        if (adapterLeaderboardUsers == null) {
            adapterLeaderboardUsers = new AdapterLeaderboardUsers(this, leaderBoardModelsFinal, which, tabsViewUsers.getPosition() == 0);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapterLeaderboardUsers);
        } else {
            adapterLeaderboardUsers.which = which;
            adapterLeaderboardUsers.notifyDataSetChanged();
        }

        if (leaderBoardModels.size() == Commons.pageRecordSize) {
            isLastPage = false;
            isLoading = false;
        }

        if (scrollView.getVisibility() == View.GONE) {
            scrollView.setVisibility(View.VISIBLE);
        }
    }

    private void rankingLogic(ArrayList<LeaderBoardModel> leaderBoardModels, int which) {
        boolean first = false, second = false, third = false;
        String score1 = "0", score2 = "0", score3 = "0";
        for (int i = 0; i < leaderBoardModels.size(); i++) {

            String currentRank = "0";
            if (which == 1) {
                currentRank = leaderBoardModels.get(i).current_weekly_rank;
            } else if (which == 2) {
                currentRank = leaderBoardModels.get(i).current_monthly_rank;
            } else {
                currentRank = leaderBoardModels.get(i).current_all_time_rank;
            }

            if (currentRank.equalsIgnoreCase("1")) {
                first = true;
                score1 = leaderBoardModels.get(i).co2consumption;
                userModel1 = leaderBoardModels.get(i).user;
            } else if (currentRank.equalsIgnoreCase("2")) {
                second = true;
                score2 = leaderBoardModels.get(i).co2consumption;
                userModel2 = leaderBoardModels.get(i).user;
            } else if (currentRank.equalsIgnoreCase("3")) {
                third = true;
                score3 = leaderBoardModels.get(i).co2consumption;
                userModel3 = leaderBoardModels.get(i).user;
            }

            if (first && second && third) {
                setTopUsers(score1, score2, score3);
                break;
            }
        }
    }

    private void setTopUsers(String score1, String score2, String score3) {

        if (userModel1 != null) {
            firstRankUserName.setText(userModel1.username);
            try {
                double value = round(Double.parseDouble(score1), 2) /*< 0 ? 0 : round(Double.parseDouble(score1), 2)*/;
                firstScoreTextView.setText(value + "kg");
            } catch (NumberFormatException numberFormatException) {
                numberFormatException.printStackTrace();
                firstScoreTextView.setText("0");
            }

            Glide.with(this).load(userModel1.profile_image).placeholder(R.drawable.default_user).into(oneImageView);
        }

        if (userModel2 != null) {
            secondRankUserName.setText(userModel2.username);
            try {
                double value = round(Double.parseDouble(score2), 2) /*< 0 ? 0 : round(Double.parseDouble(score2), 2)*/;
                secondScoreTextView.setText(value + "kg");
            } catch (NumberFormatException numberFormatException) {
                numberFormatException.printStackTrace();
                secondScoreTextView.setText("0");
            }
            Glide.with(this).load(userModel2.profile_image).placeholder(R.drawable.default_user).into(secondserImageView);
        }

        if (userModel3 != null) {
            thirdRankUserName.setText(userModel3.username);
            try {
                double value = round(Double.parseDouble(score3), 2) /*< 0 ? 0 : round(Double.parseDouble(score3), 2)*/;
                thirdScoreTextView.setText(value + "kg");
            } catch (NumberFormatException numberFormatException) {
                numberFormatException.printStackTrace();
                thirdScoreTextView.setText("0");
            }
            Glide.with(this).load(userModel3.profile_image).placeholder(R.drawable.default_user).into(thirdserImageView);
        }

        oneImageView.setOnClickListener(view -> {
            if (userModel1 != null) {
                goToProfile(userModel1.id);
            }
        });

        secondserImageView.setOnClickListener(view -> {
            if (userModel2 != null) {
                goToProfile(userModel2.id);
            }
        });

        thirdserImageView.setOnClickListener(view -> {
            if (userModel3 != null) {
                goToProfile(userModel3.id);
            }
        });
    }

    private void reset() {
        isChanged = true;
        isLastPage = true;
        isLoading = true;
        pageNumber = 1;
    }

    public void showFlightDialogForLeaderboard() {
        BottomSheetDialog changePwBottomSheet = new BottomSheetDialog(this, R.style.DialogStyle);
        changePwBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);

        View bottomSheetView = getLayoutInflater().inflate(R.layout.dialog_leaderboard, null);
        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        closeImageView.setOnClickListener(view -> {
            changePwBottomSheet.dismiss();
        });

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }

    private void goToProfile(int id) {
        Intent intent = new Intent(this, OtherUserProfileScreen.class);
        intent.putExtra("userId", id);
        startActivity(intent);
    }
}