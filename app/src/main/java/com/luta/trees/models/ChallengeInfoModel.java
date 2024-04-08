package com.luta.trees.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class ChallengeInfoModel implements Parcelable {

    public int id;
    public int fk_challenge_id;
    public int fk_user_id;
    public int rank;
    public long joinedTimestamp;

    public String status;
    public UserModel user = new UserModel();

    public ChallengeInfoModel() {
    }

    public static ArrayList<ChallengeInfoModel> getChallengesInfo(JsonElement jsonElement) {
        ArrayList<ChallengeInfoModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                ChallengeInfoModel dealsModel = new ChallengeInfoModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                dealsModels.add(dealsModel);
            }
        }
        return dealsModels;
    }

    public void decodeJson(JsonObject jsonObject) {
        id = Commons.getJsonInt(jsonObject, "id");
        fk_challenge_id = Commons.getJsonInt(jsonObject, "fk_challenge_id");
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        rank = Commons.getJsonInt(jsonObject, "rank");
        status = Commons.getJsonString(jsonObject, "status");
        joinedTimestamp = Commons.getJsonLong(jsonObject, "joinedTimestamp");
        if (jsonObject.get("user") != null && !jsonObject.get("user").isJsonNull()) {
            user.decodeJson(jsonObject.get("user").getAsJsonObject());
        }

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
        dest.writeInt(this.rank);
        dest.writeString(this.status);
        dest.writeLong(this.joinedTimestamp);
        dest.writeParcelable(user, flags);
    }

    public void readFromParcel(Parcel source) {
        this.id = source.readInt();
        this.fk_challenge_id = source.readInt();
        this.fk_user_id = source.readInt();
        this.rank = source.readInt();
        this.status = source.readString();
        this.joinedTimestamp = source.readLong();
        this.user = source.readParcelable(UserModel.class.getClassLoader());
    }

    protected ChallengeInfoModel(Parcel in) {
        this.id = in.readInt();
        this.fk_challenge_id = in.readInt();
        this.fk_user_id = in.readInt();
        this.rank = in.readInt();
        this.status = in.readString();
        this.joinedTimestamp = in.readLong();
        this.user = in.readParcelable(UserModel.class.getClassLoader());
    }

    public static final Creator<ChallengeInfoModel> CREATOR = new Creator<ChallengeInfoModel>() {
        @Override
        public ChallengeInfoModel createFromParcel(Parcel source) {
            return new ChallengeInfoModel(source);
        }

        @Override
        public ChallengeInfoModel[] newArray(int size) {
            return new ChallengeInfoModel[size];
        }
    };

}