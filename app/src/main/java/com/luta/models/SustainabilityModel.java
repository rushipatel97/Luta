package com.luta.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.utils.Commons;

import java.util.ArrayList;

public class SustainabilityModel {

    public int id;
    public String ac_hint;
    public String furnact_hint;
    public String daily_travel_hint;
    public String air_travel_hint;
    public String food_hint;
    public String ac_message;
    public String furnact_message;
    public String daily_travel_message;
    public String air_travel_message;
    public String food_message;
    public boolean isFurnaceUpgradable;
    public boolean isAcUpgradable;

    public static ArrayList<SustainabilityModel> getSustainabilityList(JsonElement jsonElement) {
        ArrayList<SustainabilityModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                SustainabilityModel dealsModel = new SustainabilityModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                dealsModels.add(dealsModel);
            }
        }
        return dealsModels;
    }

    private void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        ac_hint = Commons.getJsonString(jsonObject, "ac_hint");
        furnact_hint = Commons.getJsonString(jsonObject, "furnact_hint");
        daily_travel_hint = Commons.getJsonString(jsonObject, "daily_travel_hint");
        air_travel_hint = Commons.getJsonString(jsonObject, "air_travel_hint");
        food_hint = Commons.getJsonString(jsonObject, "food_hint");
        ac_message = Commons.getJsonString(jsonObject, "ac_message");
        furnact_message = Commons.getJsonString(jsonObject, "furnact_message");
        daily_travel_message = Commons.getJsonString(jsonObject, "daily_travel_message");
        air_travel_message = Commons.getJsonString(jsonObject, "air_travel_message");
        food_message = Commons.getJsonString(jsonObject, "food_message");
    }
}
