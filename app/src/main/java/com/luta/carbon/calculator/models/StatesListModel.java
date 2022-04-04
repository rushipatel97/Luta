package com.luta.carbon.calculator.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

public class StatesListModel {
    public int id;
    public String state_name;

    public static ArrayList<StatesListModel> getStates(JsonElement jsonElement) {
        ArrayList<StatesListModel> statesListModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject j = jsonArray.get(i).getAsJsonObject();
                StatesListModel statesListModel = new StatesListModel();
                statesListModel.decodeJson(j);
                statesListModels.add(statesListModel);
            }
        }
        return statesListModels;

    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        state_name = Commons.getJsonString(jsonObject, "state_name");}
}

