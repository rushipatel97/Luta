package com.luta.carbon.calculator.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

public class VincentricCarModel implements Parcelable {
    public int id;
    public int vc_trimid;
    public String car_make;
    public String car_model;
    public int car_year;
    public String series;
    public String body_style_name;
    public String ev_indicator;
    public String segment;
    public String tco;
    public String city_energy_consumed;
    public String highway_energy_consumed;
    public double co2wtt;
    public double co2ttw;

    public VincentricCarModel(int id, int vc_trimid, String car_make, String car_model, int car_year, String series, String body_style_name, String ev_indicator, String segment, String tco, String city_energy_consumed, String highway_energy_consumed) {
        this.id = id;
        this.vc_trimid = vc_trimid;
        this.car_make = car_make;
        this.car_model = car_model;
        this.car_year = car_year;
        this.series = series;
        this.body_style_name = body_style_name;
        this.ev_indicator = ev_indicator;
        this.segment = segment;
        this.tco = tco;
        this.city_energy_consumed = city_energy_consumed;
        this.highway_energy_consumed = highway_energy_consumed;
    }

    public VincentricCarModel() {

    }

    public static ArrayList<VincentricCarModel> vincentricCarModels(JsonElement jsonElement) {
        ArrayList<VincentricCarModel> vincentricCarModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject j = jsonArray.get(i).getAsJsonObject();
                VincentricCarModel vincentricCarModel = new VincentricCarModel();
                vincentricCarModel.decodeJson(j);
                vincentricCarModels.add(vincentricCarModel);
            }
        }
        return vincentricCarModels;

    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        vc_trimid = Commons.getJsonInt(jsonObject, "vc_trimid");
        car_make = Commons.getJsonString(jsonObject, "car_make");
        car_model = Commons.getJsonString(jsonObject, "car_model");
        car_year = Commons.getJsonInt(jsonObject, "car_year");
        series = Commons.getJsonString(jsonObject, "series");
        body_style_name = Commons.getJsonString(jsonObject, "body_style_name");
        ev_indicator = Commons.getJsonString(jsonObject, "ev_indicator");
        segment = Commons.getJsonString(jsonObject, "segment");
        tco = Commons.getJsonString(jsonObject, "tco");
        city_energy_consumed = Commons.getJsonString(jsonObject, "city_energy_consumed");
        highway_energy_consumed = Commons.getJsonString(jsonObject, "highway_energy_consumed");
        co2wtt = Commons.getJsonDouble(jsonObject, "co2wtt");
        co2ttw = Commons.getJsonDouble(jsonObject, "co2ttw");
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.id);
        dest.writeInt(this.vc_trimid);
        dest.writeString(this.car_make);
        dest.writeString(this.car_model);
        dest.writeInt(this.car_year);
        dest.writeString(this.series);
        dest.writeString(this.body_style_name);
        dest.writeString(this.ev_indicator);
        dest.writeString(this.segment);
        dest.writeString(this.tco);
        dest.writeString(this.city_energy_consumed);
        dest.writeString(this.highway_energy_consumed);
        dest.writeDouble(this.co2wtt);
        dest.writeDouble(this.co2ttw);
    }

    protected VincentricCarModel(Parcel in) {
        this.id = in.readInt();
        this.vc_trimid = in.readInt();
        this.car_make = in.readString();
        this.car_model = in.readString();
        this.car_year = in.readInt();
        this.series = in.readString();
        this.body_style_name = in.readString();
        this.ev_indicator = in.readString();
        this.segment = in.readString();
        this.tco = in.readString();
        this.city_energy_consumed = in.readString();
        this.highway_energy_consumed = in.readString();
        this.co2wtt = in.readDouble();
        this.co2ttw = in.readDouble();
    }

    public static final Creator<VincentricCarModel> CREATOR = new Creator<VincentricCarModel>() {
        @Override
        public VincentricCarModel createFromParcel(Parcel source) {
            return new VincentricCarModel(source);
        }

        @Override
        public VincentricCarModel[] newArray(int size) {
            return new VincentricCarModel[size];
        }
    };
}