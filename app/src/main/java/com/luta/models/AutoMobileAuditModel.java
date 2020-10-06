package com.luta.models;

import com.google.gson.JsonObject;
import com.luta.utils.Commons;

public class AutoMobileAuditModel {
    public VincentricCarModel vincentricCarModel = new VincentricCarModel();
    private int id;
    private int fk_user_id;
    private int user_car_vincentric_trimid;
    private int gasoline_car_vincentric_trimid;
    private int ev_car_vincentric_trimid;
    private String kilometer_travel_per_year;
    private String province;
    private double current_car_ghg_emission;
    private double current_car_cost;
    private int selected_car_id;
    private double selected_car_ghg_emission;
    private double selected_car_cost;
    private String yearofownership;
    private String status;

    public AutoMobileAuditModel(int id, int fk_user_id, int user_car_vincentric_trimid, int gasoline_car_vincentric_trimid, int ev_car_vincentric_trimid, String kilometer_travel_per_year, String province, double current_car_ghg_emission, double current_car_cost, int selected_car_id, double selected_car_ghg_emission, double selected_car_cost, String yearofownership, String status) {
        this.id = id;
        this.fk_user_id = fk_user_id;
        this.user_car_vincentric_trimid = user_car_vincentric_trimid;
        this.gasoline_car_vincentric_trimid = gasoline_car_vincentric_trimid;
        this.ev_car_vincentric_trimid = ev_car_vincentric_trimid;
        this.kilometer_travel_per_year = kilometer_travel_per_year;
        this.province = province;
        this.current_car_ghg_emission = current_car_ghg_emission;
        this.current_car_cost = current_car_cost;
        this.selected_car_id = selected_car_id;
        this.selected_car_ghg_emission = selected_car_ghg_emission;
        this.selected_car_cost = selected_car_cost;
        this.yearofownership = yearofownership;
        this.status = status;
    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        user_car_vincentric_trimid = Commons.getJsonInt(jsonObject, "user_car_vincentric_trimid");
        gasoline_car_vincentric_trimid = Commons.getJsonInt(jsonObject, "gasoline_car_vincentric_trimid");
        ev_car_vincentric_trimid = Commons.getJsonInt(jsonObject, "ev_car_vincentric_trimid");
        kilometer_travel_per_year = Commons.getJsonString(jsonObject, "kilometer_travel_per_year");
        province = Commons.getJsonString(jsonObject, "province");
        current_car_ghg_emission = Commons.getJsonDouble(jsonObject, "current_car_ghg_emission");
        current_car_cost = Commons.getJsonDouble(jsonObject, "current_car_cost");
        selected_car_id = Commons.getJsonInt(jsonObject, "selected_car_id");
        selected_car_ghg_emission = Commons.getJsonDouble(jsonObject, "selected_car_ghg_emission");
        selected_car_cost = Commons.getJsonDouble(jsonObject, "selected_car_cost");
        yearofownership = Commons.getJsonString(jsonObject, "yearofownership");
        status = Commons.getJsonString(jsonObject, "status");

        if (jsonObject.get("vincentric_used_car") != null && !jsonObject.get("vincentric_used_car").isJsonNull()) {
            vincentricCarModel.decodeJson(jsonObject.get("vincentric_used_car").getAsJsonObject());

        }

        if (jsonObject.get("vincentric_gasoline_car") != null && !jsonObject.get("vincentric_gasoline_car").isJsonNull()) {
            vincentricCarModel.decodeJson(jsonObject.get("vincentric_gasoline_car").getAsJsonObject());

        }

        if (jsonObject.get("vincentric_ev_phev_car") != null && !jsonObject.get("vincentric_ev_phev_car").isJsonNull()) {
            vincentricCarModel.decodeJson(jsonObject.get("vincentric_ev_phev_car").getAsJsonObject());

        }
    }
}