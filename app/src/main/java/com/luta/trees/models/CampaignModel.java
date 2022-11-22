package com.luta.trees.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class CampaignModel {

    public int id;
    public String title;
    public String description;
    public String image;
    public String url;
    public String status;
    public String created;
    public String updated;
    public long creationTimestamp;

    public static ArrayList<CampaignModel> getCampaigns(JsonElement jsonElement) {
        ArrayList<CampaignModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                CampaignModel dealsModel = new CampaignModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                dealsModels.add(dealsModel);
            }
        }
        return dealsModels;
    }

    private void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        title = Commons.getJsonString(jsonObject, "title");
        description = Commons.getJsonString(jsonObject, "description");
        image = Commons.getJsonString(jsonObject, "image");
        url = Commons.getJsonString(jsonObject, "url");
        status = Commons.getJsonString(jsonObject, "status");
        created = Commons.getJsonString(jsonObject, "created");
        updated = Commons.getJsonString(jsonObject, "updated");
        creationTimestamp = Commons.getJsonLong(jsonObject, "creationTimestamp");
    }
}
