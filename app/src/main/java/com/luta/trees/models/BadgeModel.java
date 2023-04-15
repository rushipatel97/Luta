package com.luta.trees.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class BadgeModel {

    public int id;
    public int fk_user_id;
    public String badge_name;
    public String badge_image;
    public String badge_type;
    public int count;

    public BadgeModel(int id, int fk_user_id, String badge_name, String badge_image, String badge_type) {
        this.id = id;
        this.fk_user_id = fk_user_id;
        this.badge_name = badge_name;
        this.badge_image = badge_image;
        this.badge_type = badge_type;
    }

    public BadgeModel() {
    }

    public static ArrayList<BadgeModel> getBadges(JsonElement jsonElement) {
        ArrayList<BadgeModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                BadgeModel dealsModel = new BadgeModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                dealsModels.add(dealsModel);
            }
        }
        return dealsModels;
    }

    private void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        badge_image = Commons.getJsonString(jsonObject, "badge_image");
        badge_name = Commons.getJsonString(jsonObject, "badge_name");
        badge_type = Commons.getJsonString(jsonObject, "badge_type");
        count = Commons.getJsonInt(jsonObject, "count");
    }
}