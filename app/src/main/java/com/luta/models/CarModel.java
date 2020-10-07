package com.luta.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.utils.Commons;

import java.util.ArrayList;

public class CarModel {
    public int id;
    public String car_make;
    public String car_model;
    public int car_year;
    public String vehicle_class;
    public int motor_size;
    public int co2_emission;

    public CarModel(int id, String car_make, String car_model, int car_year, String vehicle_class, int motor_size, int co2_emission) {
        this.id = id;
        this.car_make = car_make;
        this.car_model = car_model;
        this.car_year = car_year;
        this.vehicle_class = vehicle_class;
        this.motor_size = motor_size;
        this.co2_emission = co2_emission;
    }

    public CarModel() {

    }

    public static ArrayList<CarModel> getCarModels(JsonElement jsonElement) {
        ArrayList<CarModel> carModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject j = jsonArray.get(i).getAsJsonObject();
                CarModel carModel = new CarModel();
                carModel.decodeJson(j);
                carModels.add(carModel);
            }
        }
        return carModels;
    }

    public static CarModel getCarModel(JsonObject jsonObject) {
        CarModel carModel = new CarModel();
        if (jsonObject != null) {
            carModel.decodeJson(jsonObject);
        }
        return carModel;
    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        car_make = Commons.getJsonString(jsonObject, "car_make");
        car_model = Commons.getJsonString(jsonObject, "car_model");
        car_year = Commons.getJsonInt(jsonObject, "car_year");
        vehicle_class = Commons.getJsonString(jsonObject, "vehicle_class");
        motor_size = Commons.getJsonInt(jsonObject, "motor_size");
        co2_emission = Commons.getJsonInt(jsonObject, "co2_emission");
    }
}
