package com.luta.carbon.calculator.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

public class NewsLetterModel {

    public int id;
    public String newsletter_title;
    public String short_description;
    public String long_description;
    public String media_url;
    public String preview_url;
    public String newsletter_type;
    public String newsletter_status;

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
