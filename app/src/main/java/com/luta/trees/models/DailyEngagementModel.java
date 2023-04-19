package com.luta.trees.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class DailyEngagementModel {

    public int id;
    public int fk_user_id;
    public String entry_date;
    public String travel_kilometers;
    public String mode_of_transportation;
    public String ghg_emission;
    public String car_type;
    public int number_of_people;
    public long creationTimestamp;

    public String is_travelling_monday = "";
    public String is_travelling_tuesday = "";
    public String is_travelling_wednesday = "";
    public String is_travelling_thursday = "";
    public String is_travelling_friday = "";
    public String is_travelling_saturday = "";
    public String is_travelling_sunday = "";
    public String travel_type = "0";

    public DailyEngagementModel(int id, int fkUserId, String entry_date,
                                String travel_kilometers, String mode_of_transportation,
                                String ghg_emission, String car_type, int number_of_people,
                                long creationTimestamp) {
        this.id = id;
        this.fk_user_id = fkUserId;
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
                DailyEngagementModel dailyEngagementModel = new DailyEngagementModel();
                dailyEngagementModel.decodeJson(jsonArray.get(i).getAsJsonObject());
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
        creationTimestamp = Commons.getJsonLong(jsonObject, "creationTimestamp");

        is_travelling_monday = Commons.getJsonString(jsonObject, "is_travelling_monday");
        is_travelling_tuesday = Commons.getJsonString(jsonObject, "is_travelling_tuesday");
        is_travelling_wednesday = Commons.getJsonString(jsonObject, "is_travelling_wednesday");
        is_travelling_thursday = Commons.getJsonString(jsonObject, "is_travelling_thursday");
        is_travelling_friday = Commons.getJsonString(jsonObject, "is_travelling_friday");
        is_travelling_saturday = Commons.getJsonString(jsonObject, "is_travelling_saturday");
        is_travelling_sunday = Commons.getJsonString(jsonObject, "is_travelling_sunday");
        travel_type = Commons.getJsonString(jsonObject, "travel_type");
    }
}
