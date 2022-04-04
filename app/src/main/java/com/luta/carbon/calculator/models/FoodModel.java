package com.luta.carbon.calculator.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

public class FoodModel {

    public int id;
    public int fk_user_id;
    public String eat_meat;
    public String eat_beef_or_lamb;
    public String ghg_emission;
    public long creationTimestamp;

    public static ArrayList<FoodModel> getFood(JsonElement jsonElement) {
        ArrayList<FoodModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                FoodModel dealsModel = new FoodModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                dealsModels.add(dealsModel);
            }
        }
        return dealsModels;
    }

    private void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        eat_meat = Commons.getJsonString(jsonObject, "eat_meat ");
        eat_beef_or_lamb = Commons.getJsonString(jsonObject, "eat_beef_or_lamb");
        ghg_emission = Commons.getJsonString(jsonObject, "ghg_emission");
        creationTimestamp = Commons.getJsonLong(jsonObject, "creationTimestamp");
    }
}
