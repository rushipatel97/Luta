package com.luta.carbon.calculator.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

public class BranchModel {

    public int id;
    public String name;
    public String code;

    public static ArrayList<BranchModel> getBranches(JsonElement jsonElement) {
        ArrayList<BranchModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                BranchModel dealsModel = new BranchModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                dealsModels.add(dealsModel);
            }
        }
        return dealsModels;
    }

    private void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        name = Commons.getJsonString(jsonObject, "name");
        code = Commons.getJsonString(jsonObject, "code");
    }
}
