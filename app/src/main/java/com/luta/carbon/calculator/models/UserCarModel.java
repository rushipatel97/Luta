package com.luta.carbon.calculator.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

public class UserCarModel implements Parcelable {

    public CarModel carInfo = new CarModel();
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

        JsonObject carInfoObject = Commons.getJsonObject(jsonObject, "carInfo");
        if (carInfoObject != null) {
            carInfo = CarModel.getCarModel(carInfoObject);
        } else {
            carInfo = new CarModel();
        }
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.carInfo, flags);
        dest.writeInt(this.id);
        dest.writeInt(this.fk_user_id);
        dest.writeInt(this.fk_car_id);
        dest.writeString(this.car_type);
    }

    protected UserCarModel(Parcel in) {
        this.carInfo = in.readParcelable(CarModel.class.getClassLoader());
        this.id = in.readInt();
        this.fk_user_id = in.readInt();
        this.fk_car_id = in.readInt();
        this.car_type = in.readString();
    }

    public static final Creator<UserCarModel> CREATOR = new Creator<UserCarModel>() {
        @Override
        public UserCarModel createFromParcel(Parcel source) {
            return new UserCarModel(source);
        }

        @Override
        public UserCarModel[] newArray(int size) {
            return new UserCarModel[size];
        }
    };
}
