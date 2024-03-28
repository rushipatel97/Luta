package com.luta.trees.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class OnBoardingQuestionModel implements Parcelable {

    public int id;
    public int fk_onboarding_question_group;
    public String question_text;
    public String answer_option_1;
    public String answer_option_2;
    public String answer_option_3;
    public String answer_option_4;
    public String correct_answer;
    public String HasAnsweredQuestion;

    public OnBoardingQuestionModel() {
    }

    public static ArrayList<OnBoardingQuestionModel> getQuestions(JsonElement jsonElement) {
        ArrayList<OnBoardingQuestionModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                OnBoardingQuestionModel dealsModel = new OnBoardingQuestionModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                dealsModels.add(dealsModel);
            }
        }
        return dealsModels;
    }

    public static ArrayList<OnBoardingQuestionModel> getQuestionsNotAnswered(JsonElement jsonElement) {
        ArrayList<OnBoardingQuestionModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                OnBoardingQuestionModel dealsModel = new OnBoardingQuestionModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                if (!dealsModel.HasAnsweredQuestion.equals("1")) {
                    dealsModels.add(dealsModel);
                }
            }
        }
        return dealsModels;
    }

    private void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_onboarding_question_group = Commons.getJsonInt(jsonObject, "fk_onboarding_question_group");
        question_text = Commons.getJsonString(jsonObject, "question_text");
        answer_option_1 = Commons.getJsonString(jsonObject, "answer_option_1");
        answer_option_2 = Commons.getJsonString(jsonObject, "answer_option_2");
        answer_option_3 = Commons.getJsonString(jsonObject, "answer_option_3");
        answer_option_4 = Commons.getJsonString(jsonObject, "answer_option_4");
        correct_answer = Commons.getJsonString(jsonObject, "correct_answer");
        HasAnsweredQuestion = Commons.getJsonString(jsonObject, "HasAnsweredQuestion");
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.id);
        dest.writeInt(this.fk_onboarding_question_group);
        dest.writeString(this.question_text);
        dest.writeString(this.answer_option_1);
        dest.writeString(this.answer_option_2);
        dest.writeString(this.answer_option_3);
        dest.writeString(this.answer_option_4);
        dest.writeString(this.correct_answer);
        dest.writeString(this.HasAnsweredQuestion);
    }

    public void readFromParcel(Parcel source) {
        this.id = source.readInt();
        this.fk_onboarding_question_group = source.readInt();
        this.question_text = source.readString();
        this.answer_option_1 = source.readString();
        this.answer_option_2 = source.readString();
        this.answer_option_3 = source.readString();
        this.answer_option_4 = source.readString();
        this.correct_answer = source.readString();
        this.HasAnsweredQuestion = source.readString();
    }

    protected OnBoardingQuestionModel(Parcel in) {
        this.id = in.readInt();
        this.fk_onboarding_question_group = in.readInt();
        this.question_text = in.readString();
        this.answer_option_1 = in.readString();
        this.answer_option_2 = in.readString();
        this.answer_option_3 = in.readString();
        this.answer_option_4 = in.readString();
        this.correct_answer = in.readString();
        this.HasAnsweredQuestion = in.readString();
    }

    public static final Creator<OnBoardingQuestionModel> CREATOR = new Creator<OnBoardingQuestionModel>() {
        @Override
        public OnBoardingQuestionModel createFromParcel(Parcel source) {
            return new OnBoardingQuestionModel(source);
        }

        @Override
        public OnBoardingQuestionModel[] newArray(int size) {
            return new OnBoardingQuestionModel[size];
        }
    };
}