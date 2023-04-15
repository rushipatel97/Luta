package com.luta.trees.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class ContestQuestionModel implements Parcelable {

    public int id;
    public int fkContestId;
    public String question_title;
    public String question_knowledge_text;
    public String answer_option_1;
    public String answer_option_2;
    public String answer_option_3;
    public String answer_option_4;
    public String correct_answer_option;
    public String question_publish_date;
    public int HasAnsweredQuestion;

    public ContestQuestionModel() {
    }

    public static ArrayList<ContestQuestionModel> getQuestions(JsonElement jsonElement) {
        ArrayList<ContestQuestionModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                ContestQuestionModel dealsModel = new ContestQuestionModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                dealsModels.add(dealsModel);
            }
        }
        return dealsModels;
    }
    public static ArrayList<ContestQuestionModel> getQuestionsNotAnswered(JsonElement jsonElement) {
        ArrayList<ContestQuestionModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                ContestQuestionModel dealsModel = new ContestQuestionModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                if (dealsModel.HasAnsweredQuestion != 1) {
                    dealsModels.add(dealsModel);
                }
            }
        }
        return dealsModels;
    }

    private void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fkContestId = Commons.getJsonInt(jsonObject, "fkContestId");
        question_title = Commons.getJsonString(jsonObject, "question_title");
        question_knowledge_text = Commons.getJsonString(jsonObject, "question_knowledge_text");
        answer_option_1 = Commons.getJsonString(jsonObject, "answer_option_1");
        answer_option_2 = Commons.getJsonString(jsonObject, "answer_option_2");
        answer_option_3 = Commons.getJsonString(jsonObject, "answer_option_3");
        answer_option_4 = Commons.getJsonString(jsonObject, "answer_option_4");
        correct_answer_option = Commons.getJsonString(jsonObject, "correct_answer_option");
        question_publish_date = Commons.getJsonString(jsonObject, "question_publish_date");
        HasAnsweredQuestion = Commons.getJsonInt(jsonObject, "HasAnsweredQuestion");
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.id);
        dest.writeInt(this.fkContestId);
        dest.writeString(this.question_title);
        dest.writeString(this.question_knowledge_text);
        dest.writeString(this.answer_option_1);
        dest.writeString(this.answer_option_2);
        dest.writeString(this.answer_option_3);
        dest.writeString(this.answer_option_4);
        dest.writeString(this.correct_answer_option);
        dest.writeString(this.question_publish_date);
        dest.writeInt(this.HasAnsweredQuestion);
    }

    public void readFromParcel(Parcel source) {
        this.id = source.readInt();
        this.fkContestId = source.readInt();
        this.question_title = source.readString();
        this.question_knowledge_text = source.readString();
        this.answer_option_1 = source.readString();
        this.answer_option_2 = source.readString();
        this.answer_option_3 = source.readString();
        this.answer_option_4 = source.readString();
        this.correct_answer_option = source.readString();
        this.question_publish_date = source.readString();
        this.HasAnsweredQuestion = source.readInt();
    }

    protected ContestQuestionModel(Parcel in) {
        this.id = in.readInt();
        this.fkContestId = in.readInt();
        this.question_title = in.readString();
        this.question_knowledge_text = in.readString();
        this.answer_option_1 = in.readString();
        this.answer_option_2 = in.readString();
        this.answer_option_3 = in.readString();
        this.answer_option_4 = in.readString();
        this.correct_answer_option = in.readString();
        this.question_publish_date = in.readString();
        this.HasAnsweredQuestion = in.readInt();
    }

    public static final Creator<ContestQuestionModel> CREATOR = new Creator<ContestQuestionModel>() {
        @Override
        public ContestQuestionModel createFromParcel(Parcel source) {
            return new ContestQuestionModel(source);
        }

        @Override
        public ContestQuestionModel[] newArray(int size) {
            return new ContestQuestionModel[size];
        }
    };
}