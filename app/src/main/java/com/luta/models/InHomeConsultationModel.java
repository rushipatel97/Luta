package com.luta.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.utils.Commons;

import java.util.ArrayList;

public class InHomeConsultationModel {
    private int id;
    private String name;
    private String email;
    private String address_line_1;
    private String address_line_2;
    private String province;
    private String postal_code;
    private String phone_number;
    private String best_time_to_contact;
    private String like_to_be_contacted;

    public InHomeConsultationModel(int id, String name, String email, String address_line_1, String address_line_2, String province, String postal_code, String phone_number, String best_time_to_contact, String like_to_be_contacted) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.address_line_1 = address_line_1;
        this.address_line_2 = address_line_2;
        this.province = province;
        this.postal_code = postal_code;
        this.phone_number = phone_number;
        this.best_time_to_contact = best_time_to_contact;
        this.like_to_be_contacted = like_to_be_contacted;
    }

    public InHomeConsultationModel() {

    }

    public static ArrayList<InHomeConsultationModel> inHomeConsultationModels(JsonElement jsonElement) {
        ArrayList<InHomeConsultationModel> inHomeConsultationModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject j = jsonArray.get(i).getAsJsonObject();
                InHomeConsultationModel inHomeConsultationModel = new InHomeConsultationModel();
                inHomeConsultationModel.decodeJson(j);
                inHomeConsultationModels.add(inHomeConsultationModel);
            }
        }
        return inHomeConsultationModels;

    }


    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        name = Commons.getJsonString(jsonObject, "name");
        email = Commons.getJsonString(jsonObject, "email");
        address_line_1 = Commons.getJsonString(jsonObject, "address_line_1");
        address_line_2 = Commons.getJsonString(jsonObject, "address_line_2");
        province = Commons.getJsonString(jsonObject, "province");
        postal_code = Commons.getJsonString(jsonObject, "postal_code");
        phone_number = Commons.getJsonString(jsonObject, "phone_number");
        best_time_to_contact = Commons.getJsonString(jsonObject, "best_time_to_contact");
        like_to_be_contacted = Commons.getJsonString(jsonObject, "like_to_be_contacted");
    }
}