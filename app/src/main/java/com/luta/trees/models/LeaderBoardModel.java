package com.luta.trees.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class LeaderBoardModel {

    public int id;
    public int fk_user_id;
    public String current_all_time_rank;
    public String co2consumption;
    public String previous_all_time_rank;
    public String current_monthly_rank;
    public String previous_monthly_rank;
    public String current_weekly_rank;
    public String previous_weekly_rank;
    public int current_rank;
    public int previous_rank;
    public long creationTimestamp;
    public UserModel user;

    public static ArrayList<LeaderBoardModel> getLeaderboardList(JsonElement jsonElement) {
        ArrayList<LeaderBoardModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                LeaderBoardModel dealsModel = new LeaderBoardModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                dealsModels.add(dealsModel);
            }
        }
        return dealsModels;
    }

    private void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        current_all_time_rank = Commons.getJsonString(jsonObject, "current_all_time_rank");
        co2consumption = Commons.getJsonString(jsonObject, "co2consumption");
        previous_all_time_rank = Commons.getJsonString(jsonObject, "previous_all_time_rank");
        creationTimestamp = Commons.getJsonLong(jsonObject, "creationTimestamp");
        current_monthly_rank = Commons.getJsonString(jsonObject, "current_monthly_rank");
        previous_monthly_rank = Commons.getJsonString(jsonObject, "previous_monthly_rank");
        current_weekly_rank = Commons.getJsonString(jsonObject, "current_weekly_rank");
        previous_weekly_rank = Commons.getJsonString(jsonObject, "previous_weekly_rank");
        current_rank = Commons.getJsonInt(jsonObject, "current_rank");
        previous_rank = Commons.getJsonInt(jsonObject, "previous_rank");

        if (current_weekly_rank.equalsIgnoreCase("")){
            current_weekly_rank = "0";
        }
        if (current_all_time_rank.equalsIgnoreCase("")){
            current_all_time_rank = "0";
        }
        if (current_monthly_rank.equalsIgnoreCase("")){
            current_monthly_rank = "0";
        }
        if (previous_all_time_rank.equalsIgnoreCase("")){
            previous_all_time_rank = "0";
        }
        if (previous_monthly_rank.equalsIgnoreCase("")){
            previous_monthly_rank = "0";
        }
        if (previous_weekly_rank.equalsIgnoreCase("")){
            previous_weekly_rank = "0";
        }

        JsonObject userObj = Commons.getJsonObject(jsonObject, "user");
        if (userObj != null) {
            user = UserModel.getUserModel(userObj);
        }
    }
}