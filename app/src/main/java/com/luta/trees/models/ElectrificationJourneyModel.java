package com.luta.trees.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class ElectrificationJourneyModel {

    public int id;

    public String title;
    public String publish_status;
    public int user_submitted_answer;

    public static ArrayList<ElectrificationJourneyModel> getElectrificationJourney(JsonElement jsonElement) {
        ArrayList<ElectrificationJourneyModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                ElectrificationJourneyModel dealsModel = new ElectrificationJourneyModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                dealsModels.add(dealsModel);
            }
        }
        return dealsModels;
    }

    private void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        title = Commons.getJsonString(jsonObject, "title");
        publish_status = Commons.getJsonString(jsonObject, "publish_status");
        user_submitted_answer = Commons.getJsonInt(jsonObject, "user_submitted_answer");
    }
}