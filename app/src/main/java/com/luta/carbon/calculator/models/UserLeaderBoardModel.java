package com.luta.carbon.calculator.models;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

public class UserLeaderBoardModel {

    public int current_rank;
    public double co2consumption;
    public int previous_rank;

    public static UserLeaderBoardModel getUserLeaderboard(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            UserLeaderBoardModel dealsModel = new UserLeaderBoardModel();
            dealsModel.decodeJson(jsonElement.getAsJsonObject());
            return dealsModel;
        }
        return null;
    }

    private void decodeJson(JsonObject jsonObject) {
        current_rank = Commons.getJsonInt(jsonObject, "current_rank");
        co2consumption = Commons.getJsonDouble(jsonObject, "co2consumption");
        previous_rank = Commons.getJsonInt(jsonObject, "previous_rank");
    }
}
