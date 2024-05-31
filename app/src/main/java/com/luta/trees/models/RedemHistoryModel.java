package com.luta.trees.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class RedemHistoryModel {

    public int id;
    public int ghg_coins;
    public String fk_user_id;
    public String rank;
    public String date;
    public int fk_redem_id;
    public int fk_monthly_draw_id;
    public int createdtimestamp;
    public String created;
    public RedemOptionModel redemInfo;
    public MonthlyDrawInfoModel monthlydrawInfo = null;

    public static ArrayList<RedemHistoryModel> redemOptionModels(JsonElement jsonElement) {
        ArrayList<RedemHistoryModel> redemOptionModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject j = jsonArray.get(i).getAsJsonObject();
                RedemHistoryModel redemOptionModel = new RedemHistoryModel();
                redemOptionModel.decodeJson(j);
                redemOptionModels.add(redemOptionModel);
            }
        }
        return redemOptionModels;

    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        ghg_coins = Commons.getJsonInt(jsonObject, "ghg_coins");
        fk_user_id = Commons.getJsonString(jsonObject, "fk_user_id");
        created = Commons.getJsonString(jsonObject, "created");
        rank = Commons.getJsonString(jsonObject, "rank");
        fk_redem_id = Commons.getJsonInt(jsonObject, "fk_redem_id");
        createdtimestamp = Commons.getJsonInt(jsonObject, "createdtimestamp");
        fk_monthly_draw_id = Commons.getJsonInt(jsonObject, "fk_monthly_draw_id");
        JsonObject redemInfotemp = Commons.getJsonObject(jsonObject, "RedemInfo");

        if (redemInfotemp != null) {
            redemInfo = RedemOptionModel.redemOptionModel(redemInfotemp);
        }
        JsonObject monthlyDrawInfo = Commons.getJsonObject(jsonObject, "MonthlydrawInfo");

        if (monthlyDrawInfo != null) {
            monthlydrawInfo = MonthlyDrawInfoModel.monthlyDrawInfoModel(monthlyDrawInfo);
        }
        try {
            // Parse the date string into a ZonedDateTime
            ZonedDateTime zonedDateTime = ZonedDateTime.parse(created);

            // Define the desired date format
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM, yyyy");

            // Format the ZonedDateTime into the desired format
            date = zonedDateTime.format(formatter);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}