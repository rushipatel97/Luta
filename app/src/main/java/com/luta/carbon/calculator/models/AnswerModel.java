package com.luta.carbon.calculator.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

public class AnswerModel implements Parcelable {

    public int id;
    public int fkUserId;
    public String answer;
    public String listuserid;
    public int fkParentAnswerId;
    public int likeCount;
    public int dislikeCount;
    public int replyCount;
    public int fkQuestionId;
    public int isLikeByYou;
    public int isDisLikeByYou;
    public long createdtimestamp;
    public UserModel userModel = new UserModel();
    public ArrayList<MediaPostModel> MediaPostInfo = new ArrayList<>();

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

    public static ArrayList<AnswerModel> answerModels(JsonElement jsonElement) {
        ArrayList<AnswerModel> answerModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                AnswerModel answerModel = new AnswerModel();
                answerModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                answerModels.add(answerModel);
            }
            return answerModels;
        }
        return answerModels;
    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fkUserId = Commons.getJsonInt(jsonObject, "fkUserId");
        answer = Commons.getJsonString(jsonObject, "answer");
        fkParentAnswerId = Commons.getJsonInt(jsonObject, "fkParentAnswerId");
        likeCount = Commons.getJsonInt(jsonObject, "likeCount");
        dislikeCount = Commons.getJsonInt(jsonObject, "dislikeCount");
        replyCount = Commons.getJsonInt(jsonObject, "replyCount");
        fkQuestionId = Commons.getJsonInt(jsonObject, "fkQuestionId");
        isLikeByYou = Commons.getJsonInt(jsonObject, "isLikeByYou");
        isDisLikeByYou = Commons.getJsonInt(jsonObject, "isDisLikeByYou");
        createdtimestamp = Commons.getJsonLong(jsonObject, "createdtimestamp");

        if (jsonObject.get("user") != null && !jsonObject.get("user").isJsonNull()) {
            userModel.decodeJson(jsonObject.get("user").getAsJsonObject());
        }

        MediaPostInfo = new ArrayList<>();
        JsonArray jsonArray = Commons.getJsonArray(jsonObject, "MediaPostInfo");
        if (jsonArray != null) {
            MediaPostInfo = MediaPostModel.getMediaPosts(jsonArray);
        }
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.id);
        dest.writeInt(this.fkUserId);
        dest.writeString(this.answer);
        dest.writeString(this.listuserid);
        dest.writeInt(this.fkParentAnswerId);
        dest.writeInt(this.likeCount);
        dest.writeInt(this.dislikeCount);
        dest.writeInt(this.replyCount);
        dest.writeInt(this.fkQuestionId);
        dest.writeInt(this.isLikeByYou);
        dest.writeInt(this.isDisLikeByYou);
        dest.writeLong(this.createdtimestamp);
        dest.writeParcelable(this.userModel, flags);
        dest.writeTypedList(this.MediaPostInfo);
    }

    public void readFromParcel(Parcel source) {
        this.id = source.readInt();
        this.fkUserId = source.readInt();
        this.answer = source.readString();
        this.listuserid = source.readString();
        this.fkParentAnswerId = source.readInt();
        this.likeCount = source.readInt();
        this.dislikeCount = source.readInt();
        this.replyCount = source.readInt();
        this.fkQuestionId = source.readInt();
        this.isLikeByYou = source.readInt();
        this.isDisLikeByYou = source.readInt();
        this.createdtimestamp = source.readLong();
        this.userModel = source.readParcelable(UserModel.class.getClassLoader());
        this.MediaPostInfo = source.createTypedArrayList(MediaPostModel.CREATOR);
    }

    protected AnswerModel(Parcel in) {
        this.id = in.readInt();
        this.fkUserId = in.readInt();
        this.answer = in.readString();
        this.listuserid = in.readString();
        this.fkParentAnswerId = in.readInt();
        this.likeCount = in.readInt();
        this.dislikeCount = in.readInt();
        this.replyCount = in.readInt();
        this.fkQuestionId = in.readInt();
        this.isLikeByYou = in.readInt();
        this.isDisLikeByYou = in.readInt();
        this.createdtimestamp = in.readLong();
        this.userModel = in.readParcelable(UserModel.class.getClassLoader());
        this.MediaPostInfo = in.createTypedArrayList(MediaPostModel.CREATOR);
    }

    public static final Creator<AnswerModel> CREATOR = new Creator<AnswerModel>() {
        @Override
        public AnswerModel createFromParcel(Parcel source) {
            return new AnswerModel(source);
        }

        @Override
        public AnswerModel[] newArray(int size) {
            return new AnswerModel[size];
        }
    };
}
