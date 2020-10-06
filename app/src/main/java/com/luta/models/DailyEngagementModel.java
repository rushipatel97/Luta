package com.luta.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.utils.Commons;

import java.util.ArrayList;

public class DailyEngagementModel {

    private int id;
    private int fk_user_id;
    private String entry_date;
    private String travel_kilometers;
    private String mode_of_transportation;
    private String ghg_emission;
    private String car_type;
    private int number_of_people;
    private int creationTimestamp;

    public DailyEngagementModel(int id, int fk_user_id, String entry_date, String travel_kilometers, String mode_of_transportation, String ghg_emission, String car_type, int number_of_people, int creationTimestamp) {
        this.id = id;
        this.fk_user_id = fk_user_id;
        this.entry_date = entry_date;
        this.travel_kilometers = travel_kilometers;
        this.mode_of_transportation = mode_of_transportation;
        this.ghg_emission = ghg_emission;
        this.car_type = car_type;
        this.number_of_people = number_of_people;
        this.creationTimestamp = creationTimestamp;
    }

    public DailyEngagementModel() {

    }

    public static ArrayList<DailyEngagementModel> dailyEngagementModels(JsonElement jsonElement) {
        ArrayList<DailyEngagementModel> dailyEngagementModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject j = jsonArray.get(i).getAsJsonObject();
                DailyEngagementModel dailyEngagementModel = new DailyEngagementModel();
                dailyEngagementModel.decodeJson(j);
                dailyEngagementModels.add(dailyEngagementModel);
            }
        }
        return dailyEngagementModels;

    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        entry_date = Commons.getJsonString(jsonObject, "entry_date");
        travel_kilometers = Commons.getJsonString(jsonObject, "travel_kilometers");
        mode_of_transportation = Commons.getJsonString(jsonObject, "mode_of_transportation");
        ghg_emission = Commons.getJsonString(jsonObject, "ghg_emission");
        car_type = Commons.getJsonString(jsonObject, "car_type");
        number_of_people = Commons.getJsonInt(jsonObject, "number_of_people");
        creationTimestamp = Commons.getJsonInt(jsonObject, "creationTimestamp");
    }
}
