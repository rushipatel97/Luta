package com.luta.trees.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class PostModel {

    public int fkUserId;
    public int fkContestId;
    public int fkQuestionId;
    public String user_submitted_answer;
    public String isCorrectAnswer;
    public String user_earned_point;


    public PostModel() {

    }

    public static PostModel getPostal(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            PostModel dealsModel = new PostModel();
            dealsModel.decodeJson(jsonElement.getAsJsonObject());
            return dealsModel;
        }
        return null;
    }

    public PostModel(int fkUserId, int fkContestId, int fkQuestionId, String user_submitted_answer, String isCorrectAnswer) {
        this.fkUserId = fkUserId;
        this.fkContestId = fkContestId;
        this.fkQuestionId = fkQuestionId;
        this.user_submitted_answer = user_submitted_answer;
        this.isCorrectAnswer = isCorrectAnswer;
    }

    private void decodeJson(JsonObject jsonObject) {
        fkUserId = Commons.getJsonInt(jsonObject, "fkUserId");
        fkContestId = Commons.getJsonInt(jsonObject, "fkContestId");
        fkQuestionId = Commons.getJsonInt(jsonObject, "fkQuestionId");
        user_submitted_answer = Commons.getJsonString(jsonObject, "user_submitted_answer");
        isCorrectAnswer = Commons.getJsonString(jsonObject, "isCorrectAnswer");
        user_earned_point = Commons.getJsonString(jsonObject, "user_earned_point");
    }
}