package com.luta.trees.activities;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterFeedQAndA;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.QuestionModel;

import java.util.ArrayList;

public class SearchQuestionScreenV1 extends BaseActivity implements ResponseInterface {

    public int pageNumber = 1;
    private LinearLayoutManager mLayoutManager;
    private TextView noDataFoundTv;
    public int pastVisiblesItems, visibleItemCount, totalItemCount = 0;
    public boolean loading = true;
    public int totalitems = 0;
    private AdapterFeedQAndA adapterAskLutaCommunity;
    public ArrayList<QuestionModel> questionModels = new ArrayList<>();
    private String searchText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_question_screen);

        EditText searchEditText = findViewById(R.id.searchEditText);
        RecyclerView queRecyclerView = findViewById(R.id.queRecyclerView);
        TextView cancelTextView = findViewById(R.id.cancelTextView);
        noDataFoundTv = findViewById(R.id.noDataFoundTv);
        cancelTextView.setOnClickListener(view -> finish());

        searchEditText.setHint(getString(R.string.search));
        noDataFoundTv.setText("No post found.");

        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (charSequence.length() > 1) {
                    reset();
                    searchText = charSequence.toString().trim();
                    searchQuestionV1(SearchQuestionScreenV1.this, searchText, pageNumber, "searchQuestion");
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        if (questionModels.isEmpty()) {
            noDataFoundTv.setVisibility(View.VISIBLE);
        }

        adapterAskLutaCommunity = new AdapterFeedQAndA(this, questionModels);
        mLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        queRecyclerView.setLayoutManager(mLayoutManager);
        queRecyclerView.setAdapter(adapterAskLutaCommunity);
        queRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                if (dy > 0) {
                    visibleItemCount = mLayoutManager.getChildCount();
                    totalItemCount = mLayoutManager.getItemCount();
                    pastVisiblesItems = mLayoutManager.findFirstVisibleItemPosition();

                    loading = totalitems < totalItemCount;
                    if (loading) {
                        if ((visibleItemCount + pastVisiblesItems) >= totalItemCount) {
                            totalitems = totalItemCount;
                            loading = false;
                            pageNumber = pageNumber + 1;

                            searchQuestionV1(SearchQuestionScreenV1.this, searchText, pageNumber, "searchQuestion");
                        }
                    }
                }
            }
        });

    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        ArrayList<QuestionModel> questionModelsArr = QuestionModel.getQuestionModels(jsonElement);
        if (!questionModelsArr.isEmpty()) {
            noDataFoundTv.setVisibility(View.GONE);
            this.questionModels.clear();
            this.questionModels.addAll(questionModelsArr);
            adapterAskLutaCommunity.notifyDataSetChanged();
        } else {
            noDataFoundTv.setVisibility(View.VISIBLE);
        }

    }

    private void reset() {
        pageNumber = 1;
        pastVisiblesItems = 0;
        visibleItemCount = 0;
        totalItemCount = 0;
        totalitems = 0;
        loading = true;
        questionModels.clear();
        noDataFoundTv.setVisibility(View.GONE);
    }
}