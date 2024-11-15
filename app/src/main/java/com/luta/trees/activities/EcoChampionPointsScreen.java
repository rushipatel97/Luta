package com.luta.trees.activities;

import static com.luta.trees.utils.Commons.redeemEcoChampApi;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.RedemOptionModel;
import com.luta.trees.models.ResourcesItemModel;
import com.luta.trees.models.UserModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;
import com.skydoves.progressview.ProgressView;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;

public class EcoChampionPointsScreen extends BaseActivity implements ResponseInterface {
    private RelativeLayout relCommunityHub;
    private RelativeLayout relQuizzes;
    private RelativeLayout relChallenges;
    private RelativeLayout relScoreSurvey;
    private TextView communityHubSubTitleTv;
    private TextView totalMonthlyDrawPointTv;
    private TextView quizzesSubTitleTv;
    private TextView challengesSubTitleTv;
    private TextView totalEarnPointsValueTv;
    private TextView surveySubTitleTv;
    private TextView totalPointTv;
    private TextView prizeTv;
    private TextView noDataFound;
    private TextView totalRedemPointTv;
    private TextView nextButton;
    private TextView headerTitleTv;
    private RelativeLayout totalEarnPointsLayout;
    private LinearLayout berometerLayout;
    private ProgressView progressView1;
    private int totalPoints = 0;
    private int totalEarendPoints = 0;
    private int monthlyDrawMinValue = 0;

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
        relScoreSurvey = findViewById(R.id.relScoreSurvey);
        communityHubSubTitleTv = findViewById(R.id.communityHubSubTitleTv);
        quizzesSubTitleTv = findViewById(R.id.quizzesSubTitleTv);
        challengesSubTitleTv = findViewById(R.id.challengesSubTitleTv);
        surveySubTitleTv = findViewById(R.id.surveySubTitleTv);
        totalPointTv = findViewById(R.id.totalPointTv);
        totalRedemPointTv = findViewById(R.id.totalRedemPointTv);
        noDataFound = findViewById(R.id.noDataFound);
        totalEarnPointsLayout = findViewById(R.id.totalEarnPointsLayout);
        totalEarnPointsValueTv = findViewById(R.id.totalEarnPointsValueTv);
        totalMonthlyDrawPointTv = findViewById(R.id.totalMonthlyDrawPointTv);
        progressView1 = findViewById(R.id.progressView1);
        headerTitleTv = findViewById(R.id.headerTitleTv);
        berometerLayout = findViewById(R.id.berometerLayout);
        prizeTv = findViewById(R.id.prizeTv);

        backIcon.setOnClickListener(v -> {
            finish();
        });

        nextButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, RedeemGHGCoins.class);
            intent.putExtra("isFromEcoChampion", true);
            startActivityForResult(intent, 114);
        });
        ImageView infoIcon = findViewById(R.id.infoIcon);
        infoIcon.setOnClickListener(view -> showBottomDialog());
    }

    private void showBottomDialog() {
        BottomSheetDialog changePwBottomSheet = new BottomSheetDialog(this, R.style.DialogStyle);
        changePwBottomSheet.getBehavior().setState(BottomSheetBehavior.STATE_EXPANDED);

        View bottomSheetView = getLayoutInflater().inflate(R.layout.dialog_eco_champion, null);
        ImageView closeImageView = bottomSheetView.findViewById(R.id.closeImageView);
        TextView quizzesInfoTv = bottomSheetView.findViewById(R.id.quizzesInfoTv);
        closeImageView.setOnClickListener(view -> changePwBottomSheet.dismiss());
        String quizText =
                getString(R.string.str_nbsp_nbsp_nbsp_1_50_users_100_points_for_right_answer_and_25_points_for_wrong_answer_br2) +
                        getString(R.string.str_nbsp_nbsp_nbsp_51_100_users_95_points_for_the_right_answer_and_23_points_for_wrong_answer_br2) +
                        getString(R.string.str_nbsp_nbsp_nbsp_101_250_users_right_answer_90_points_for_right_answer_and_21_points_for_wrong_answer_br2) +
                        getString(R.string.str_nbsp_nbsp_nbsp_251_500_85_points_for_right_answer_and_19_points_for_wrong_answer_br2) +
                        getString(R.string.str_nbsp_nbsp_nbsp_501_and_above_users_80_points_for_right_answer_and_17_points_for_wrong_answer_br2);

        quizzesInfoTv.setText(Html.fromHtml(quizText));

        if (Commons.isEcoShiftEnable()) {
            TextView challngesInfoTv = bottomSheetView.findViewById(R.id.challngesInfoTv);
            TextView titleTextView = bottomSheetView.findViewById(R.id.titleTextView);
            titleTextView.setText(getResources().getString(R.string.str_eco_point_popup_title_eco_shift));
            TextView challengesTextView = bottomSheetView.findViewById(R.id.challengesTextView);
            challengesTextView.setText(getResources().getString(R.string.str_survey));
            challngesInfoTv.setText(getResources().getString(R.string.str_survey_in_popup_text));
        }

        changePwBottomSheet.setCancelable(true);
        changePwBottomSheet.setContentView(bottomSheetView);
        changePwBottomSheet.show();
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getProfile")) {
            UserModel userModel = UserModel.getUserModel(jsonElement);
            if (userModel != null) {
                totalEarendPoints = 0;
                relCommunityHub.setVisibility(View.VISIBLE);
                relQuizzes.setVisibility(View.VISIBLE);
                if (Commons.isEcoShiftEnable()) {
                    relScoreSurvey.setVisibility(View.VISIBLE);
                } else {
                    relChallenges.setVisibility(View.VISIBLE);
                }

                if (userModel.emulative_score != 0) {
                    totalEarendPoints = totalEarendPoints + userModel.emulative_score;
                    String message = getResources().getString(R.string.str_earn_points, String.valueOf(userModel.emulative_score));
                    communityHubSubTitleTv.setText(message);
                } else {
                    String message = getResources().getString(R.string.str_earn_points, "0");
                    communityHubSubTitleTv.setText(message);
                }
                if (Commons.isEcoShiftEnable()) {
                    if (userModel.contest_score != 0 || userModel.knowledge_test_score != 0) {
                        totalEarendPoints = totalEarendPoints + userModel.contest_score + userModel.knowledge_test_score;
                        String message = getResources().getString(R.string.str_earn_points, String.valueOf(userModel.contest_score + userModel.knowledge_test_score));
                        quizzesSubTitleTv.setText(message);
                    } else {
                        String message = getResources().getString(R.string.str_earn_points, "0");
                        quizzesSubTitleTv.setText(message);
                    }
                } else {
                    if (userModel.contest_score != 0) {
                        totalEarendPoints = totalEarendPoints + userModel.contest_score;
                        String message = getResources().getString(R.string.str_earn_points, String.valueOf(userModel.contest_score));
                        quizzesSubTitleTv.setText(message);
                    } else {
                        String message = getResources().getString(R.string.str_earn_points, "0");
                        quizzesSubTitleTv.setText(message);
                    }
                }


                if (Commons.isEcoShiftEnable()) {
                    if (userModel.survey_score != 0) {
                        totalEarendPoints = totalEarendPoints + userModel.survey_score;
                        String message = getResources().getString(R.string.str_earn_points, String.valueOf(userModel.survey_score));
                        surveySubTitleTv.setText(message);
                    } else {
                        String message = getResources().getString(R.string.str_earn_points, "0");
                        surveySubTitleTv.setText(message);
                    }

                } else {
                    if (userModel.challenge_score != 0) {
                        totalEarendPoints = totalEarendPoints + userModel.challenge_score;
                        String message = getResources().getString(R.string.str_earn_points, String.valueOf(userModel.challenge_score));
                        challengesSubTitleTv.setText(message);
                    } else {
                        String message = getResources().getString(R.string.str_earn_points, "0");
                        challengesSubTitleTv.setText(message);
                    }
                }

                totalPoints = userModel.total_score;
                totalPointTv.setVisibility(View.VISIBLE);
                totalRedemPointTv.setVisibility(View.VISIBLE);
                totalEarnPointsLayout.setVisibility(View.VISIBLE);
                totalEarnPointsValueTv.setText("" + totalEarendPoints);
                NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);

                // Format the number
                String formattedTotalScore = numberFormat.format(userModel.total_score);
                String formattedRedemScore = numberFormat.format(userModel.redem_score);

                String message = getResources().getString(R.string.str_total_available_points, formattedTotalScore);
                String message2 = getResources().getString(R.string.str_total_redeemded_points, formattedRedemScore);
                totalPointTv.setText(message);
                totalRedemPointTv.setText(message2);
                getRedemOption(this, redeemEcoChampApi);

            } else {
                noDataFound.setVisibility(View.VISIBLE);
            }

        } else if (apiTag.equalsIgnoreCase(redeemEcoChampApi)) {
            ArrayList<RedemOptionModel> redemOptionModels = RedemOptionModel.redemOptionModels(jsonElement);
            monthlyDrawMinValue = getMinGhgCoin(redemOptionModels);
            String prize = getPrize(redemOptionModels);
            if (monthlyDrawMinValue == 0) {
                berometerLayout.setVisibility(View.GONE);
                headerTitleTv.setVisibility(View.GONE);
                prizeTv.setVisibility(View.GONE);
            } else {
                berometerLayout.setVisibility(View.VISIBLE);
                headerTitleTv.setVisibility(View.VISIBLE);
                prizeTv.setVisibility(View.VISIBLE);

                totalMonthlyDrawPointTv.setText("" + monthlyDrawMinValue);
                prizeTv.setText(getResources().getString(R.string.str_prize) + ":- " + prize);

                if (monthlyDrawMinValue > totalPoints) {
                    progressView1.setLabelText("" + totalPoints);
                    int progress = (totalPoints * 100) / monthlyDrawMinValue;
                    progressView1.setProgress(progress);

                    int remainPoints = monthlyDrawMinValue - totalPoints;
                    String message = getResources().getString(R.string.str_required_eco_champ_points, String.valueOf(remainPoints));
                    headerTitleTv.setText(message);
                } else {
                    headerTitleTv.setText(getResources().getString(R.string.str_enough_points_monthly_draw));
                    progressView1.setLabelText("" + monthlyDrawMinValue);
                    int progress = 100;
                    progressView1.setProgress(progress);
                }
            }

        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 114 && resultCode == RESULT_OK) {
            setResult(RESULT_OK);
            finish();
        }
    }

    public static int getMinGhgCoin(ArrayList<RedemOptionModel> list) {
        int minGhgCoin = Integer.MAX_VALUE;
        boolean isMatchData = false;
        for (RedemOptionModel item : list) {
            if (item.type.equalsIgnoreCase("1")) {
                minGhgCoin = Math.min(minGhgCoin, item.ghg_coins);
                isMatchData = true;
            }
        }
        if (!isMatchData) {
            return 0;
        }
        return minGhgCoin;
    }

    public static String getPrize(ArrayList<RedemOptionModel> list) {
        int minGhgCoin = Integer.MAX_VALUE;
        boolean isMatchData = false;
        String prize = "";
        for (RedemOptionModel item : list) {
            if (item.type.equalsIgnoreCase("1")) {
                minGhgCoin = Math.min(minGhgCoin, item.ghg_coins);
                prize = item.prize;
                isMatchData = true;
            }
        }
        if (!isMatchData) {
            return "";
        }
        return prize;
    }
}