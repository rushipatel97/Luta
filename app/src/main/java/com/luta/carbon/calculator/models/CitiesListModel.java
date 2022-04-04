package com.luta.carbon.calculator.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

public class CitiesListModel {
    public int id;
    public int state_id;
    public String city_name;

    public static ArrayList<CitiesListModel> citiesListModels(JsonElement jsonElement) {
        ArrayList<CitiesListModel> citiesListModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject j = jsonArray.get(i).getAsJsonObject();
                CitiesListModel citiesListModel = new CitiesListModel();
                citiesListModel.decodeJson(j);
                citiesListModels.add(citiesListModel);
            }
        }
        return citiesListModels;

    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        state_id = Commons.getJsonInt(jsonObject, "state_id");
        city_name = Commons.getJsonString(jsonObject, "city_name");
    }
}