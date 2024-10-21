package com.luta.trees.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterElectrificationJourney;
import com.luta.trees.adapters.AdapterSurveyHeatCool;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.SurveyHeatCoolModel;

import java.util.ArrayList;

public class ElectrificationJourney extends BaseActivity implements ResponseInterface, AdapterElectrificationJourney.OnItemSelectedListener {
    private RecyclerView efJourneyRv;
    private TextView noDataFound, nextButton;
    private ArrayList<SurveyHeatCoolModel> eJourneyMainArrayList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_electrification_journey);
        init();
    }

    private void init() {
        ImageView backIcon = findViewById(R.id.backIcon);
        efJourneyRv = findViewById(R.id.efJourneyRv);
        noDataFound = findViewById(R.id.noDataFound);
        nextButton = findViewById(R.id.nextButton);
        backIcon.setOnClickListener(v -> {
            finish();
        });

        nextButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, ElectrificationJourneyComplete.class);
            startActivity(intent);
        });

        SurveyHeatCoolModel surveyHeatCoolModel = new SurveyHeatCoolModel();
        surveyHeatCoolModel.question_title = "Have you installed an electric heat pump on your property?";
        surveyHeatCoolModel.option_type = "0";
        surveyHeatCoolModel.option_1 = "Yes";
        surveyHeatCoolModel.option_2 = "No";

        SurveyHeatCoolModel surveyHeatCoolModel2 = new SurveyHeatCoolModel();
        surveyHeatCoolModel2.question_title = "Do you use an electric vehicle as your primary mode of transportation, or " +
                "do you not own a vehicle?";
        surveyHeatCoolModel2.option_type = "0";
        surveyHeatCoolModel2.option_1 = "Yes";
        surveyHeatCoolModel2.option_2 = "No";

        SurveyHeatCoolModel surveyHeatCoolModel3 = new SurveyHeatCoolModel();
        surveyHeatCoolModel3.question_title = "Have you installed solar panels (Solar PV) on your property?";
        surveyHeatCoolModel3.option_type = "0";
        surveyHeatCoolModel3.option_1 = "Yes";
        surveyHeatCoolModel3.option_2 = "No";

        eJourneyMainArrayList.add(surveyHeatCoolModel);
        eJourneyMainArrayList.add(surveyHeatCoolModel2);
        eJourneyMainArrayList.add(surveyHeatCoolModel3);

        AdapterElectrificationJourney adapterSurveyHeatCool = new AdapterElectrificationJourney(this, eJourneyMainArrayList, this);
        LinearLayoutManager linearLayout = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        efJourneyRv.setLayoutManager(linearLayout);
        efJourneyRv.setAdapter(adapterSurveyHeatCool);

    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {

    }

    @Override
    public void onItemSelected(int id, String selectedAnswerNumber) {
        Log.e("onItemSelected", "id: " + id + " selectedAnswerNumber " + selectedAnswerNumber);
    }
}