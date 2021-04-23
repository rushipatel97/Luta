package com.luta.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.utils.Commons;

import java.util.ArrayList;

public class UserCategoryInfoModel {
    private int id;
    private int fkUserId;
    private String category;

    public UserCategoryInfoModel(int id, int fkUserId, String category) {
        this.id = id;
        this.fkUserId = fkUserId;
        this.category = category;
    }

    public UserCategoryInfoModel() {

    }

    public static ArrayList<UserCategoryInfoModel> userCategoryInfoModels(JsonElement jsonElement) {
        ArrayList<UserCategoryInfoModel> userCategoryInfoModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject j = jsonArray.get(i).getAsJsonObject();
                UserCategoryInfoModel userCategoryInfoModel = new UserCategoryInfoModel();
                userCategoryInfoModel.decodeJson(j);
                userCategoryInfoModels.add(userCategoryInfoModel);
            }
        }
        return userCategoryInfoModels;
    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fkUserId = Commons.getJsonInt(jsonObject, "fkUserId");
        category = Commons.getJsonString(jsonObject, "category");
    }
}