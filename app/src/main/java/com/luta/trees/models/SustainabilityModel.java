package com.luta.trees.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class SustainabilityModel {

    public int id;
    public String ac_hint;
    public String furance_hint;
    public String daily_travel_hint;
    public String air_travel_hint;
    public String food_hint;
    public String no_red_meat_lover_message;
    public String ac_message;
    public String furance_message;
    public String daily_travel_message;
    public String air_travel_message;
    public String food_message;
    public String daily_commute_hint;
    public String daily_commute_message;
    public String public_transport_hint;
    public String public_transport_message;
    public String plant_trees_message;
    public String plant_trees_hint;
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
        furance_hint = Commons.getJsonString(jsonObject, "furance_hint");
        daily_travel_hint = Commons.getJsonString(jsonObject, "daily_travel_hint");
        air_travel_hint = Commons.getJsonString(jsonObject, "air_travel_hint");
        food_hint = Commons.getJsonString(jsonObject, "food_hint");
        ac_message = Commons.getJsonString(jsonObject, "ac_message");
        furance_message = Commons.getJsonString(jsonObject, "furance_message");
        daily_travel_message = Commons.getJsonString(jsonObject, "daily_travel_message");
        air_travel_message = Commons.getJsonString(jsonObject, "air_travel_message");
        food_message = Commons.getJsonString(jsonObject, "food_message");
        daily_commute_hint = Commons.getJsonString(jsonObject, "daily_commute_hint");
        public_transport_hint = Commons.getJsonString(jsonObject, "public_transport_hint");
        daily_commute_message = Commons.getJsonString(jsonObject, "daily_commute_message");
        public_transport_message = Commons.getJsonString(jsonObject, "public_transport_message");
        plant_trees_message = Commons.getJsonString(jsonObject, "plant_trees_message");
        plant_trees_hint = Commons.getJsonString(jsonObject, "plant_trees_hint");
        no_red_meat_lover_message = Commons.getJsonString(jsonObject, "no_red_meat_lover_message");
    }
}
