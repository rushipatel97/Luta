package com.luta.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.utils.Commons;

import java.util.ArrayList;

public class RedemOptionModel {
    private int id;
    private int ghg_coins;
    private int third_party_coins;
    private String type;

    public static ArrayList<RedemOptionModel> redemOptionModels(JsonElement jsonElement) {
        ArrayList<RedemOptionModel> redemOptionModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject j = jsonArray.get(i).getAsJsonObject();
                RedemOptionModel redemOptionModel = new RedemOptionModel();
                redemOptionModel.decodeJson(j);
                redemOptionModels.add(redemOptionModel);
            }
        }
        return redemOptionModels;

    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        ghg_coins = Commons.getJsonInt(jsonObject, "ghg_coins");
        third_party_coins = Commons.getJsonInt(jsonObject, "third_party_coins");
        type = Commons.getJsonString(jsonObject, "type");
    }
}