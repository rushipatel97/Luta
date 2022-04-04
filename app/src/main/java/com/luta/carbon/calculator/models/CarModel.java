package com.luta.carbon.calculator.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

public class CarModel implements Parcelable {
    public int id;
    public String car_make;
    public String car_model;
    public String transmission;
    public int car_year;
    public String vehicle_class;
    public int motor_size;
    public double engine_size;
    public double co2_emission;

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
                CarModel carModel = new CarModel();
                carModel.decodeJson(jsonArray.get(i).getAsJsonObject());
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
        transmission = Commons.getJsonString(jsonObject, "transmission");
        car_year = Commons.getJsonInt(jsonObject, "car_year");
        vehicle_class = Commons.getJsonString(jsonObject, "vehicle_class");
        motor_size = Commons.getJsonInt(jsonObject, "motor_size");
        co2_emission = Commons.getJsonDouble(jsonObject, "co2_emission");
        engine_size = Commons.getJsonDouble(jsonObject, "engine_size");
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.id);
        dest.writeString(this.car_make);
        dest.writeString(this.car_model);
        dest.writeString(this.transmission);
        dest.writeInt(this.car_year);
        dest.writeString(this.vehicle_class);
        dest.writeInt(this.motor_size);
        dest.writeDouble(this.engine_size);
        dest.writeDouble(this.co2_emission);
    }

    public void readFromParcel(Parcel source) {
        this.id = source.readInt();
        this.car_make = source.readString();
        this.car_model = source.readString();
        this.transmission = source.readString();
        this.car_year = source.readInt();
        this.vehicle_class = source.readString();
        this.motor_size = source.readInt();
        this.engine_size = source.readDouble();
        this.co2_emission = source.readDouble();
    }

    protected CarModel(Parcel in) {
        this.id = in.readInt();
        this.car_make = in.readString();
        this.car_model = in.readString();
        this.transmission = in.readString();
        this.car_year = in.readInt();
        this.vehicle_class = in.readString();
        this.motor_size = in.readInt();
        this.engine_size = in.readDouble();
        this.co2_emission = in.readDouble();
    }

    public static final Creator<CarModel> CREATOR = new Creator<CarModel>() {
        @Override
        public CarModel createFromParcel(Parcel source) {
            return new CarModel(source);
        }

        @Override
        public CarModel[] newArray(int size) {
            return new CarModel[size];
        }
    };
}
