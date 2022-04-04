package com.luta.carbon.calculator.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

public class UserCategoryInfoModel implements Parcelable {

    public int id;
    public int fkUserId;
    public String category;

    public UserCategoryInfoModel(int id, int fkUserId, String category) {
        this.id = id;
        this.fkUserId = fkUserId;
        this.category = category;
    }

    public UserCategoryInfoModel() {

    }

    public static ArrayList<UserCategoryInfoModel> userCategoryInfoModels(JsonElement jsonElement) {
        ArrayList<UserCategoryInfoModel> userCategoryInfoModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject j = jsonArray.get(i).getAsJsonObject();
                UserCategoryInfoModel userCategoryInfoModel = new UserCategoryInfoModel();
                userCategoryInfoModel.decodeJson(j);
                userCategoryInfoModels.add(userCategoryInfoModel);
            }
        }
        return userCategoryInfoModels;
    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fkUserId = Commons.getJsonInt(jsonObject, "fkUserId");
        category = Commons.getJsonString(jsonObject, "category");
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.id);
        dest.writeInt(this.fkUserId);
        dest.writeString(this.category);
    }

    protected UserCategoryInfoModel(Parcel in) {
        this.id = in.readInt();
        this.fkUserId = in.readInt();
        this.category = in.readString();
    }

    public static final Creator<UserCategoryInfoModel> CREATOR = new Creator<UserCategoryInfoModel>() {
        @Override
        public UserCategoryInfoModel createFromParcel(Parcel source) {
            return new UserCategoryInfoModel(source);
        }

        @Override
        public UserCategoryInfoModel[] newArray(int size) {
            return new UserCategoryInfoModel[size];
        }
    };
}