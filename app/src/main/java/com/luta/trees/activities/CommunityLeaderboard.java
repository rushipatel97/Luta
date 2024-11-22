package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.getSystemLanguage;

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
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterBranchesLeaderboard;
import com.luta.trees.adapters.AdapterCommunityLeaderboardUsers;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.BranchModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

public class CommunityLeaderboard extends BaseActivity implements ResponseInterface {

    private RecyclerView recyclerView;
    private RecyclerView recyclerView2;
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
    private NestedScrollView scrollView;
    private SegmentedButtonGroup tabsView;
    private SegmentedButtonGroup tabsViewUsers;

    public int pageNumber = 1;
    private boolean isLoading = true;
    private boolean isLastPage = true;
    private ArrayList<UserModel> leaderBoardModelsFinal = new ArrayList<>();
    private ArrayList<BranchModel> branchModels = new ArrayList<>();
    private AdapterCommunityLeaderboardUsers adapterLeaderboardUsers;
    private AdapterBranchesLeaderboard adapterBranchesLeaderboard;
    private boolean isChanged = true;

    private CircleImageView userImageView;
    private TextView rankChangeTextView;
    private TextView userNameTextView;
    private TextView followersTextView;
    private TextView rankingsTextView;
    private TextView noDataFoundTv;
    private RelativeLayout nodataRelativeLayout;
    private TextView noRankingTextView;
    private RelativeLayout relativeUser;
    private int groupId = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.community_leaderboard_v1);

        groupId = getIntent().getIntExtra("groupId", 0);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        scrollView = findViewById(R.id.scrollView);

        firstRankUserName = findViewById(R.id.firstRankUserName);
        secondRankUserName = findViewById(R.id.secondRankUserName);
        thirdRankUserName = findViewById(R.id.thirdRankUserName);
        noDataFoundTv = findViewById(R.id.noDataFoundTv);
        noDataFoundTv.setVisibility(View.GONE);

        thirdScoreTextView = findViewById(R.id.thirdScoreTextView);
        firstScoreTextView = findViewById(R.id.firstScoreTextView);
        secondScoreTextView = findViewById(R.id.secondScoreTextView);

        oneImageView = findViewById(R.id.oneImageView);
        secondserImageView = findViewById(R.id.secondserImageView);
        thirdserImageView = findViewById(R.id.thirdserImageView);

        tabsView = findViewById(R.id.tabsView);
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView2 = findViewById(R.id.recyclerView2);
        tabsViewUsers = findViewById(R.id.tabsViewUsers);

        relativeUser = findViewById(R.id.relativeUser);
        userImageView = findViewById(R.id.userImageView);
        userNameTextView = findViewById(R.id.userNameTextView);
        followersTextView = findViewById(R.id.followersTextView);
        rankingsTextView = findViewById(R.id.rankingsTextView);
        rankChangeTextView = findViewById(R.id.rankChangeTextView);
        nodataRelativeLayout = findViewById(R.id.nodataRelativeLayout);
        noRankingTextView = findViewById(R.id.noRankingTextView);

        ImageView infoIcon = findViewById(R.id.infoIcon);
        ImageView searchIcon = findViewById(R.id.searchIcon);

        infoIcon.setOnClickListener(view -> showFlightDialogForLeaderboard());

        ImageView groupsImageView = findViewById(R.id.groupsImageView);
        groupsImageView.setVisibility(View.GONE);

        if (Commons.isEcoShiftEnable()) {
            tabsViewUsers.setVisibility(View.GONE);
        }

        String systemLanguage = getSystemLanguage();
        if (systemLanguage.equalsIgnoreCase("fr")) {
            int heightInPixels = Commons.dpToPixels(80, this);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) nodataRelativeLayout.getLayoutParams();
            layoutParams.height = heightInPixels;
            nodataRelativeLayout.setLayoutParams(layoutParams);
        }
        groupsImageView.setOnClickListener(view -> {
            UserModel userModel = getIntent().getParcelableExtra("userModel");
            Intent intent = new Intent(this, GroupsListingScreen.class);
            intent.putExtra("isCommunity", true);
            if (userModel != null) {
                intent.putExtra("userModel", userModel);
            }
            startActivity(intent);
        });

        searchIcon.setOnClickListener(view -> {
            Intent intent = new Intent(this, SearchLeaderboardScreenV1.class);
            intent.putExtra("leaderboardType", tabsView.getPosition());
            intent.putExtra("isCommunity", true);
            intent.putExtra("fk_group_id", groupId);
            startActivity(intent);
        });

        tabsView.setOnPositionChangedListener(position -> {
            reset();
            if (position == 0) {
                getCommunityUserleaderboardrank(this, "userRank");
            } else {
                apicall();
            }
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

        getCommunityUserleaderboardrank(this, "userRank");
        //apicall();
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("userRank")) {

            ArrayList<UserModel> userLeaderBoardModels = UserModel.getUserModelList(jsonElement);

            if (userLeaderBoardModels.size() > 0) {

                UserModel userLeaderBoardModel = userLeaderBoardModels.get(0);
                noRankingTextView.setVisibility(View.GONE);
                nodataRelativeLayout.setVisibility(View.VISIBLE);

                rankingsTextView.setText(userLeaderBoardModel.rank + "");

                userNameTextView.setText(userLeaderBoardModel.full_name);
                Glide.with(this).load(userLeaderBoardModel.profile_image).placeholder(R.drawable.default_user).into(userImageView);
                followersTextView.setText(userLeaderBoardModel.UserFollowersInfo + getResources().getString(R.string.str_followers3));
                rankChangeTextView.setText(userLeaderBoardModel.emulative_score + "");

                /*int rank = userLeaderBoardModel.current_rank - userLeaderBoardModel.previous_rank;
                rankChangeTextView.setText(round(userLeaderBoardModel.co2consumption, 1) + getString(R.string.kg));

                if (rank > 0) {
                    rankwhite.setImageDrawable(getResources().getDrawable(R.drawable.rankup));
                } else if (rank < 0) {
                    rankwhite.setImageDrawable(getResources().getDrawable(R.drawable.rankdown));
                } else {
                    rankwhite.setImageDrawable(getResources().getDrawable(R.drawable.rankwhite));
                }*/

            } else {
                noRankingTextView.setVisibility(View.VISIBLE);
                nodataRelativeLayout.setVisibility(View.GONE);

                rankingsTextView.setText("NA");
                userNameTextView.setText("-");
                rankChangeTextView.setText("-");

                Glide.with(this).load("").placeholder(R.drawable.default_user).into(userImageView);
                followersTextView.setText(getResources().getString(R.string.str_0_followers));
            }
            apicall();
        } else if (apiTag.equalsIgnoreCase("alltimeleaderboard")) {

            relativeUser.setVisibility(View.GONE);

            ArrayList<UserModel> leaderBoardModels = UserModel.getUserModelList(jsonElement);

            if (leaderBoardModels.isEmpty()) {
                noDataFoundTv.setVisibility(View.VISIBLE);
            } else {
                noDataFoundTv.setVisibility(View.GONE);
            }

            setAdapter(leaderBoardModels, 1);
        } else if (apiTag.equalsIgnoreCase("weeklyleaderboard")) {

            relativeUser.setVisibility(View.GONE);

            ArrayList<BranchModel> leaderBoardModels = BranchModel.getBranches(jsonElement);
            setBranchAdapter(leaderBoardModels, 2);
        } else if (apiTag.equalsIgnoreCase("monthlyleaderboard")) {
            relativeUser.setVisibility(View.VISIBLE);

            ArrayList<UserModel> leaderBoardModels = UserModel.getUserModelList(jsonElement);
            if (leaderBoardModels.isEmpty()) {
                noDataFoundTv.setVisibility(View.VISIBLE);
            } else {
                noDataFoundTv.setVisibility(View.GONE);
            }

            setAdapter(leaderBoardModels, 3);
        }
    }

    private void setAdapter(ArrayList<UserModel> leaderBoardModels, int which) {

        recyclerView2.setVisibility(View.GONE);
        recyclerView.setVisibility(View.VISIBLE);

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
            } else {
                rankingLogic(leaderBoardModels);
                leaderBoardModelsFinal.clear();
            }
        }

        if (adapterLeaderboardUsers == null) {
            adapterLeaderboardUsers = new AdapterCommunityLeaderboardUsers(this, leaderBoardModelsFinal, which);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapterLeaderboardUsers);
        } else {
            adapterLeaderboardUsers.which = which;
            if (oldPos > -1 && newPos > oldPos) {
                adapterLeaderboardUsers.notifyItemRangeChanged(oldPos, newPos);
            } else {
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

    private void setBranchAdapter(ArrayList<BranchModel> leaderBoardModels, int which) {
        recyclerView2.setVisibility(View.VISIBLE);
        recyclerView.setVisibility(View.GONE);

        if (isChanged) {
            isChanged = false;
            this.branchModels.clear();
        }
        this.branchModels.addAll(leaderBoardModels);

        if (pageNumber == 1) {
            if (branchModels.size() > 3) {
                rankingLogicBranch(leaderBoardModels);
                branchModels.subList(0, 3).clear();
            } else {
                rankingLogicBranch(leaderBoardModels);
                branchModels.clear();
            }
        }

        if (adapterBranchesLeaderboard == null) {
            adapterBranchesLeaderboard = new AdapterBranchesLeaderboard(this, branchModels, which);
            recyclerView2.setLayoutManager(new LinearLayoutManager(this));
            recyclerView2.setAdapter(adapterBranchesLeaderboard);
        } else {
            adapterBranchesLeaderboard.which = which;
            adapterBranchesLeaderboard.notifyDataSetChanged();
        }

        if (leaderBoardModels.size() == Commons.pageRecordSize) {
            isLastPage = false;
            isLoading = false;
        }

        if (scrollView.getVisibility() == View.GONE) {
            scrollView.setVisibility(View.VISIBLE);
        }
    }

    private void rankingLogic(ArrayList<UserModel> leaderBoardModels) {

        setFirstUser(null, "", "");
        setSecondUser(null, "", "");
        setThirdUser(null, "", "");

        for (int i = 0; i < leaderBoardModels.size(); i++) {
            if (i == 0) {
                setFirstUser(leaderBoardModels.get(i), String.valueOf(leaderBoardModels.get(i).emulative_score), "");
            } else if (i == 1) {
                setSecondUser(leaderBoardModels.get(i), String.valueOf(leaderBoardModels.get(i).emulative_score), "");
            } else if (i == 2) {
                setThirdUser(leaderBoardModels.get(i), String.valueOf(leaderBoardModels.get(i).emulative_score), "");
            }
            if (i == 2) {
                break;
            }
        }
    }

    private void rankingLogicBranch(ArrayList<BranchModel> leaderBoardModels) {

        setFirstUser(null, "", "");
        setSecondUser(null, "", "");
        setThirdUser(null, "", "");

        for (int i = 0; i < leaderBoardModels.size(); i++) {
            if (i == 0) {
                setFirstUser(null, String.valueOf(leaderBoardModels.get(i).totalpoint), leaderBoardModels.get(i).name);
            } else if (i == 1) {
                setSecondUser(null, String.valueOf(leaderBoardModels.get(i).totalpoint), leaderBoardModels.get(i).name);
            } else if (i == 2) {
                setThirdUser(null, String.valueOf(leaderBoardModels.get(i).totalpoint), leaderBoardModels.get(i).name);
            }
            if (i == 2) {
                break;
            }
        }
    }

    private void setFirstUser(UserModel userModel, String score, String branchName) {
        this.userModel1 = userModel;
        if (userModel1 != null) {
            if (userModel1.is_private.equalsIgnoreCase("1")) {
                firstRankUserName.setText(getResources().getString(R.string.str_private_user));
            } else {
                firstRankUserName.setText(userModel1.full_name);
            }

            try {
                firstScoreTextView.setText(score);
            } catch (NumberFormatException numberFormatException) {
                numberFormatException.printStackTrace();
                firstScoreTextView.setText("0");
            }

            Glide.with(this).load(userModel1.profile_image).placeholder(R.drawable.default_user).into(oneImageView);
        } else {
            Glide.with(this).load("").placeholder(R.drawable.default_user).into(oneImageView);

            if (!branchName.equalsIgnoreCase("")) {
                firstRankUserName.setText(branchName);
            } else {
                firstRankUserName.setText("");
            }
            if (!score.equalsIgnoreCase("") && !score.equalsIgnoreCase("0")) {
                firstScoreTextView.setText(score);
            } else {
                firstScoreTextView.setText("");
            }
        }
    }

    private void setSecondUser(UserModel userModel, String score, String branchName) {
        this.userModel2 = userModel;
        if (userModel2 != null) {
            if (userModel2.is_private.equalsIgnoreCase("1")) {
                secondRankUserName.setText(getResources().getString(R.string.str_private_user));
            } else {
                secondRankUserName.setText(userModel2.full_name);
            }

            try {
                secondScoreTextView.setText(score);
            } catch (NumberFormatException numberFormatException) {
                numberFormatException.printStackTrace();
                secondScoreTextView.setText("0");
            }
            Glide.with(this).load(userModel2.profile_image).placeholder(R.drawable.default_user).into(secondserImageView);
        } else {
            Glide.with(this).load("").placeholder(R.drawable.default_user).into(secondserImageView);
            if (!branchName.equalsIgnoreCase("")) {
                secondRankUserName.setText(branchName);
            } else {
                secondRankUserName.setText("");
            }
            if (!score.equalsIgnoreCase("") && !score.equalsIgnoreCase("0")) {
                secondScoreTextView.setText(score);
            } else {
                secondScoreTextView.setText("");
            }
        }
    }

    private void setThirdUser(UserModel userModel, String score, String branchName) {
        this.userModel3 = userModel;
        if (userModel3 != null) {
            if (userModel3.is_private.equalsIgnoreCase("1")) {
                thirdRankUserName.setText(getResources().getString(R.string.str_private_user));
            } else {
                thirdRankUserName.setText(userModel3.full_name);
            }

            try {
                thirdScoreTextView.setText(score);
            } catch (NumberFormatException numberFormatException) {
                numberFormatException.printStackTrace();
                thirdScoreTextView.setText("0");
            }
            Glide.with(this).load(userModel3.profile_image).placeholder(R.drawable.default_user).into(thirdserImageView);
        } else {
            Glide.with(this).load("").placeholder(R.drawable.default_user).into(thirdserImageView);
            if (!branchName.equalsIgnoreCase("")) {
                thirdRankUserName.setText(branchName);
            } else {
                thirdRankUserName.setText("");
            }
            if (!score.equalsIgnoreCase("") && !score.equalsIgnoreCase("0")) {
                thirdScoreTextView.setText(score);
            } else {
                thirdScoreTextView.setText("");
            }
        }
    }

    private void reset() {
        isChanged = true;
        isLastPage = true;
        isLoading = true;
        pageNumber = 1;
        noDataFoundTv.setVisibility(View.GONE);
    }

    public void showFlightDialogForLeaderboard() {
        BottomSheetDialog changePwBottomSheet = new BottomSheetDialog(this, R.style.DialogStyle);
        changePwBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);

        View bottomSheetView = getLayoutInflater().inflate(R.layout.dialog_community_leaderboard, null);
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
            getEveryone(this, pageNumber, groupId, tabsViewUsers.getPosition(), "monthlyleaderboard");
        }/* else if (tabsView.getPosition() == 1) {
            getBranchesLeaderboard(this, pageNumber, "weeklyleaderboard");
        }*/ else if (tabsView.getPosition() == 1) {
            getIndividuals(this, pageNumber, groupId, tabsViewUsers.getPosition(), "alltimeleaderboard");
        }
    }
}