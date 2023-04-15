package com.luta.trees.models;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class AirportModel implements Parcelable {

    public int id;
    public String code;
    public String name;
    public String cityCode;
    public String cityName;
    public String countryName;
    public String countryCode;
    public String timezone;
    public double lat;
    public double lon;
    public int numAirports;
    public String city;

    public static ArrayList<AirportModel> getAirports(JsonElement jsonElement) {
        ArrayList<AirportModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonObject) {
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            if (jsonObject != null) {
                JsonArray jsonArray = Commons.getJsonArray(jsonObject, "data");
                if (jsonArray != null) {
                    for (int i = 0; i < jsonArray.size(); i++) {
                        AirportModel dealsModel = new AirportModel();
                        dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                        dealsModels.add(dealsModel);
                    }
                }
            }
        }
        return dealsModels;
    }

    private void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        code = Commons.getJsonString(jsonObject, "code");
        name = Commons.getJsonString(jsonObject, "name");
        cityCode = Commons.getJsonString(jsonObject, "cityCode");
        cityName = Commons.getJsonString(jsonObject, "cityName");
        countryName = Commons.getJsonString(jsonObject, "countryName");
        countryCode = Commons.getJsonString(jsonObject, "countryCode");
        timezone = Commons.getJsonString(jsonObject, "timezone");
        lat = Commons.getJsonDouble(jsonObject, "lat");
        lon = Commons.getJsonDouble(jsonObject, "lon");
        numAirports = Commons.getJsonInt(jsonObject, "numAirports");
        city = Commons.getJsonString(jsonObject, "city");
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.id);
        dest.writeString(this.code);
        dest.writeString(this.name);
        dest.writeString(this.cityCode);
        dest.writeString(this.cityName);
        dest.writeString(this.countryName);
        dest.writeString(this.countryCode);
        dest.writeString(this.timezone);
        dest.writeDouble(this.lat);
        dest.writeDouble(this.lon);
        dest.writeInt(this.numAirports);
        dest.writeString(this.city);
    }

    public void readFromParcel(Parcel source) {
        this.id = source.readInt();
        this.code = source.readString();
        this.name = source.readString();
        this.cityCode = source.readString();
        this.cityName = source.readString();
        this.countryName = source.readString();
        this.countryCode = source.readString();
        this.timezone = source.readString();
        this.lat = source.readDouble();
        this.lon = source.readDouble();
        this.numAirports = source.readInt();
        this.city = source.readString();
    }

    public AirportModel() {
    }

    protected AirportModel(Parcel in) {
        this.id = in.readInt();
        this.code = in.readString();
        this.name = in.readString();
        this.cityCode = in.readString();
        this.cityName = in.readString();
        this.countryName = in.readString();
        this.countryCode = in.readString();
        this.timezone = in.readString();
        this.lat = in.readDouble();
        this.lon = in.readDouble();
        this.numAirports = in.readInt();
        this.city = in.readString();
    }

    public static final Creator<AirportModel> CREATOR = new Creator<AirportModel>() {
        @Override
        public AirportModel createFromParcel(Parcel source) {
            return new AirportModel(source);
        }

        @Override
        public AirportModel[] newArray(int size) {
            return new AirportModel[size];
        }
    };
}
