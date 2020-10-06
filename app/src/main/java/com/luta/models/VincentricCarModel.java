package com.luta.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.utils.Commons;

import java.util.ArrayList;

public class VincentricCarModel {
    private int id;
    private int vc_trimid;
    private String car_make;
    private String car_model;
    private int car_year;
    private String series;
    private String body_style_name;
    private String ev_indicator;
    private String segment;
    private String tco;
    private String city_energy_consumed;
    private String highway_energy_consumed;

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
    }
}