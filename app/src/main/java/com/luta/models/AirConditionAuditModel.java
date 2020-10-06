package com.luta.models;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.utils.Commons;

public class AirConditionAuditModel {
    public AcAuditReportModel acAuditReportModel = new AcAuditReportModel();
    private int id;
    private int fk_user_id;
    private String current_furnace_age;
    private String state_name;
    private String city_name;
    private String postal_code;
    private String equivalent_trees_planted;
    private String status;

    public AirConditionAuditModel(int id, int fk_user_id, String current_furnace_age, String state_name, String city_name, String postal_code, String equivalent_trees_planted, String status) {
        this.id = id;
        this.fk_user_id = fk_user_id;
        this.current_furnace_age = current_furnace_age;
        this.state_name = state_name;
        this.city_name = city_name;
        this.postal_code = postal_code;
        this.equivalent_trees_planted = equivalent_trees_planted;
        this.status = status;
    }

    public AirConditionAuditModel() {

    }

    public static AirConditionAuditModel airConditionAuditModel(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            AirConditionAuditModel airConditionAuditModel = new AirConditionAuditModel();
            airConditionAuditModel.decodeJson(jsonElement.getAsJsonObject());
            return airConditionAuditModel;
        }
        return null;
    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        current_furnace_age = Commons.getJsonString(jsonObject, "current_furnace_age");
        state_name = Commons.getJsonString(jsonObject, "state_name");
        city_name = Commons.getJsonString(jsonObject, "city_name");
        postal_code = Commons.getJsonString(jsonObject, "postal_code");
        equivalent_trees_planted = Commons.getJsonString(jsonObject, "equivalent_trees_planted");
        status = Commons.getJsonString(jsonObject, "status");

        if (jsonObject.get("acAuditReport") != null && !jsonObject.get("acAuditReport").isJsonNull()) {
            acAuditReportModel.decodeJson(jsonObject.get("acAuditReport").getAsJsonObject());

        }
    }
}
