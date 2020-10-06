package com.luta.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.utils.Commons;

import java.util.ArrayList;

    public class NrCanAutoMobileAuditModel {
    private int id;
    private int fk_user_id;
    private int old_nr_can_car_id;
    private int new_nr_can_car_id;
    private String kilometer_per_year;
    private String old_nr_can_car_type;
    private String new_nr_can_car_type;
    private int equivalent_trees_planted;
    private String status;

    public NrCanAutoMobileAuditModel(int id, int fk_user_id, int old_nr_can_car_id, int new_nr_can_car_id, String kilometer_per_year, String old_nr_can_car_type, String new_nr_can_car_type, int equivalent_trees_planted, String status) {
        this.id = id;
        this.fk_user_id = fk_user_id;
        this.old_nr_can_car_id = old_nr_can_car_id;
        this.new_nr_can_car_id = new_nr_can_car_id;
        this.kilometer_per_year = kilometer_per_year;
        this.old_nr_can_car_type = old_nr_can_car_type;
        this.new_nr_can_car_type = new_nr_can_car_type;
        this.equivalent_trees_planted = equivalent_trees_planted;
        this.status = status;
    }

    public NrCanAutoMobileAuditModel() {

    }

    public static ArrayList<NrCanAutoMobileAuditModel> nrCanAutoMobileAuditModels(JsonElement jsonElement) {
        ArrayList<NrCanAutoMobileAuditModel> nrCanAutoMobileAuditModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject j = jsonArray.get(i).getAsJsonObject();
                NrCanAutoMobileAuditModel nrCanAutoMobileAuditModel = new NrCanAutoMobileAuditModel();
                nrCanAutoMobileAuditModel.decodeJson(j);
                nrCanAutoMobileAuditModels.add(nrCanAutoMobileAuditModel);
            }
        }
        return nrCanAutoMobileAuditModels;

    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        old_nr_can_car_id = Commons.getJsonInt(jsonObject, "old_nr_can_car_id");
        new_nr_can_car_id = Commons.getJsonInt(jsonObject, "new_nr_can_car_id");
        kilometer_per_year = Commons.getJsonString(jsonObject, "kilometer_per_year");
        old_nr_can_car_type = Commons.getJsonString(jsonObject, "old_nr_can_car_type");
        new_nr_can_car_type = Commons.getJsonString(jsonObject, "new_nr_can_car_type");
        equivalent_trees_planted = Commons.getJsonInt(jsonObject, "equivalent_trees_planted");
        status = Commons.getJsonString(jsonObject, "status");
    }
}

