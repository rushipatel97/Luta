package com.luta.models;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.utils.Commons;

public class QuestionModel {

    private int id;
    private int fkUserId;
    private String title;
    private String description;
    private String category;
    private int likeCount;
    private int replyCount;
    private int isLikeByYou;
    private int createdtimestamp;
    public UserModel userModel = new UserModel();


    public QuestionModel() {

    }

    public static QuestionModel questionModel(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            QuestionModel answerModel = new QuestionModel();
            answerModel.decodeJson(jsonElement.getAsJsonObject());
            return answerModel;
        }
        return null;
    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fkUserId = Commons.getJsonInt(jsonObject, "fkUserId");
        title = Commons.getJsonString(jsonObject, "title");
        description = Commons.getJsonString(jsonObject, "description");
        category = Commons.getJsonString(jsonObject, "category");
        likeCount = Commons.getJsonInt(jsonObject, "likeCount");
        replyCount = Commons.getJsonInt(jsonObject, "replyCount");
        isLikeByYou = Commons.getJsonInt(jsonObject, "isLikeByYou");
        createdtimestamp = Commons.getJsonInt(jsonObject, "createdtimestamp");

        if (jsonObject.get("user") != null && !jsonObject.get("user").isJsonNull()) {
            userModel.decodeJson(jsonObject.get("user").getAsJsonObject());
        }
    }
}
