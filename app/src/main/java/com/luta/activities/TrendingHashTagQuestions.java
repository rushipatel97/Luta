package com.luta.activities;

import static com.luta.utils.Commons.getQuestionsApi;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.R;
import com.luta.adapters.AdapterFeedQAndA;
import com.luta.baseclass.BaseActivity;
import com.luta.interfaces.ResponseInterface;
import com.luta.models.LikeModel;
import com.luta.models.QuestionModel;
import com.luta.utils.Commons;
import com.luta.utils.LutaPreferences;

import java.util.ArrayList;

public class TrendingHashTagQuestions extends BaseActivity implements ResponseInterface, AdapterFeedQAndA.LikeApi {

    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.trending_hashtag_questions_v1);

        TextView hashTagTextView = findViewById(R.id.hashTagTextView);
        recyclerView = findViewById(R.id.recyclerView);
        ImageView backIcon = findViewById(R.id.backIcon);
        backIcon.setOnClickListener(view -> finish());

        String hashTag = getIntent().getStringExtra("hashtag");
        hashTagTextView.setText(hashTag);

        hashTag = hashTag.substring(1);
        getpostsbyhashtag(this, hashTag, getQuestionsApi);
    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase(getQuestionsApi)) {
            ArrayList<QuestionModel> questionModels = QuestionModel.getQuestionModels(jsonElement);
            AdapterFeedQAndA adapterAskLutaCommunity = new AdapterFeedQAndA(this, questionModels);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapterAskLutaCommunity);
        }
    }

    @Override
    public void likeApi(int status, int post_id, int likeType) {
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        LikeModel likeModel = new LikeModel(0, userId, String.valueOf(likeType), post_id, String.valueOf(status));
        likeQuestionAnswer(this, likeModel, "");
    }
}