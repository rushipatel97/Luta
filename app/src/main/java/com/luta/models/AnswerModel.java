package com.luta.models;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.utils.Commons;

public class AnswerModel {

    private int id;
    private int fkUserId;
    private String answer;
    private int fkParentAnswerId;
    private int likeCount;
    private int replyCount;
    private int fkQuestionId;
    private int isLikeByYou;
    private int createdtimestamp;
    public UserModel userModel = new UserModel();

    public AnswerModel(int id, int fkUserId, String answer, int fkParentAnswerId, int likeCount, int replyCount, int fkQuestionId, int isLikeByYou, int createdtimestamp) {
        this.id = id;
        this.fkUserId = fkUserId;
        this.answer = answer;
        this.fkParentAnswerId = fkParentAnswerId;
        this.likeCount = likeCount;
        this.replyCount = replyCount;
        this.fkQuestionId = fkQuestionId;
        this.isLikeByYou = isLikeByYou;
        this.createdtimestamp = createdtimestamp;
    }

    public AnswerModel() {

    }

    public static AnswerModel answerModel(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            AnswerModel answerModel = new AnswerModel();
            answerModel.decodeJson(jsonElement.getAsJsonObject());
            return answerModel;
        }
        return null;
    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fkUserId = Commons.getJsonInt(jsonObject, "fkUserId");
        answer = Commons.getJsonString(jsonObject, "answer");
        fkParentAnswerId = Commons.getJsonInt(jsonObject, "fkParentAnswerId");
        likeCount = Commons.getJsonInt(jsonObject, "likeCount");
        replyCount = Commons.getJsonInt(jsonObject, "replyCount");
        fkQuestionId = Commons.getJsonInt(jsonObject, "fkQuestionId");
        isLikeByYou = Commons.getJsonInt(jsonObject, "isLikeByYou");
        createdtimestamp = Commons.getJsonInt(jsonObject, "createdtimestamp");

        if (jsonObject.get("userinfo") != null && !jsonObject.get("userinfo").isJsonNull()) {
            userModel.decodeJson(jsonObject.get("userinfo").getAsJsonObject());
        }
    }
}
