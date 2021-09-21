package com.luta.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.utils.Commons;

import java.util.ArrayList;

public class TreesModel implements Parcelable {

    public int id;
    public int fkUserId;
    public int no_of_trees;
    public int added_by_admin_id;
    public String status;

    public TreesModel() {

    }

    protected TreesModel(Parcel in) {
        id = in.readInt();
        fkUserId = in.readInt();
        no_of_trees = in.readInt();
        added_by_admin_id = in.readInt();
        status = in.readString();
    }

    public static final Creator<TreesModel> CREATOR = new Creator<TreesModel>() {
        @Override
        public TreesModel createFromParcel(Parcel in) {
            return new TreesModel(in);
        }

        @Override
        public TreesModel[] newArray(int size) {
            return new TreesModel[size];
        }
    };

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
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(id);
        parcel.writeInt(fkUserId);
        parcel.writeInt(no_of_trees);
        parcel.writeInt(added_by_admin_id);
        parcel.writeString(status);
    }
}
