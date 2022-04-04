package com.luta.carbon.calculator.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.carbon.calculator.utils.Commons;

import java.util.ArrayList;

public class TreesModel implements Parcelable {

    public int id;
    public int fkUserId;
    public int no_of_trees;
    public int added_by_admin_id;
    public String status;
    public String certificate_url;

    public TreesModel() {

    }

    public static TreesModel answerModel(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            TreesModel answerModel = new TreesModel();
            answerModel.decodeJson(jsonElement.getAsJsonObject());
            return answerModel;
        }
        return null;
    }

    public static ArrayList<TreesModel> getTreesModel(JsonElement jsonElement) {
        ArrayList<TreesModel> answerModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                TreesModel answerModel = new TreesModel();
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
        no_of_trees = Commons.getJsonInt(jsonObject, "no_of_trees");
        added_by_admin_id = Commons.getJsonInt(jsonObject, "added_by_admin_id");
        status = Commons.getJsonString(jsonObject, "status");
        certificate_url = Commons.getJsonString(jsonObject, "certificate_url");
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.id);
        dest.writeInt(this.fkUserId);
        dest.writeInt(this.no_of_trees);
        dest.writeInt(this.added_by_admin_id);
        dest.writeString(this.status);
        dest.writeString(this.certificate_url);
    }

    public void readFromParcel(Parcel source) {
        this.id = source.readInt();
        this.fkUserId = source.readInt();
        this.no_of_trees = source.readInt();
        this.added_by_admin_id = source.readInt();
        this.status = source.readString();
        this.certificate_url = source.readString();
    }

    protected TreesModel(Parcel in) {
        this.id = in.readInt();
        this.fkUserId = in.readInt();
        this.no_of_trees = in.readInt();
        this.added_by_admin_id = in.readInt();
        this.status = in.readString();
        this.certificate_url = in.readString();
    }

    public static final Creator<TreesModel> CREATOR = new Creator<TreesModel>() {
        @Override
        public TreesModel createFromParcel(Parcel source) {
            return new TreesModel(source);
        }

        @Override
        public TreesModel[] newArray(int size) {
            return new TreesModel[size];
        }
    };
}
