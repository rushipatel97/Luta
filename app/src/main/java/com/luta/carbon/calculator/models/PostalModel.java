package com.luta.carbon.calculator.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

public class PostalModel {

    public int id;
    public String dealer_name;
    public String postal_code;
    public String state_name;

    public static ArrayList<PostalModel> getPostal(JsonElement jsonElement) {
        ArrayList<PostalModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                PostalModel dealsModel = new PostalModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                dealsModels.add(dealsModel);
            }
        }
        return dealsModels;
    }

    private void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        dealer_name = Commons.getJsonString(jsonObject, "dealer_name");
        postal_code = Commons.getJsonString(jsonObject, "postal_code");
        state_name = Commons.getJsonString(jsonObject, "state_name");
    }
}
