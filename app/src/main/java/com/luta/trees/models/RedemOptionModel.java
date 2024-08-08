package com.luta.trees.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.TimeZone;

public class RedemOptionModel {

    public int id;
    public int ghg_coins;
    public int third_party_coins;
    public int fk_post_id;
    public int count;
    public int didYouParticipateInDraw;
    public String type;
    public String title;
    public String prize;
    public String image;
    public String endDate;
    public MonthlyDrawInfoModel monthlydrawInfo = null;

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
        count = Commons.getJsonInt(jsonObject, "count");
        didYouParticipateInDraw = Commons.getJsonInt(jsonObject, "didYouParticipateInDraw");
        type = Commons.getJsonString(jsonObject, "type");
        if (Commons.getSystemLanguage().equalsIgnoreCase("fr") && !Commons.isEcoShiftEnable()) {
            prize = Commons.getJsonString(jsonObject, "french_prize");
        } else {
            prize = Commons.getJsonString(jsonObject, "prize");
        }
        image = Commons.getJsonString(jsonObject, "image");
        if (Commons.getSystemLanguage().equalsIgnoreCase("fr") && !Commons.isEcoShiftEnable()) {
            title = Commons.getJsonString(jsonObject, "french_title");
        } else {
            title = Commons.getJsonString(jsonObject, "title");
        }
        JsonObject monthlyDrawInfo = Commons.getJsonObject(jsonObject, "MonthlydrawInfo");

        if (monthlyDrawInfo != null) {
            monthlydrawInfo = MonthlyDrawInfoModel.monthlyDrawInfoModel(monthlyDrawInfo);
            long end_date_milliseconds = monthlydrawInfo.end_date * 1000L;

            // Create a Date object from the timestamp
            Date date = new Date(end_date_milliseconds);

            // Create a SimpleDateFormat object with the desired format
            SimpleDateFormat sdf = new SimpleDateFormat("dd MMM, yyyy");
            sdf.setTimeZone(TimeZone.getTimeZone("UTC"));

            // Format the Date object into a string
            endDate = sdf.format(date);
        }
    }
}