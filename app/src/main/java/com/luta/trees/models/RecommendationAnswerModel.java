package com.luta.trees.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class RecommendationAnswerModel {

    public String house_type;
    public String cool_option_type;
    public String heat_option_type;
    public String approximate_floor_area;



    public RecommendationAnswerModel() {

    }

    public RecommendationAnswerModel(String house_type, String cool_option_type, String heat_option_type, String approximate_floor_area) {
        this.house_type = house_type;
        this.cool_option_type = cool_option_type;
        this.heat_option_type = heat_option_type;
        this.approximate_floor_area = approximate_floor_area;
    }

    public static RecommendationAnswerModel getUserAnswer(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            RecommendationAnswerModel dealsModel = new RecommendationAnswerModel();
            dealsModel.decodeJson(jsonElement.getAsJsonObject());
            return dealsModel;
        }
        return null;
    }

    public static ArrayList<RecommendationAnswerModel> surveyAnswerModelList(JsonElement jsonElement) {
        ArrayList<RecommendationAnswerModel> redemOptionModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject j = jsonArray.get(i).getAsJsonObject();
                RecommendationAnswerModel redemOptionModel = new RecommendationAnswerModel();
                redemOptionModel.decodeJson(j);
                redemOptionModels.add(redemOptionModel);
            }
        }
        return redemOptionModels;

    }

    public void decodeJson(JsonObject jsonObject) {
        house_type = Commons.getJsonString(jsonObject, "house_type");
        cool_option_type = Commons.getJsonString(jsonObject, "cool_option_type");
        heat_option_type = Commons.getJsonString(jsonObject, "heat_option_type");
        approximate_floor_area = Commons.getJsonString(jsonObject, "approximate_floor_area");
    }
}