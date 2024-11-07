package com.luta.trees.activities;

import android.app.NotificationManager;
import android.content.Context;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterNotifications;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.NotificationsModel;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class ContestInstructionsScreen extends BaseActivity implements ResponseInterface {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contests_instructions);

        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

       /* TextView youHaveText= findViewById(R.id.youHaveText);

        String s = getString(R.string.str_every_quiz_has_a_start_and_end_date_br) +
                getString(R.string.str_we_will_release_1_2_questions_on_a_regular_basis_during_the_quiz_timeline_please_keep_your_notifications_on_to_stay_updated_of_the_new_questions_br) +
                getString(R.string.str_you_can_answer_all_of_the_questions_before_the_quiz_end_date_but_better_to_answer_them_as_soon_as_they_are_available_as_users_are_given_higher_points_based_on_the_order_of_attempt_see_the_points_system_below_br) +
                getString(R.string.str_every_attempt_can_be_done_only_once_and_you_will_have_1_minute_to_answer_the_questions_br) +
                getString(R.string.str_after_the_attempt_you_will_be_shown_the_right_answer_br) +
                getString(R.string.str_every_user_who_attempts_the_question_right_or_wrong_is_given_a_rank_the_ranks_are_placed_in_the_ranges_as_shown_below_to_calculate_their_points_based_on_the_rank_their_points_for_right_and_wrong_answers_are_calculated_br) +
                getString(R.string.str_nbsp_nbsp_nbsp_1_50_users_100_points_for_right_answer_and_25_points_for_wrong_answer_br) +
                getString(R.string.str_nbsp_nbsp_nbsp_51_100_users_95_points_for_the_right_answer_and_23_points_for_wrong_answer_br) +
                getString(R.string.str_nbsp_nbsp_nbsp_101_250_users_right_answer_90_points_for_right_answer_and_21_points_for_wrong_answer_br) +
                getString(R.string.str_nbsp_nbsp_nbsp_251_500_85_points_for_right_answer_and_19_points_for_wrong_answer_br) +
                getString(R.string.str_nbsp_nbsp_nbsp_501_and_above_users_80_points_for_right_answer_and_17_points_for_wrong_answer_br) +
                getString(R.string.str_winners_will_be_announced_after_the_end_of_the_quiz_the_method_to_choose_the_winners_will_be_based_on_the_highest_points_to_break_ties_for_the_same_points_we_will_do_a_draw_you_can_check_the_quiz_leaderboard_by_tap_on_the_ranking_br)+
                getString(R.string.str_Leaderboard_quiz_End_date_br)+
                getString(R.string.str_your_rank_in_the_leaderboard_is_determined_by_br)+
                getString(R.string.str_you_can_check_the_current_or_a_past_br);

        youHaveText.setText(Html.fromHtml(s));*/
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

    }
}