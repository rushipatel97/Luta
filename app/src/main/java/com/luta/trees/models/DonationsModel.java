package com.luta.trees.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class DonationsModel {

    public int id;
    public double amount;
    public String number_of_trees;
    public String title;
    public String description;
    public long creationTimestamp;
    public int quantity;

    public DonationsModel() {
    }

    public static ArrayList<DonationsModel> getDonations(JsonElement jsonElement) {
        ArrayList<DonationsModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                DonationsModel dealsModel = new DonationsModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                dealsModels.add(dealsModel);
            }
        }
        return dealsModels;
    }

    private void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        amount = Commons.getJsonDouble(jsonObject, "amount");
        number_of_trees = Commons.getJsonString(jsonObject, "number_of_trees");
        title = Commons.getJsonString(jsonObject, "title");
        description = Commons.getJsonString(jsonObject, "description");
        creationTimestamp = Commons.getJsonLong(jsonObject, "creationTimestamp");
    }
}