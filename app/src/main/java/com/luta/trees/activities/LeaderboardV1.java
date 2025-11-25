package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.UsergetApi;
import static com.luta.trees.utils.Commons.getSystemLanguage;
import static com.luta.trees.utils.Commons.round;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.addisonelliott.segmentedbutton.SegmentedButton;
import com.addisonelliott.segmentedbutton.SegmentedButtonGroup;
import com.bumptech.glide.Glide;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterLeaderboardUsers;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.LeaderBoardModel;
import com.luta.trees.models.UserLeaderBoardModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

public class LeaderboardV1 extends BaseActivity implements ResponseInterface {

    private RecyclerView recyclerView;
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
    private SegmentedButton allTimeSegmented;
    private RelativeLayout nodataRelativeLayout, relativeUser;
    private TextView noRankingTextView;
    private SegmentedButtonGroup tabsView;

    public int pageNumber = 1;
    private boolean isLoading = true;
    private boolean isLastPage = true;
    private ArrayList<LeaderBoardModel> leaderBoardModelsFinal = new ArrayList<>();
    private AdapterLeaderboardUsers adapterLeaderboardUsers;
    private boolean isChanged = true;
    private boolean isNotification = true;
    private int groupId = 0;
    private UserModel userModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.leaderboard_v1);

        groupId = getIntent().getIntExtra("groupId", 0);
        isNotification = getIntent().getBooleanExtra("isNotification", false);
        userModel = getIntent().getParcelableExtra("userModel");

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
        allTimeSegmented = findViewById(R.id.allTimeSegmented);
        relativeUser = findViewById(R.id.relativeUser);

        ImageView infoIcon = findViewById(R.id.infoIcon);
        ImageView searchIcon = findViewById(R.id.searchIcon);
        ImageView groupsImageView = findViewById(R.id.groupsImageView);
        groupsImageView.setVisibility(View.GONE);
        if (Commons.isLutaDemoEnable()) {
            if (LutaPreferences.getInstance().hasCustomAppColor()) {
                int backgroundColor = LutaPreferences.getInstance().getAppColor(this);
                relativeUser.setBackgroundTintList(ColorStateList.valueOf(backgroundColor));
                tabsView.setSelectedBackground(backgroundColor);
                tabsViewUsers.setSelectedBackground(backgroundColor);
            }
        }
        infoIcon.setOnClickListener(view -> showFlightDialogForLeaderboard());
        String systemLanguage = getSystemLanguage();
        if (systemLanguage.equalsIgnoreCase("fr")) {
            int heightInPixels = Commons.dpToPixels(80, this);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) nodataRelativeLayout.getLayoutParams();
            layoutParams.height = heightInPixels;
            nodataRelativeLayout.setLayoutParams(layoutParams);

            int heightInPixels2 = Commons.dpToPixels(50, this);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) tabsView.getLayoutParams();
            layoutParams2.height = heightInPixels2;
            tabsView.setLayoutParams(layoutParams2);
        }

        groupsImageView.setOnClickListener(view -> {
            Intent intent = new Intent(this, GroupsListingScreen.class);
            if (userModel != null) {
                intent.putExtra("userModel", userModel);
            }
            startActivity(intent);
        });

        searchIcon.setOnClickListener(view -> {
            Intent intent = new Intent(this, SearchLeaderboardScreenV1.class);
            intent.putExtra("leaderboardType", tabsView.getPosition());
            intent.putExtra("showRank", tabsViewUsers.getPosition() == 0);
            startActivity(intent);
        });

        tabsView.setOnPositionChangedListener(position -> {
            reset();
            getUserleaderboardrank(this, tabsView.getPosition(), "userRank");
        });

        tabsViewUsers.setOnPositionChangedListener(position -> {
            reset();
            apicall();
        });

        oneImageView.setOnClickListener(view -> {
            if (userModel1 != null) {
                goToProfile(userModel1.id, userModel1.isUserBlockByYou);
            }
        });

        secondserImageView.setOnClickListener(view -> {
            if (userModel2 != null) {
                goToProfile(userModel2.id, userModel2.isUserBlockByYou);
            }
        });

        thirdserImageView.setOnClickListener(view -> {
            if (userModel3 != null) {
                goToProfile(userModel3.id, userModel3.isUserBlockByYou);
            }
        });

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            scrollView.setOnScrollChangeListener((View.OnScrollChangeListener) (view, scrollX, scrollY, oldScrollX, oldScrollY) -> {

                View lastChild = scrollView.getChildAt(scrollView.getChildCount() - 1);
                if (lastChild != null) {

                    if ((scrollY >= (lastChild.getMeasuredHeight() - scrollView.getMeasuredHeight())) && scrollY > oldScrollY && !isLoading && !isLastPage) {
                        isLastPage = true;
                        isLoading = true;
                        pageNumber = pageNumber + 1;

                        apicall();
                    }
                }
            });
        }

        if (isNotification){
            int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
            getUserDetailsById(this, userId, UsergetApi);
        }else{
            getUserleaderboardrank(this, tabsView.getPosition(), "userRank");
        }
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(UsergetApi)) {
            userModel = UserModel.getUserModel(jsonElement);
            getUserleaderboardrank(this, tabsView.getPosition(), "userRank");
        }else if (apiTag.equalsIgnoreCase("userRank")) {

            UserLeaderBoardModel userLeaderBoardModel = UserLeaderBoardModel.getUserLeaderboard(jsonElement);

            if (userLeaderBoardModel != null) {

                noRankingTextView.setVisibility(View.GONE);
                nodataRelativeLayout.setVisibility(View.VISIBLE);

                rankingsTextView.setText(userLeaderBoardModel.current_rank + "");
                int rank = userLeaderBoardModel.current_rank - userLeaderBoardModel.previous_rank;
                rankChangeTextView.setText(round(userLeaderBoardModel.co2consumption, 1) + getString(R.string.kg));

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

            if (userModel != null) {
                userNameTextView.setText(userModel.full_name);
                Glide.with(this).load(userModel.profile_image).placeholder(R.drawable.default_user).into(userImageView);
                followersTextView.setText(userModel.UserFollowersInfo + getResources().getString(R.string.str_followers3));
            } else {
                userNameTextView.setText("");
                Glide.with(this).load("").placeholder(R.drawable.default_user).into(userImageView);
                followersTextView.setText("");
            }

            apicall();
        } else if (apiTag.equalsIgnoreCase("alltimeleaderboard")) {
            ArrayList<LeaderBoardModel> leaderBoardModels = LeaderBoardModel.getLeaderboardList(jsonElement);

            setAdapter(leaderBoardModels, 1);
        } else if (apiTag.equalsIgnoreCase("weeklyleaderboard")) {
            ArrayList<LeaderBoardModel> leaderBoardModels = LeaderBoardModel.getLeaderboardList(jsonElement);

            setAdapter(leaderBoardModels, 2);
        } else if (apiTag.equalsIgnoreCase("monthlyleaderboard")) {
            ArrayList<LeaderBoardModel> leaderBoardModels = LeaderBoardModel.getLeaderboardList(jsonElement);

            setAdapter(leaderBoardModels, 3);
        }
    }

    private void setAdapter(ArrayList<LeaderBoardModel> leaderBoardModels, int which) {

        if (isChanged) {
            isChanged = false;
            this.leaderBoardModelsFinal.clear();
        }
        int oldPos = this.leaderBoardModelsFinal.size() - 1;
        int newPos = leaderBoardModels.size() - 1;
        this.leaderBoardModelsFinal.addAll(leaderBoardModels);

        if (pageNumber == 1) {
            if (leaderBoardModelsFinal.size() > 3) {
                rankingLogic(leaderBoardModels);
                leaderBoardModelsFinal.subList(0, 3).clear();
            }else{
                rankingLogic(leaderBoardModels);
                leaderBoardModelsFinal.clear();
            }
        }

        if (adapterLeaderboardUsers == null) {
            adapterLeaderboardUsers = new AdapterLeaderboardUsers(this, leaderBoardModelsFinal, which, true);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapterLeaderboardUsers);
        } else {
            adapterLeaderboardUsers.which = which;
            if (oldPos > -1 && newPos > oldPos) {
                adapterLeaderboardUsers.notifyItemRangeChanged(oldPos, newPos);
            }else{
                adapterLeaderboardUsers.notifyDataSetChanged();
            }
        }

        if (leaderBoardModels.size() == Commons.pageRecordSize) {
            isLastPage = false;
            isLoading = false;
        }

        if (scrollView.getVisibility() == View.GONE) {
            scrollView.setVisibility(View.VISIBLE);
        }
    }

    private void rankingLogic(ArrayList<LeaderBoardModel> leaderBoardModels) {

        setFirstUser(null, "");
        setSecondUser(null, "");
        setThirdUser(null, "");

        for (int i = 0; i < leaderBoardModels.size(); i++) {
            if (i == 0) {
                setFirstUser(leaderBoardModels.get(i).user, leaderBoardModels.get(i).co2consumption);
            } else if (i == 1) {
                setSecondUser(leaderBoardModels.get(i).user, leaderBoardModels.get(i).co2consumption);
            } else if (i == 2) {
                setThirdUser(leaderBoardModels.get(i).user, leaderBoardModels.get(i).co2consumption);
            }
            if (i == 2) {
                break;
            }
        }
    }

    private void setFirstUser(UserModel userModel, String score) {
        this.userModel1 = userModel;
        if (userModel1 != null) {
            firstRankUserName.setText(userModel1.full_name);
            try {
                double value = round(Double.parseDouble(score), 1) /*< 0 ? 0 : round(Double.parseDouble(score1), 2)*/;
                firstScoreTextView.setText(value + getString(R.string.kg));
            } catch (NumberFormatException numberFormatException) {
                numberFormatException.printStackTrace();
                firstScoreTextView.setText("0");
            }

            Glide.with(this).load(userModel1.profile_image).placeholder(R.drawable.default_user).into(oneImageView);
        } else {
            Glide.with(this).load("").placeholder(R.drawable.default_user).into(oneImageView);
            firstRankUserName.setText("");
            firstScoreTextView.setText("");
        }
    }

    private void setSecondUser(UserModel userModel, String score) {
        this.userModel2 = userModel;
        if (userModel2 != null) {
            secondRankUserName.setText(userModel2.full_name);
            try {
                double value = round(Double.parseDouble(score), 1) /*< 0 ? 0 : round(Double.parseDouble(score2), 2)*/;
                secondScoreTextView.setText(value + getString(R.string.kg));
            } catch (NumberFormatException numberFormatException) {
                numberFormatException.printStackTrace();
                secondScoreTextView.setText("0");
            }
            Glide.with(this).load(userModel2.profile_image).placeholder(R.drawable.default_user).into(secondserImageView);
        } else {
            Glide.with(this).load("").placeholder(R.drawable.default_user).into(secondserImageView);
            secondRankUserName.setText("");
            secondScoreTextView.setText("");
        }
    }

    private void setThirdUser(UserModel userModel, String score) {
        this.userModel3 = userModel;
        if (userModel3 != null) {
            thirdRankUserName.setText(userModel3.full_name);
            try {
                double value = round(Double.parseDouble(score), 1) /*< 0 ? 0 : round(Double.parseDouble(score3), 2)*/;
                thirdScoreTextView.setText(value + getString(R.string.kg));
            } catch (NumberFormatException numberFormatException) {
                numberFormatException.printStackTrace();
                thirdScoreTextView.setText("0");
            }
            Glide.with(this).load(userModel3.profile_image).placeholder(R.drawable.default_user).into(thirdserImageView);
        } else {
            Glide.with(this).load("").placeholder(R.drawable.default_user).into(thirdserImageView);
            thirdRankUserName.setText("");
            thirdScoreTextView.setText("");
        }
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
        closeImageView.setOnClickListener(view -> changePwBottomSheet.dismiss());

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }

    private void goToProfile(int id, int isUserBlockByYou) {
        if (isUserBlockByYou != 1) {
            Intent intent = new Intent(this, OtherUserProfileScreen.class);
            intent.putExtra("userId", id);
            startActivity(intent);
        }
    }

    private void apicall() {
        if (tabsView.getPosition() == 0) {
            getalltimeleaderboard(this, tabsViewUsers.getPosition(), pageNumber, groupId, "alltimeleaderboard");
        } else if (tabsView.getPosition() == 1) {
            getweeklyleaderboard(this, tabsViewUsers.getPosition(), pageNumber, groupId, "weeklyleaderboard");
        } else if (tabsView.getPosition() == 2) {
            getmonthlyleaderboard(this, tabsViewUsers.getPosition(), pageNumber, groupId,"monthlyleaderboard");
        }
    }
}