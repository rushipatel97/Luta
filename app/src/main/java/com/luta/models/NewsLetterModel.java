package com.luta.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.utils.Commons;

import java.util.ArrayList;

public class NewsLetterModel {
    private int id;
    private String newsletter_title;
    private String short_description;
    private String long_description;
    private String media_url;
    private String preview_url;
    private String newsletter_type;
    private String newsletter_status;

    public static ArrayList<NewsLetterModel> getNewsLetterModels(JsonElement jsonElement) {
        ArrayList<NewsLetterModel> newsLetterModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject j = jsonArray.get(i).getAsJsonObject();
                NewsLetterModel newsLetterModel = new NewsLetterModel();
                newsLetterModel.decodeJson(j);
                newsLetterModels.add(newsLetterModel);
            }
        }
        return newsLetterModels;
    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        newsletter_title = Commons.getJsonString(jsonObject, "newsletter_title");
        short_description = Commons.getJsonString(jsonObject, "short_description");
        long_description = Commons.getJsonString(jsonObject, "long_description");
        media_url = Commons.getJsonString(jsonObject, "media_url");
        preview_url = Commons.getJsonString(jsonObject, "preview_url");
        newsletter_type = Commons.getJsonString(jsonObject, "newsletter_type");
        newsletter_status = Commons.getJsonString(jsonObject, "newsletter_status");
    }
}
