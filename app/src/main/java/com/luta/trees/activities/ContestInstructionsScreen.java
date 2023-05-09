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

        TextView youHaveText= findViewById(R.id.youHaveText);

        String s = "\u2022 Every quiz has a start and end date.<br>" +
                "\u2022 We will release 1-2 questions on a regular basis during the quiz timeline. Please keep your notifications “On” to stay updated of the new questions.<br>" +
                "\u2022 You can answer all of the questions before the quiz end date. But better to answer them as soon as they are available as users are given higher points based on the order of attempt. See the points system below.<br>" +
                "\u2022 Every attempt can be done only once, and you will have 1 minute to answer the questions.<br>" +
                "\u2022 After the attempt, you will be shown the right answer.<br>" +
                "\u2022 Every user who attempts the question (right or wrong) is given a rank. The ranks are placed in the “ranges” as shown below to calculate their points. Based on the rank their points for “right” and “wrong” answers are calculated.<br>" +
                "&nbsp;&nbsp;&nbsp;\u25BA 1- 50 users – 100 Points for Right answer and 25 points for wrong answer.<br>" +
                "&nbsp;&nbsp;&nbsp;\u25BA 51 - 100 users – 95 Points for the Right Answer and 23 points for wrong answer.<br>" +
                "&nbsp;&nbsp;&nbsp;\u25BA 101 – 250 users - Right Answer - 90 Points for Right answer and 21 points for wrong answer.<br>" +
                "&nbsp;&nbsp;&nbsp;\u25BA 251 – 500 - 85 Points for Right Answer and 19 points for Wrong answer.<br>" +
                "&nbsp;&nbsp;&nbsp;\u25BA 501 and above users - 80 Points for right answer and 17 points for wrong answer.<br>" +
                "\u2022 Winners will be announced after the end of the quiz. The method to choose the winners will be based on the highest points (to break ties for the same points, we will do a draw). You can check the quiz leaderboard by clicking on the ranking.<br>";

        youHaveText.setText(Html.fromHtml(s));
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

    }
}