package com.luta.trees.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class AddChallengesModel implements Parcelable {

    public int id;
    public int fk_challenge_id;
    public int fk_user_id;

    public String status;

    public AddChallengesModel() {
    }

    public AddChallengesModel(int fk_challenge_id, int fk_user_id, String status) {
        this.fk_challenge_id = fk_challenge_id;
        this.fk_user_id = fk_user_id;
        this.status = status;
    }

    public static AddChallengesModel getAddChallengesModel(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            AddChallengesModel addChallengesModel = new AddChallengesModel();
            addChallengesModel.decodeJson(jsonElement.getAsJsonObject());
            return addChallengesModel;
        }
        return null;
    }

    public static ArrayList<AddChallengesModel> getChallenges(JsonElement jsonElement) {
        ArrayList<AddChallengesModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                AddChallengesModel dealsModel = new AddChallengesModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                dealsModels.add(dealsModel);
            }
        }
        return dealsModels;
    }

    private void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_challenge_id = Commons.getJsonInt(jsonObject, "fk_challenge_id");
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        status = Commons.getJsonString(jsonObject, "status");
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.id);
        dest.writeInt(this.fk_challenge_id);
        dest.writeInt(this.fk_user_id);
        dest.writeString(this.status);
    }

    public void readFromParcel(Parcel source) {
        this.id = source.readInt();
        this.fk_challenge_id = source.readInt();
        this.fk_user_id = source.readInt();
        this.status = source.readString();
    }

    protected AddChallengesModel(Parcel in) {
        this.id = in.readInt();
        this.fk_challenge_id = in.readInt();
        this.fk_user_id = in.readInt();
        this.status = in.readString();
    }

    public static final Creator<AddChallengesModel> CREATOR = new Creator<AddChallengesModel>() {
        @Override
        public AddChallengesModel createFromParcel(Parcel source) {
            return new AddChallengesModel(source);
        }

        @Override
        public AddChallengesModel[] newArray(int size) {
            return new AddChallengesModel[size];
        }
    };
}