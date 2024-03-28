package com.luta.trees.models;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

public class OnBoardingPostModel {

    public int fk_user_id;
    public int fk_onboarding_question_id;
    public int fk_onboarding_question_group;
    public int user_answer_option;
    public String is_answer_correct;


    public OnBoardingPostModel() {

    }

    public static OnBoardingPostModel getPostal(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            OnBoardingPostModel dealsModel = new OnBoardingPostModel();
            dealsModel.decodeJson(jsonElement.getAsJsonObject());
            return dealsModel;
        }
        return null;
    }

    public OnBoardingPostModel(int fk_user_id, int fk_onboarding_question_id, int fk_onboarding_question_group, int user_answer_option, String is_answer_correct) {
        this.fk_user_id = fk_user_id;
        this.fk_onboarding_question_id = fk_onboarding_question_id;
        this.fk_onboarding_question_group = fk_onboarding_question_group;
        this.user_answer_option = user_answer_option;
        this.is_answer_correct = is_answer_correct;
    }

    private void decodeJson(JsonObject jsonObject) {
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        fk_onboarding_question_id = Commons.getJsonInt(jsonObject, "fk_onboarding_question_id");
        fk_onboarding_question_group = Commons.getJsonInt(jsonObject, "fk_onboarding_question_group");
        user_answer_option = Commons.getJsonInt(jsonObject, "user_answer_option");
        is_answer_correct = Commons.getJsonString(jsonObject, "is_answer_correct");
    }
}