package com.luta.trees.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class ListCommentModel implements Parcelable {

    public int id;
    public int fk_post_id;
    public int fk_comment_id;

    public int isLikeByYou;

    public int fkUserId;
    public String comment;
    public String listuserid;

    public String comment_type;
    public String comment_status;

    public int likeCount;
    public int dislikeCount;

    public int replyCount;

    public long createdtimestamp;

    public UserModel userModel = new UserModel();
    public ArrayList<MediaPostModel> MediaPostInfo = new ArrayList<>();

    public ListCommentModel(int id, int fk_post_id, String answer, String comment_type,String comment_status, int likeCount, int replyCount, int createdtimestamp) {
        this.id = id;
        this.fk_post_id = fk_post_id;
        this.comment = answer;
        this.comment_type = comment_type;
        this.comment_status = comment_status;
        this.likeCount = likeCount;
        this.replyCount = replyCount;
        this.createdtimestamp = createdtimestamp;
    }

    public ListCommentModel() {

    }

    public static ListCommentModel listCommentModel(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            ListCommentModel listCommentModel = new ListCommentModel();
            listCommentModel.decodeJson(jsonElement.getAsJsonObject());
            return listCommentModel;
        }
        return null;
    }

    public static ArrayList<ListCommentModel> listCommentModels(JsonElement jsonElement) {
        ArrayList<ListCommentModel> listCommentModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                ListCommentModel listCommentModel = new ListCommentModel();
                listCommentModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                listCommentModels.add(listCommentModel);
            }
            return listCommentModels;
        }
        return listCommentModels;
    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_post_id = Commons.getJsonInt(jsonObject, "fk_post_id");
        fk_comment_id = Commons.getJsonInt(jsonObject, "fk_comment_id");
        comment = Commons.getJsonString(jsonObject, "comment");
        listuserid = Commons.getJsonString(jsonObject, "listuserid");
        comment_type = Commons.getJsonString(jsonObject, "comment_type");
        comment_status = Commons.getJsonString(jsonObject, "comment_status");
        likeCount = Commons.getJsonInt(jsonObject, "likeCount");
        isLikeByYou = Commons.getJsonInt(jsonObject, "isLikeByYou");
        fkUserId = Commons.getJsonInt(jsonObject, "fkUserId");
        dislikeCount = Commons.getJsonInt(jsonObject, "dislikeCount");
        replyCount = Commons.getJsonInt(jsonObject, "replyCount");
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
        dest.writeInt(this.fk_post_id);
        dest.writeInt(this.isLikeByYou);
        dest.writeInt(this.fkUserId);
        dest.writeInt(this.fk_comment_id);
        dest.writeString(this.comment);
        dest.writeString(this.listuserid);
        dest.writeString(this.comment_type);
        dest.writeString(this.comment_status);
        dest.writeInt(this.likeCount);
        dest.writeInt(this.dislikeCount);
        dest.writeInt(this.replyCount);
        dest.writeLong(this.createdtimestamp);
        dest.writeParcelable(this.userModel, flags);
        dest.writeTypedList(this.MediaPostInfo);
    }

    public void readFromParcel(Parcel source) {
        this.id = source.readInt();
        this.fk_post_id = source.readInt();
        this.isLikeByYou = source.readInt();
        this.fkUserId = source.readInt();
        this.fk_comment_id = source.readInt();
        this.comment = source.readString();
        this.listuserid = source.readString();
        this.comment_type = source.readString();
        this.comment_status = source.readString();
        this.likeCount = source.readInt();
        this.dislikeCount = source.readInt();
        this.replyCount = source.readInt();
        this.createdtimestamp = source.readLong();
        this.userModel = source.readParcelable(UserModel.class.getClassLoader());
        this.MediaPostInfo = source.createTypedArrayList(MediaPostModel.CREATOR);
    }

    protected ListCommentModel(Parcel in) {
        this.id = in.readInt();
        this.fk_post_id = in.readInt();
        this.isLikeByYou = in.readInt();
        this.fkUserId = in.readInt();
        this.fk_comment_id = in.readInt();
        this.comment = in.readString();
        this.listuserid = in.readString();
        this.comment_type = in.readString();
        this.comment_status = in.readString();
        this.likeCount = in.readInt();
        this.dislikeCount = in.readInt();
        this.replyCount = in.readInt();
        this.createdtimestamp = in.readLong();
        this.userModel = in.readParcelable(UserModel.class.getClassLoader());
        this.MediaPostInfo = in.createTypedArrayList(MediaPostModel.CREATOR);
    }

    public static final Creator<ListCommentModel> CREATOR = new Creator<ListCommentModel>() {
        @Override
        public ListCommentModel createFromParcel(Parcel source) {
            return new ListCommentModel(source);
        }

        @Override
        public ListCommentModel[] newArray(int size) {
            return new ListCommentModel[size];
        }
    };
}
