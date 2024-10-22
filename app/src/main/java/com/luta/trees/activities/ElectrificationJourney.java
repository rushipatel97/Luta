package com.luta.trees.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.JsonElement;
import com.luta.trees.R;
import com.luta.trees.adapters.AdapterElectrificationJourney;
import com.luta.trees.adapters.AdapterSurveyHeatCool;
import com.luta.trees.baseclass.BaseActivity;
import com.luta.trees.interfaces.ResponseInterface;
import com.luta.trees.models.ElectrificationJourneyAnswerModel;
import com.luta.trees.models.ElectrificationJourneyModel;
import com.luta.trees.models.SurveyAnswerModel;
import com.luta.trees.models.SurveyHeatCoolModel;
import com.luta.trees.utils.Commons;
import com.luta.trees.utils.LutaPreferences;

import java.util.ArrayList;

public class ElectrificationJourney extends BaseActivity implements ResponseInterface, AdapterElectrificationJourney.OnItemSelectedListener {
    private RecyclerView efJourneyRv;
    private TextView noDataFound, nextButton;

    private int counter = 0;

    private ArrayList<ElectrificationJourneyAnswerModel> electrificationJourneyAnswerModelArrayList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_electrification_journey);
        init();
        getElectrificationJourney(this, "getElectrificationJourney");
    }

    private void init() {
        ImageView backIcon = findViewById(R.id.backIcon);
        efJourneyRv = findViewById(R.id.efJourneyRv);
        noDataFound = findViewById(R.id.noDataFound);
        nextButton = findViewById(R.id.nextButton);
        nextButton.setVisibility(View.GONE);
        backIcon.setOnClickListener(v -> {
            finish();
        });

        nextButton.setOnClickListener(v -> {
            if (!electrificationJourneyAnswerModelArrayList.isEmpty()) {
                counter = 0;
                for (int i = 0; i < electrificationJourneyAnswerModelArrayList.size(); i++) {
                    postElectrificationJourneyAnswer(this, electrificationJourneyAnswerModelArrayList.get(i), "postElectrificationJourneyAnswer");
                }

            } else {
                showMessage(getResources().getString(R.string.str_select_your_answer));
            }
           /* Intent intent = new Intent(this, ElectrificationJourneyComplete.class);
            startActivity(intent);*/
        });


    }

    @Override
    public void success(JsonElement jsonElement, String apiTag) {
        if (apiTag.equals("getElectrificationJourney")) {
            ArrayList<ElectrificationJourneyModel> eJourneyMainArrayList = ElectrificationJourneyModel.getElectrificationJourney(jsonElement);
            if (eJourneyMainArrayList.isEmpty()) {
                noDataFound.setVisibility(View.VISIBLE);
            } else {
                nextButton.setVisibility(View.VISIBLE);
                AdapterElectrificationJourney adapterSurveyHeatCool = new AdapterElectrificationJourney(this, eJourneyMainArrayList, this);
                LinearLayoutManager linearLayout = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
                efJourneyRv.setLayoutManager(linearLayout);
                efJourneyRv.setAdapter(adapterSurveyHeatCool);
                Log.e("getElectrification", "success: " + jsonElement);
            }

        } else if (apiTag.equals("postElectrificationJourneyAnswer")) {
            counter++;
            if (counter == electrificationJourneyAnswerModelArrayList.size()) {
                showMessage("Answer Submitted Successfully!");
                Intent intent = new Intent(this, ElectrificationJourneyComplete.class);
                startActivity(intent);
                finish();
            }
        }
    }

    @Override
    public void onItemSelected(int id, String selectedAnswerNumber) {
        int userId = LutaPreferences.getInstance().getPref().getInt(Commons.userId, 0);
        boolean isUpdate = false;
        if (electrificationJourneyAnswerModelArrayList.size() > 0) {
            for (ElectrificationJourneyAnswerModel item : electrificationJourneyAnswerModelArrayList) {
                if (item.fkElectrificationJourneyId == id) {
                    isUpdate = true;
                    item.user_submitted_answer = selectedAnswerNumber;
                    item.isCorrectAnswer = selectedAnswerNumber;
                    break;
                }
            }
            if (!isUpdate) {
                ElectrificationJourneyAnswerModel electrificationJourneyAnswerModel = new ElectrificationJourneyAnswerModel(userId, id, selectedAnswerNumber, selectedAnswerNumber);
                electrificationJourneyAnswerModelArrayList.add(electrificationJourneyAnswerModel);
            }
        } else {
            ElectrificationJourneyAnswerModel electrificationJourneyAnswerModel = new ElectrificationJourneyAnswerModel(userId, id, selectedAnswerNumber, selectedAnswerNumber);
            electrificationJourneyAnswerModelArrayList.add(electrificationJourneyAnswerModel);
        }

        Log.e("onItemSelected", "id: " + id + " selectedAnswerNumber " + selectedAnswerNumber);
    }
}