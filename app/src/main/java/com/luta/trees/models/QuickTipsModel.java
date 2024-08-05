package com.luta.trees.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class QuickTipsModel implements Parcelable {

    public int id;
    public String title;
    public String description;

    public QuickTipsModel() {
    }

    public static ArrayList<QuickTipsModel> getQuickTips(JsonElement jsonElement) {
        ArrayList<QuickTipsModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                QuickTipsModel dealsModel = new QuickTipsModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                dealsModels.add(dealsModel);
            }
        }
        return dealsModels;
    }

    private void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        title = Commons.getJsonString(jsonObject, "title");
        description = Commons.getJsonString(jsonObject, "description");
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.id);
        dest.writeString(this.title);
        dest.writeString(this.description);
    }

    public void readFromParcel(Parcel source) {
        this.id = source.readInt();
        this.title = source.readString();
        this.description = source.readString();
    }

    protected QuickTipsModel(Parcel in) {
        this.id = in.readInt();
        this.title = in.readString();
        this.description = in.readString();
    }

    public static final Creator<QuickTipsModel> CREATOR = new Creator<QuickTipsModel>() {
        @Override
        public QuickTipsModel createFromParcel(Parcel source) {
            return new QuickTipsModel(source);
        }

        @Override
        public QuickTipsModel[] newArray(int size) {
            return new QuickTipsModel[size];
        }
    };
}