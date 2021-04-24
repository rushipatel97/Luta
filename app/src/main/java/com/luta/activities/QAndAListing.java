package com.luta.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.adapters.AdapterQAndA;
import com.luta.baseclass.BaseActivity;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.AnswerModel;
import com.luta.models.LikeModel;
import com.luta.models.QuestionModel;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

import static com.luta.utils.Commons.getDateString;

public class QAndAListing extends BaseActivity implements ResponseInterface, AdapterQAndA.LikeAnswer,
        AdapterQAndA.GetAnswers {

    private TextView totalAnsText;
    private RecyclerView recyclerView;
    private AdapterQAndA adapterQAndA;
    private int answerId;
    private int fkQuestionId;
    private AdapterQAndA.MyViewHolder holder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_q_a);

        QuestionModel questionModel = getIntent().getParcelableExtra("questionModel");

        TextView userNameText = findViewById(R.id.userNameText);
        TextView titleTextView = findViewById(R.id.userNameText1);
        TextView dateTimeText = findViewById(R.id.dateTimeText);
        TextView descriptionTextView = findViewById(R.id.dateTimeText1);
        TextView editText = findViewById(R.id.editText);
        TextView replyText = findViewById(R.id.replyText);
        CircleImageView userImageView = findViewById(R.id.userImageView);
        ImageView backIcon = findViewById(R.id.backIcon);
        totalAnsText = findViewById(R.id.totalAnsText);

        userNameText.setText(questionModel.userModel.username);
        titleTextView.setText(questionModel.title);
        descriptionTextView.setText(questionModel.description);
        dateTimeText.setText(getDateString(questionModel.createdtimestamp));

        backIcon.setOnClickListener(view -> finish());

        if (!isDestroyed()) {
            Glide.with(this).load(questionModel.userModel.profile_image)
                    .placeholder(R.drawable.default_user).into(userImageView);
        }

        recyclerView = findViewById(R.id.qAndARecyclerView);

        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        if (questionModel.userModel.id == userId) {
            editText.setVisibility(View.VISIBLE);
        } else {
            editText.setVisibility(View.GONE);
        }

        editText.setOnClickListener(view -> {
            Intent intent = new Intent(this, AskQuestionScreen.class);
            intent.putExtra("isFromEdit", true);
            intent.putExtra("questionModel", questionModel);
            startActivity(intent);
        });

        replyText.setOnClickListener(view -> {
            Intent intent = new Intent(this, ReplyScreen.class);
            intent.putExtra("questionModel", questionModel);
            startActivity(intent);
        });

        getAnswer(this, questionModel.id, 0, Commons.getAnswers);
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

        if (apiTag.equalsIgnoreCase(Commons.getAnswers)) {
            ArrayList<AnswerModel> answerModels = AnswerModel.answerModels(jsonElement);
            if (answerModels.size() == 0) {
                totalAnsText.setText("No Answer");
            } else if (answerModels.size() == 1) {
                totalAnsText.setText("Total " + answerModels.size() + " Answer");
            } else {
                totalAnsText.setText("Total " + answerModels.size() + " Answers");
            }

            adapterQAndA = new AdapterQAndA(this, answerModels);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapterQAndA);
        }else if (apiTag.equalsIgnoreCase(Commons.getAnswersReply)) {
            ArrayList<AnswerModel> answerModels = AnswerModel.answerModels(jsonElement);

            if (adapterQAndA != null){
                adapterQAndA.setAdapter(answerModels, true, answerId, fkQuestionId, holder);
            }
        }
    }

    @Override
    public void sendId(int likeBool, int postId) {
        // 0 question 1 answer
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        LikeModel likeModel = new LikeModel(0, userId, "1", postId, likeBool);
        likeQuestionAnswer(this, likeModel, Commons.likeQuestionAnswers);
    }

    @Override
    public void sendId(int answerId, boolean isReply, int questionId, AdapterQAndA.MyViewHolder holder) {
        this.fkQuestionId = questionId;
        this.answerId = answerId;
        this.holder = holder;
        getAnswer(this, questionId, answerId, Commons.getAnswersReply);
    }
}