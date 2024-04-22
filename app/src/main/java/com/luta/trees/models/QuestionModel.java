package com.luta.trees.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class QuestionModel implements Parcelable {

    public int id;
    public int fkUserId;
    public String title;
    public String description;
    public String category;
    public int likeCount;
    public int dislikeCount;
    public int replyCount;
    public int isLikeByYou;
    public int isDisLikeByYou;
    public int isQuestionMuteByYou;
    public int viewCount;
    public long createdtimestamp;
    public String metaUrl;
    public String metaImage;
    public String metaTitle;
    public String metaDescription;
    public int isQuestionFlagByYou;
    public UserModel userModel = new UserModel();
    public ArrayList<MediaPostModel> MediaPostInfo = new ArrayList<>();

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

    public static ArrayList<QuestionModel> getQuestionModels(JsonElement jsonElement) {
        ArrayList<QuestionModel> questionModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                QuestionModel answerModel = new QuestionModel();
                answerModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                questionModels.add(answerModel);
            }
            return questionModels;
        }
        return questionModels;
    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fkUserId = Commons.getJsonInt(jsonObject, "fkUserId");
        title = Commons.getJsonString(jsonObject, "title");
        description = Commons.getJsonString(jsonObject, "description");
        category = Commons.getJsonString(jsonObject, "category");
        likeCount = Commons.getJsonInt(jsonObject, "likeCount");
        dislikeCount = Commons.getJsonInt(jsonObject, "dislikeCount");
        replyCount = Commons.getJsonInt(jsonObject, "replyCount");
        isLikeByYou = Commons.getJsonInt(jsonObject, "isLikeByYou");
        isDisLikeByYou = Commons.getJsonInt(jsonObject, "isDisLikeByYou");
        isQuestionMuteByYou = Commons.getJsonInt(jsonObject, "isQuestionMuteByYou");
        viewCount = Commons.getJsonInt(jsonObject, "viewCount");
        createdtimestamp = Commons.getJsonLong(jsonObject, "createdtimestamp");
        metaUrl = Commons.getJsonString(jsonObject, "metaUrl");
        metaImage = Commons.getJsonString(jsonObject, "metaImage");
        metaTitle = Commons.getJsonString(jsonObject, "metaTitle");
        metaDescription = Commons.getJsonString(jsonObject, "metaDescription");
        isQuestionFlagByYou = Commons.getJsonInt(jsonObject, "isFlagPostByYou");

        if (description.equalsIgnoreCase("0")){
            description = "";
        }

        MediaPostInfo = new ArrayList<>();

        JsonArray MediaPostInfoJs = Commons.getJsonArray(jsonObject, "MediaPostInfo");
        if (MediaPostInfoJs != null) {
            MediaPostInfo = MediaPostModel.getMediaPosts(MediaPostInfoJs);
        }

        JsonObject user = Commons.getJsonObject(jsonObject, "user");
        userModel = new UserModel();
        if (user != null) {
            userModel.decodeJson(user);
        }
    }

    public QuestionModel(int id, int fkUserId, String title, String description, String category, int likeCount, int replyCount, int isLikeByYou, int isQuestionMuteByYou, long createdtimestamp, UserModel userModel) {
        this.id = id;
        this.fkUserId = fkUserId;
        this.title = title;
        this.description = description;
        this.category = category;
        this.likeCount = likeCount;
        this.replyCount = replyCount;
        this.isLikeByYou = isLikeByYou;
        this.isQuestionMuteByYou = isQuestionMuteByYou;
        this.createdtimestamp = createdtimestamp;
        this.userModel = userModel;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.id);
        dest.writeInt(this.fkUserId);
        dest.writeString(this.title);
        dest.writeString(this.description);
        dest.writeString(this.category);
        dest.writeInt(this.likeCount);
        dest.writeInt(this.dislikeCount);
        dest.writeInt(this.replyCount);
        dest.writeInt(this.isLikeByYou);
        dest.writeInt(this.isDisLikeByYou);
        dest.writeInt(this.isQuestionMuteByYou);
        dest.writeInt(this.viewCount);
        dest.writeLong(this.createdtimestamp);
        dest.writeString(this.metaUrl);
        dest.writeString(this.metaImage);
        dest.writeString(this.metaTitle);
        dest.writeString(this.metaDescription);
        dest.writeInt(this.isQuestionFlagByYou);
        dest.writeParcelable(this.userModel, flags);
        dest.writeTypedList(this.MediaPostInfo);
    }

    public void readFromParcel(Parcel source) {
        this.id = source.readInt();
        this.fkUserId = source.readInt();
        this.title = source.readString();
        this.description = source.readString();
        this.category = source.readString();
        this.likeCount = source.readInt();
        this.dislikeCount = source.readInt();
        this.replyCount = source.readInt();
        this.isLikeByYou = source.readInt();
        this.isDisLikeByYou = source.readInt();
        this.isQuestionMuteByYou = source.readInt();
        this.viewCount = source.readInt();
        this.createdtimestamp = source.readLong();
        this.metaUrl = source.readString();
        this.metaImage = source.readString();
        this.metaTitle = source.readString();
        this.metaDescription = source.readString();
        this.isQuestionFlagByYou = source.readInt();
        this.userModel = source.readParcelable(UserModel.class.getClassLoader());
        this.MediaPostInfo = source.createTypedArrayList(MediaPostModel.CREATOR);
    }

    protected QuestionModel(Parcel in) {
        this.id = in.readInt();
        this.fkUserId = in.readInt();
        this.title = in.readString();
        this.description = in.readString();
        this.category = in.readString();
        this.likeCount = in.readInt();
        this.dislikeCount = in.readInt();
        this.replyCount = in.readInt();
        this.isLikeByYou = in.readInt();
        this.isDisLikeByYou = in.readInt();
        this.isQuestionMuteByYou = in.readInt();
        this.viewCount = in.readInt();
        this.createdtimestamp = in.readLong();
        this.metaUrl = in.readString();
        this.metaImage = in.readString();
        this.metaTitle = in.readString();
        this.metaDescription = in.readString();
        this.isQuestionFlagByYou = in.readInt();
        this.userModel = in.readParcelable(UserModel.class.getClassLoader());
        this.MediaPostInfo = in.createTypedArrayList(MediaPostModel.CREATOR);
    }

    public static final Creator<QuestionModel> CREATOR = new Creator<QuestionModel>() {
        @Override
        public QuestionModel createFromParcel(Parcel source) {
            return new QuestionModel(source);
        }

        @Override
        public QuestionModel[] newArray(int size) {
            return new QuestionModel[size];
        }
    };
}
