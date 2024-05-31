package com.luta.trees.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.ResourcesItemModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

import java.util.ArrayList;

public class EcoChampionPointsScreen extends BaseActivity implements ResponseInterface {
    private RelativeLayout relCommunityHub;
    private RelativeLayout relQuizzes;
    private RelativeLayout relChallenges;
    private RelativeLayout relTreePlanted;
    private TextView communityHubSubTitleTv;
    private TextView quizzesSubTitleTv;
    private TextView challengesSubTitleTv;
    private TextView totalEarnPointsValueTv;
    private TextView treePlantedSubTitleTv;
    private TextView totalPointTv;
    private TextView noDataFound;
    private TextView totalRedemPointTv;
    private TextView nextButton;
    private RelativeLayout totalEarnPointsLayout;
    private int totalPoints = 0;
    private int totalEarendPoints = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_eco_champion_points_screen);
        init();
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        getUserDetailsById(this, userId, "getProfile");
    }

    private void init() {
        ImageView backIcon = findViewById(R.id.backIcon);
        nextButton = findViewById(R.id.nextButton);
        relCommunityHub = findViewById(R.id.relCommunityHub);
        relQuizzes = findViewById(R.id.relQuizzes);
        relChallenges = findViewById(R.id.relChallenges);
        relTreePlanted = findViewById(R.id.relTreePlanted);
        communityHubSubTitleTv = findViewById(R.id.communityHubSubTitleTv);
        quizzesSubTitleTv = findViewById(R.id.quizzesSubTitleTv);
        challengesSubTitleTv = findViewById(R.id.challengesSubTitleTv);
        treePlantedSubTitleTv = findViewById(R.id.treePlantedSubTitleTv);
        totalPointTv = findViewById(R.id.totalPointTv);
        totalRedemPointTv = findViewById(R.id.totalRedemPointTv);
        noDataFound = findViewById(R.id.noDataFound);
        totalEarnPointsLayout = findViewById(R.id.totalEarnPointsLayout);
        totalEarnPointsValueTv = findViewById(R.id.totalEarnPointsValueTv);

        backIcon.setOnClickListener(v -> {
            finish();
        });

        nextButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, RedeemGHGCoins.class);
            intent.putExtra("isFromEcoChampion", true);
            startActivity(intent);
        });
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getProfile")) {
            UserModel userModel = UserModel.getUserModel(jsonElement);
            if (userModel != null) {
                totalEarendPoints = 0;

                if (userModel.emulative_score != 0) {
                    relCommunityHub.setVisibility(View.VISIBLE);
                    totalEarendPoints = totalEarendPoints + userModel.emulative_score;
                    String message = getResources().getString(R.string.str_earn_points, String.valueOf(userModel.emulative_score));
                    communityHubSubTitleTv.setText(message);
                }
                if (userModel.contest_score != 0) {
                    totalEarendPoints = totalEarendPoints + userModel.contest_score;
                    relQuizzes.setVisibility(View.VISIBLE);
                    String message = getResources().getString(R.string.str_earn_points, String.valueOf(userModel.contest_score));
                    quizzesSubTitleTv.setText(message);
                }
                if (userModel.challenge_score != 0) {
                    totalEarendPoints = totalEarendPoints + userModel.challenge_score;
                    relChallenges.setVisibility(View.VISIBLE);
                    String message = getResources().getString(R.string.str_earn_points, String.valueOf(userModel.challenge_score));
                    challengesSubTitleTv.setText(message);
                }
               /* if (userModel.tree_plantation_score != 0) {
                    relTreePlanted.setVisibility(View.VISIBLE);
                    String message = getResources().getString(R.string.str_earn_points, String.valueOf(userModel.tree_plantation_score));
                    treePlantedSubTitleTv.setText(message);
                }*/
                if (userModel.emulative_score == 0 && userModel.contest_score == 0 && userModel.challenge_score == 0 && userModel.tree_plantation_score == 0) {
                    noDataFound.setVisibility(View.VISIBLE);
                    nextButton.setVisibility(View.GONE);
                    totalEarnPointsLayout.setVisibility(View.GONE);
                } else {
                    totalPoints = userModel.total_score;
                    totalPointTv.setVisibility(View.VISIBLE);
                    totalRedemPointTv.setVisibility(View.VISIBLE);
                    totalEarnPointsLayout.setVisibility(View.VISIBLE);
                    totalEarnPointsValueTv.setText("" + totalEarendPoints);
                    String message = getResources().getString(R.string.str_total_available_points, String.valueOf(userModel.total_score));
                    String message2 = getResources().getString(R.string.str_total_redeemded_points, String.valueOf(userModel.redem_score));
                    totalPointTv.setText(message);
                    totalRedemPointTv.setText(message2);
                }

            } else {
                noDataFound.setVisibility(View.VISIBLE);
            }

        }
    }
}