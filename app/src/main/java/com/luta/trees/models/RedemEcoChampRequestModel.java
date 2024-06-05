package com.luta.trees.models;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

public class RedemEcoChampRequestModel {
    public int id;

    public String fk_user_id;
    public int fk_redem_id;
    public int fk_monthly_draw_id;
    public int ghg_coins;

    public String rank;

    public RedemEcoChampRequestModel() {
    }

    public RedemEcoChampRequestModel(String fk_user_id, int fk_redem_id, int ghg_coins, int fk_monthly_draw_id) {
        this.fk_user_id = fk_user_id;
        this.fk_redem_id = fk_redem_id;
        this.ghg_coins = ghg_coins;
        this.fk_monthly_draw_id = fk_monthly_draw_id;
    }
    public static RedemEcoChampRequestModel redemOptionModel(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            RedemEcoChampRequestModel userCarModel = new RedemEcoChampRequestModel();
            userCarModel.decodeJson(jsonElement.getAsJsonObject());
            return userCarModel;
        }
        return null;
    }
    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        ghg_coins = Commons.getJsonInt(jsonObject, "ghg_coins");
        fk_redem_id = Commons.getJsonInt(jsonObject, "fk_redem_id");
    }
}
