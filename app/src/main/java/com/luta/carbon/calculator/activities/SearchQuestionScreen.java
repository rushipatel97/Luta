package com.luta.carbon.calculator.activities;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.carbon.calculator.R;
import com.luta.carbon.calculator.adapters.AdapterAskLutaCommunity;
import com.luta.carbon.calculator.baseclass.BaseActivity;
import com.luta.carbon.calculator.interfaces.ResponseInterface;
import com.luta.carbon.calculator.models.QuestionModel;

import java.util.ArrayList;

public class SearchQuestionScreen extends BaseActivity implements ResponseInterface {

    private RecyclerView queRecyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_question_screen);

        EditText searchEditText = findViewById(R.id.searchEditText);
        queRecyclerView = findViewById(R.id.queRecyclerView);
        TextView cancelTextView = findViewById(R.id.cancelTextView);
        cancelTextView.setOnClickListener(view -> finish());

        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (charSequence.length() > 1) {
                    searchQuestion(SearchQuestionScreen.this, charSequence.toString(), "searchQuestion");
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        ArrayList<QuestionModel> questionModels = QuestionModel.getQuestionModels(jsonElement);
        AdapterAskLutaCommunity adapterAskLutaCommunity = new AdapterAskLutaCommunity(this, questionModels);
        queRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        queRecyclerView.setAdapter(adapterAskLutaCommunity);
    }
}