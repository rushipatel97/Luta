package com.luta.trees.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class MonthlyDrawInfoModel {

    public int id;
    public int start_date;
    public int end_date;
    public int point_to_participate;
    public String title;
    public int prize;
    public static MonthlyDrawInfoModel monthlyDrawInfoModel(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            MonthlyDrawInfoModel userCarModel = new MonthlyDrawInfoModel();
            userCarModel.decodeJson(jsonElement.getAsJsonObject());
            return userCarModel;
        }
        return null;
    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        start_date = Commons.getJsonInt(jsonObject, "start_date");
        end_date = Commons.getJsonInt(jsonObject, "end_date");
        prize = Commons.getJsonInt(jsonObject, "prize");
        point_to_participate = Commons.getJsonInt(jsonObject, "point_to_participate");
        title = Commons.getJsonString(jsonObject, "title");
    }
}