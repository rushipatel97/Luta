package com.luta.trees.models;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class GroupModel implements Parcelable {
    public int id;
    public int fk_user_id;
    public String group_name;
    public int count;
    public StringBuilder fkUsersIds = new StringBuilder();

    /**/
    public String fk_user_ids;

    public GroupModel() {
    }

    public GroupModel(String group_name, String fk_user_ids) {
        this.group_name = group_name;
        this.fk_user_ids = fk_user_ids;
    }

    public static ArrayList<GroupModel> getGroupList(JsonElement jsonElement) {
        ArrayList<GroupModel> citiesListModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonObject j = jsonArray.get(i).getAsJsonObject();
                GroupModel citiesListModel = new GroupModel();
                citiesListModel.decodeJson(j);
                citiesListModels.add(citiesListModel);
            }
        }
        return citiesListModels;

    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        group_name = Commons.getJsonString(jsonObject, "group_name");

        count = 0;
        JsonArray GroupMembersInfo = Commons.getJsonArray(jsonObject, "GroupMembersInfo");
        if (GroupMembersInfo != null){
            count = GroupMembersInfo.size();
            fkUsersIds = new StringBuilder();
            for (int i = 0; i < GroupMembersInfo.size(); i++){
                int fk_user_id = Commons.getJsonInt(GroupMembersInfo.get(i).getAsJsonObject(), "fk_user_id");
                fkUsersIds.append(fk_user_id).append(",");
            }
        }
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.id);
        dest.writeInt(this.fk_user_id);
        dest.writeString(this.group_name);
        dest.writeInt(this.count);
        dest.writeSerializable(this.fkUsersIds);
        dest.writeString(this.fk_user_ids);
    }

    public void readFromParcel(Parcel source) {
        this.id = source.readInt();
        this.fk_user_id = source.readInt();
        this.group_name = source.readString();
        this.count = source.readInt();
        this.fkUsersIds = (StringBuilder) source.readSerializable();
        this.fk_user_ids = source.readString();
    }

    protected GroupModel(Parcel in) {
        this.id = in.readInt();
        this.fk_user_id = in.readInt();
        this.group_name = in.readString();
        this.count = in.readInt();
        this.fkUsersIds = (StringBuilder) in.readSerializable();
        this.fk_user_ids = in.readString();
    }

    public static final Creator<GroupModel> CREATOR = new Creator<GroupModel>() {
        @Override
        public GroupModel createFromParcel(Parcel source) {
            return new GroupModel(source);
        }

        @Override
        public GroupModel[] newArray(int size) {
            return new GroupModel[size];
        }
    };
}