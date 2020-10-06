package com.luta.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.utils.Commons;

import java.util.ArrayList;

public class FurnaceAuditModel {
    public FurnaceAuditReportModel furnaceAuditReportModel = new FurnaceAuditReportModel();
    private int id;
    private int fk_user_id;
    private String current_furnace_age;
    private String current_furnace_type;
    private String state_name;
    private String city_name;
    private String postal_code;
    private int equivalent_trees_planted;
    private String status;

    public FurnaceAuditModel(int id, int fk_user_id, String current_furnace_age, String current_furnace_type, String state_name, String city_name, String postal_code, int equivalent_trees_planted, String status) {
        this.id = id;
        this.fk_user_id = fk_user_id;
        this.current_furnace_age = current_furnace_age;
        this.current_furnace_type = current_furnace_type;
        this.state_name = state_name;
        this.city_name = city_name;
        this.postal_code = postal_code;
        this.equivalent_trees_planted = equivalent_trees_planted;
        this.status = status;
    }

    public FurnaceAuditModel() {

    }

    public static ArrayList<FurnaceAuditModel> furnaceAuditModels(JsonElement jsonElement) {
        ArrayList<FurnaceAuditModel> furnaceAuditModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject j = jsonArray.get(i).getAsJsonObject();
                FurnaceAuditModel furnaceAuditModel = new FurnaceAuditModel();
                furnaceAuditModel.decodeJson(j);
                furnaceAuditModels.add(furnaceAuditModel);
            }
        }
        return furnaceAuditModels;

    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        current_furnace_age = Commons.getJsonString(jsonObject, "current_furnace_age");
        current_furnace_type = Commons.getJsonString(jsonObject, "current_furnace_type");
        state_name = Commons.getJsonString(jsonObject, "state_name");
        city_name = Commons.getJsonString(jsonObject, "city_name");
        postal_code = Commons.getJsonString(jsonObject, "postal_code");
        equivalent_trees_planted = Commons.getJsonInt(jsonObject, "equivalent_trees_planted");
        status = Commons.getJsonString(jsonObject, "status");


        if (jsonObject.get("furanceAuditReport") != null && !jsonObject.get("furanceAuditReport").isJsonNull()) {
            furnaceAuditReportModel.decodeJson(jsonObject.get("furanceAuditReport").getAsJsonObject());

        }
    }
}
