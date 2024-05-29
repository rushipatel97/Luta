package com.luta.trees.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class RedemOptionModel {

    public int id;
    public int ghg_coins;
    public int third_party_coins;
    public int fk_post_id;
    public String type;
    public String title;
    public String prize;
    public String image;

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
    public static RedemOptionModel redemOptionModel(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            RedemOptionModel userCarModel = new RedemOptionModel();
            userCarModel.decodeJson(jsonElement.getAsJsonObject());
            return userCarModel;
        }
        return null;
    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        ghg_coins = Commons.getJsonInt(jsonObject, "ghg_coins");
        third_party_coins = Commons.getJsonInt(jsonObject, "third_party_coins");
        fk_post_id = Commons.getJsonInt(jsonObject, "fk_post_id");
        type = Commons.getJsonString(jsonObject, "type");
        prize = Commons.getJsonString(jsonObject, "prize");
        image = Commons.getJsonString(jsonObject, "image");
        title = Commons.getJsonString(jsonObject, "title");
    }
}