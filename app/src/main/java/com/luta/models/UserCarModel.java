package com.luta.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.utils.Commons;

import java.util.ArrayList;

public class UserCarModel {
    public CarModel carModel = new CarModel();
    public int id;
    public int fk_user_id;
    public int fk_car_id;
    public String car_type;

    public UserCarModel(int id, int fk_user_id, int fk_car_id, String car_type) {
        this.id = id;
        this.fk_user_id = fk_user_id;
        this.fk_car_id = fk_car_id;
        this.car_type = car_type;
    }

    public UserCarModel() {

    }

    public static ArrayList<UserCarModel> userCarModels(JsonElement jsonElement) {
        ArrayList<UserCarModel> userCarModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject j = jsonArray.get(i).getAsJsonObject();
                UserCarModel userCarModel = new UserCarModel();
                userCarModel.decodeJson(j);
                userCarModels.add(userCarModel);
            }
        }
        return userCarModels;
    }

    public static UserCarModel userCarModel(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            UserCarModel userCarModel = new UserCarModel();
            userCarModel.decodeJson(jsonElement.getAsJsonObject());
            return userCarModel;
        }
        return null;
    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        fk_car_id = Commons.getJsonInt(jsonObject, "fk_car_id");
        car_type = Commons.getJsonString(jsonObject, "car_type");

        if (jsonObject.get("carInfo") != null && !jsonObject.get("carInfo").isJsonNull()) {
            carModel = CarModel.getCarModel(jsonObject.get("carInfo").getAsJsonObject());
        }
    }
}
