package com.luta.carbon.calculator.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

public class MediaPostModel implements Parcelable {
    public int id;
    public int fk_user_id;
    public int fk_post_id;
    public String media_for;
    public String media_url;
    public String media_thumb_url;
    public String media_type;

    public MediaPostModel(String media_for, String media_url, String media_thumb_url, String media_type) {
        this.media_for = media_for;
        this.media_url = media_url;
        this.media_thumb_url = media_thumb_url;
        this.media_type = media_type;
    }

    public MediaPostModel(String media_url) {
        this.media_url = media_url;
    }

    public static ArrayList<MediaPostModel> getMediaPosts(JsonElement jsonElement) {
        ArrayList<MediaPostModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                MediaPostModel dealsModel = new MediaPostModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                dealsModels.add(dealsModel);
            }
        }
        return dealsModels;
    }

    private void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        fk_post_id = Commons.getJsonInt(jsonObject, "fk_post_id");
        media_for = Commons.getJsonString(jsonObject, "media_for");
        media_url = Commons.getJsonString(jsonObject, "media_url");
        media_thumb_url = Commons.getJsonString(jsonObject, "media_thumb_url");
        media_type = Commons.getJsonString(jsonObject, "media_type");
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.id);
        dest.writeInt(this.fk_user_id);
        dest.writeInt(this.fk_post_id);
        dest.writeString(this.media_for);
        dest.writeString(this.media_url);
        dest.writeString(this.media_thumb_url);
        dest.writeString(this.media_type);
    }

    public void readFromParcel(Parcel source) {
        this.id = source.readInt();
        this.fk_user_id = source.readInt();
        this.fk_post_id = source.readInt();
        this.media_for = source.readString();
        this.media_url = source.readString();
        this.media_thumb_url = source.readString();
        this.media_type = source.readString();
    }

    public MediaPostModel() {
    }

    protected MediaPostModel(Parcel in) {
        this.id = in.readInt();
        this.fk_user_id = in.readInt();
        this.fk_post_id = in.readInt();
        this.media_for = in.readString();
        this.media_url = in.readString();
        this.media_thumb_url = in.readString();
        this.media_type = in.readString();
    }

    public static final Creator<MediaPostModel> CREATOR = new Creator<MediaPostModel>() {
        @Override
        public MediaPostModel createFromParcel(Parcel source) {
            return new MediaPostModel(source);
        }

        @Override
        public MediaPostModel[] newArray(int size) {
            return new MediaPostModel[size];
        }
    };
}
