package com.luta.carbon.calculator.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

public class TestDriveModel {

    public int id;
    public String name;
    public String email;
    public String phone_number;
    public String test_drive_brand;
    public String test_drive_model;
    public String preferred_dealer_location;
    public String province;
    public String city;
    public String postal_code;
    public String selected_day;
    public String selected_time;
    public String best_time_to_contact;
    public String like_to_be_contacted;

    public TestDriveModel(int id, String name, String email, String phone_number, String test_drive_brand, String test_drive_model, String preferred_dealer_location, String province, String city, String postal_code, String selected_day, String selected_time, String best_time_to_contact, String like_to_be_contacted) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone_number = phone_number;
        this.test_drive_brand = test_drive_brand;
        this.test_drive_model = test_drive_model;
        this.preferred_dealer_location = preferred_dealer_location;
        this.province = province;
        this.city = city;
        this.postal_code = postal_code;
        this.selected_day = selected_day;
        this.selected_time = selected_time;
        this.best_time_to_contact = best_time_to_contact;
        this.like_to_be_contacted = like_to_be_contacted;
    }

    public TestDriveModel() {

    }

    public static ArrayList<TestDriveModel> testDriveModels(JsonElement jsonElement) {
        ArrayList<TestDriveModel> testDriveModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject j = jsonArray.get(i).getAsJsonObject();
                TestDriveModel testDriveModel = new TestDriveModel();
                testDriveModel.decodeJson(j);
                testDriveModels.add(testDriveModel);
            }
        }
        return testDriveModels;

    }

    public static TestDriveModel testDriveModel(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            TestDriveModel testDriveModel = new TestDriveModel();
            testDriveModel.decodeJson(jsonElement.getAsJsonObject());
            return testDriveModel;
        }
        return null;
    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        name = Commons.getJsonString(jsonObject, "name");
        email = Commons.getJsonString(jsonObject, "email");
        phone_number = Commons.getJsonString(jsonObject, "phone_number");
        test_drive_brand = Commons.getJsonString(jsonObject, "test_drive_brand");
        test_drive_model = Commons.getJsonString(jsonObject, "test_drive_model");
        preferred_dealer_location = Commons.getJsonString(jsonObject, "preferred_dealer_location");
        province = Commons.getJsonString(jsonObject, "province");
        city = Commons.getJsonString(jsonObject, "city");
        postal_code = Commons.getJsonString(jsonObject, "postal_code");
        selected_day = Commons.getJsonString(jsonObject, "selected_day");
        selected_time = Commons.getJsonString(jsonObject, "selected_time");
        best_time_to_contact = Commons.getJsonString(jsonObject, "best_time_to_contact");
        like_to_be_contacted = Commons.getJsonString(jsonObject, "like_to_be_contacted");
    }
}