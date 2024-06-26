package com.luta.trees.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterSurveyHeatCool;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.SurveyHeatCoolModel;

import java.util.ArrayList;
import java.util.Iterator;

public class SurveyHeatCoolActivity1 extends BaseActivity implements ResponseInterface {

    private RecyclerView surveyRv;
    private TextView nextButton;
    private TextView noDataFoundTv;
    private TextView titleTv;
    private ArrayList<SurveyHeatCoolModel> surveyHeatCoolModelMainArrayList = new ArrayList<>();
    private int currentStep = 1;
    private int fromWhichScreen = 0;

    // 0 -> Heat&cool, 1 -> solar, 2 -> EV
    private boolean isFromSurvey = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_survey_heat_cool1);
        init();
        // getSurveyQuestions(this, "getSurveyQuestions");
        getSurveyQuestionsByType(this, String.valueOf(fromWhichScreen), "getSurveyQuestions");
    }

    private void init() {
        ImageView backIcon = findViewById(R.id.backIcon);
        surveyRv = findViewById(R.id.surveyRv);
        nextButton = findViewById(R.id.nextButton);
        titleTv = findViewById(R.id.titleTv);
        noDataFoundTv = findViewById(R.id.noDataFoundTv);
        TextView headerTv = findViewById(R.id.headerTv);
        backIcon.setOnClickListener(v -> {
            finish();
        });
        isFromSurvey = getIntent().getBooleanExtra("isFromSurvey", true);

        nextButton.setOnClickListener(v -> {
            currentStep = currentStep + 1;

            ArrayList<SurveyHeatCoolModel> surveyHeatCoolModelList = new ArrayList<>();
            for (SurveyHeatCoolModel item : surveyHeatCoolModelMainArrayList) {
                if (item.step.equals(String.valueOf(currentStep))) {
                    surveyHeatCoolModelList.add(item);
                }
            }
            if (!surveyHeatCoolModelList.isEmpty()) {
                AdapterSurveyHeatCool adapterSurveyHeatCool = new AdapterSurveyHeatCool(this, surveyHeatCoolModelList);
                LinearLayoutManager linearLayout = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
                surveyRv.setLayoutManager(linearLayout);
                surveyRv.setAdapter(adapterSurveyHeatCool);
            } else {
                showMessage("Data saved!");
                finish();
            }
        });
        fromWhichScreen = getIntent().getIntExtra("fromWhichScreen", 0);

        if (fromWhichScreen == 0) {
            headerTv.setText(getResources().getString(R.string.heating_cooling));
        } else if (fromWhichScreen == 1) {
            headerTv.setText(getResources().getString(R.string.str_solar));
        } else if (fromWhichScreen == 2) {
            headerTv.setText(getResources().getString(R.string.str_electric_vehicals2));
        }

    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equalsIgnoreCase("getSurveyQuestions")) {
            surveyHeatCoolModelMainArrayList = SurveyHeatCoolModel.surveyHeatCoolModelList(jsonElement);
            if (isFromSurvey) {
                Iterator<SurveyHeatCoolModel> iterator = surveyHeatCoolModelMainArrayList.iterator();
                while (iterator.hasNext()) {
                    SurveyHeatCoolModel item = iterator.next();
                    if (item.is_for_recommendation.equals("1")) {
                        iterator.remove();
                    }
                }
            } else {
                Iterator<SurveyHeatCoolModel> iterator = surveyHeatCoolModelMainArrayList.iterator();
                while (iterator.hasNext()) {
                    SurveyHeatCoolModel item = iterator.next();
                    if (item.is_for_recommendation.equals("0")) {
                        iterator.remove();
                    }
                }
            }

            ArrayList<SurveyHeatCoolModel> surveyHeatCoolModelList = new ArrayList<>();

            for (SurveyHeatCoolModel item : surveyHeatCoolModelMainArrayList) {
                if (item.step.equals(String.valueOf(currentStep))) {
                    surveyHeatCoolModelList.add(item);
                }
            }
            if (!surveyHeatCoolModelList.isEmpty()) {
                titleTv.setVisibility(View.VISIBLE);
                nextButton.setVisibility(View.VISIBLE);
                surveyRv.setVisibility(View.VISIBLE);
                noDataFoundTv.setVisibility(View.GONE);

                if (!isFromSurvey) {
                    titleTv.setText(getResources().getString(R.string.str_create_view_recom));
                }

                AdapterSurveyHeatCool adapterSurveyHeatCool = new AdapterSurveyHeatCool(this, surveyHeatCoolModelList);
                LinearLayoutManager linearLayout = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
                surveyRv.setLayoutManager(linearLayout);
                surveyRv.setAdapter(adapterSurveyHeatCool);
            } else {
                titleTv.setVisibility(View.GONE);
                nextButton.setVisibility(View.GONE);
                surveyRv.setVisibility(View.GONE);
                noDataFoundTv.setVisibility(View.VISIBLE);
            }
        }
    }
}