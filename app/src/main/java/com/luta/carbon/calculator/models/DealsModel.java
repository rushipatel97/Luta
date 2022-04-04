package com.luta.carbon.calculator.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

public class DealsModel {
    public int id;
    public String banner_image_url;
    public String redirection_url;
    public String start_date;
    public String end_date;
    public String status;

    public static ArrayList<DealsModel> getDealsModel(JsonElement jsonElement) {
        ArrayList<DealsModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                DealsModel dealsModel = new DealsModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                dealsModels.add(dealsModel);
            }
        }
        return dealsModels;
    }

    private void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        banner_image_url = Commons.getJsonString(jsonObject, "banner_image_url");
        redirection_url = Commons.getJsonString(jsonObject, "redirection_url");
        start_date = Commons.getJsonString(jsonObject, "start_date");
        end_date = Commons.getJsonString(jsonObject, "end_date");
        status = Commons.getJsonString(jsonObject, "status");
    }
}
