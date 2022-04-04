package com.luta.carbon.calculator.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

public class GetAllActivityAndGetEarningModel {
    public int id;
    public int fk_user_id;
    public String transaction_type;
    public String rewards_type;
    public int ghg_coins;
    public int third_party_coins;
    public String redem_type;
    public String status;
    public String air_mile_collector_number;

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
