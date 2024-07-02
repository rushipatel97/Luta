package com.luta.trees.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class SurveyAnswerModel {

    public int id;
    public int fkUserId;
    public int fk_survey_question_id;
    public String user_submitted_answer;

    public SurveyAnswerModel(int fkUserId, int fk_survey_question_id, String user_submitted_answer) {
        this.fkUserId = fkUserId;
        this.fk_survey_question_id = fk_survey_question_id;
        this.user_submitted_answer = user_submitted_answer;
    }

    public SurveyAnswerModel() {

    }

    public static SurveyAnswerModel getUserAnswer(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            SurveyAnswerModel dealsModel = new SurveyAnswerModel();
            dealsModel.decodeJson(jsonElement.getAsJsonObject());
            return dealsModel;
        }
        return null;
    }

    public static ArrayList<SurveyAnswerModel> surveyAnswerModelList(JsonElement jsonElement) {
        ArrayList<SurveyAnswerModel> redemOptionModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject j = jsonArray.get(i).getAsJsonObject();
                SurveyAnswerModel redemOptionModel = new SurveyAnswerModel();
                redemOptionModel.decodeJson(j);
                redemOptionModels.add(redemOptionModel);
            }
        }
        return redemOptionModels;

    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fkUserId = Commons.getJsonInt(jsonObject, "fkUserId");
        fk_survey_question_id = Commons.getJsonInt(jsonObject, "fk_survey_question_id");
        user_submitted_answer = Commons.getJsonString(jsonObject, "user_submitted_answer");
    }
}