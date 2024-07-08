package com.luta.trees.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class SurveyHeatCoolModel {

    public int id;
    public String question_title;
    public String option_type;
    public String option_1;
    public String option_text_1;
    public String option_text_2;
    public String option_text_3;
    public String option_text_4;
    public String option_2;
    public String option_3;
    public String option_4;

    public String step;
    public String type;
    public String is_for_recommendation;
    public SurveyAnswerModel userAnswers;

    public static ArrayList<SurveyHeatCoolModel> surveyHeatCoolModelList(JsonElement jsonElement) {
        ArrayList<SurveyHeatCoolModel> redemOptionModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject j = jsonArray.get(i).getAsJsonObject();
                SurveyHeatCoolModel redemOptionModel = new SurveyHeatCoolModel();
                redemOptionModel.decodeJson(j);
                redemOptionModels.add(redemOptionModel);
            }
        }
        return redemOptionModels;

    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        question_title = Commons.getJsonString(jsonObject, "question_title");
        option_1 = Commons.getJsonString(jsonObject, "option_1");
        option_2 = Commons.getJsonString(jsonObject, "option_2");
        option_3 = Commons.getJsonString(jsonObject, "option_3");
        option_4 = Commons.getJsonString(jsonObject, "option_4");
        option_text_1 = Commons.getJsonString(jsonObject, "option_text_1");
        option_text_2 = Commons.getJsonString(jsonObject, "option_text_2");
        option_text_3 = Commons.getJsonString(jsonObject, "option_text_3");
        option_text_4 = Commons.getJsonString(jsonObject, "option_text_4");
        step = Commons.getJsonString(jsonObject, "step");
        type = Commons.getJsonString(jsonObject, "type");
        is_for_recommendation = Commons.getJsonString(jsonObject, "is_for_recommendation");
        option_type = Commons.getJsonString(jsonObject, "option_type");

        JsonObject userAnswersTemp = Commons.getJsonObject(jsonObject, "userAnswers");

        if (userAnswersTemp != null) {
            userAnswers = SurveyAnswerModel.getUserAnswer(userAnswersTemp);
        }
    }
}