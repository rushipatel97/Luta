package com.luta.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.utils.Commons;

import java.util.ArrayList;

public class GetAllActivityAndGetEarningModel {
    private int id;
    private int fk_user_id;
    private String transaction_type;
    private String rewards_type;
    private int ghg_coins;
    private int third_party_coins;
    private String redem_type;
    private String status;
    private String air_mile_collector_number;

    public static ArrayList<GetAllActivityAndGetEarningModel> getAllActivityAndGetEarningModels(JsonElement jsonElement) {
        ArrayList<GetAllActivityAndGetEarningModel> getAllActivityAndGetEarningModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject j = jsonArray.get(i).getAsJsonObject();
                GetAllActivityAndGetEarningModel getAllActivityAndGetEarningModel = new GetAllActivityAndGetEarningModel();
                getAllActivityAndGetEarningModel.decodeJson(j);
                getAllActivityAndGetEarningModels.add(getAllActivityAndGetEarningModel);
            }
        }
        return getAllActivityAndGetEarningModels;

    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        transaction_type = Commons.getJsonString(jsonObject, "transaction_type");
        rewards_type = Commons.getJsonString(jsonObject, "rewards_type");
        ghg_coins = Commons.getJsonInt(jsonObject, "ghg_coins");
        third_party_coins = Commons.getJsonInt(jsonObject, "third_party_coins");
        redem_type = Commons.getJsonString(jsonObject, "redem_type");
        status = Commons.getJsonString(jsonObject, "status");
        air_mile_collector_number = Commons.getJsonString(jsonObject, "air_mile_collector_number");
    }
}
