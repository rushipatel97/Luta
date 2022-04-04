package com.luta.carbon.calculator.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

public class FlightModel {

    public int id;
    public int fk_user_id;
    public String air_distance;
    public String flight_option;
    public String travel_mode;
    public String ghg_emission;
    public long creationTimestamp;

    public static ArrayList<FlightModel> getFlight(JsonElement jsonElement) {
        ArrayList<FlightModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                FlightModel dealsModel = new FlightModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                dealsModels.add(dealsModel);
            }
        }
        return dealsModels;
    }

    private void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        air_distance = Commons.getJsonString(jsonObject, "air_distance ");
        flight_option = Commons.getJsonString(jsonObject, "flight_option");
        travel_mode = Commons.getJsonString(jsonObject, "travel_mode");
        ghg_emission = Commons.getJsonString(jsonObject, "ghg_emission");
        creationTimestamp = Commons.getJsonLong(jsonObject, "creationTimestamp");
    }
}
