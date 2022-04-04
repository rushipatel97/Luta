package com.luta.carbon.calculator.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

public class TrendingHashTagModel implements Parcelable {

    public int id;
    public int count;
    public String hashtag;

    public static ArrayList<TrendingHashTagModel> getTrendingHashTags(JsonElement jsonElement) {
        ArrayList<TrendingHashTagModel> answerModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                TrendingHashTagModel answerModel = new TrendingHashTagModel();
                answerModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                answerModels.add(answerModel);
            }
            return answerModels;
        }
        return answerModels;
    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        count = Commons.getJsonInt(jsonObject, "count");
        hashtag = Commons.getJsonString(jsonObject, "hashtag");
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.id);
        dest.writeInt(this.count);
        dest.writeString(this.hashtag);
    }

    public void readFromParcel(Parcel source) {
        this.id = source.readInt();
        this.count = source.readInt();
        this.hashtag = source.readString();
    }

    public TrendingHashTagModel() {
    }

    protected TrendingHashTagModel(Parcel in) {
        this.id = in.readInt();
        this.count = in.readInt();
        this.hashtag = in.readString();
    }

    public static final Creator<TrendingHashTagModel> CREATOR = new Creator<TrendingHashTagModel>() {
        @Override
        public TrendingHashTagModel createFromParcel(Parcel source) {
            return new TrendingHashTagModel(source);
        }

        @Override
        public TrendingHashTagModel[] newArray(int size) {
            return new TrendingHashTagModel[size];
        }
    };
}
