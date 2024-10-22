package com.luta.trees.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class ElectrificationJourneyAnswerModel {

    public int id;

    public int fkUserId;
    public int fkElectrificationJourneyId;
    public String user_submitted_answer = "0";
    public String isCorrectAnswer = "0";

    public ElectrificationJourneyAnswerModel(int fkUserId, int fkElectrificationJourneyId, String user_submitted_answer, String isCorrectAnswer) {
        this.fkUserId = fkUserId;
        this.fkElectrificationJourneyId = fkElectrificationJourneyId;
        this.user_submitted_answer = user_submitted_answer;
        this.isCorrectAnswer = isCorrectAnswer;
    }

    public ElectrificationJourneyAnswerModel() {
    }

    public static ArrayList<ElectrificationJourneyAnswerModel> getElectrificationJourneyAnswer(JsonElement jsonElement) {
        ArrayList<ElectrificationJourneyAnswerModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                ElectrificationJourneyAnswerModel dealsModel = new ElectrificationJourneyAnswerModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                dealsModels.add(dealsModel);
            }
        }
        return dealsModels;
    }

    private void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fkUserId = Commons.getJsonInt(jsonObject, "fkUserId");
        fkElectrificationJourneyId = Commons.getJsonInt(jsonObject, "fkElectrificationJourneyId");
        user_submitted_answer = Commons.getJsonString(jsonObject, "user_submitted_answer");
        isCorrectAnswer = Commons.getJsonString(jsonObject, "isCorrectAnswer");
    }
}