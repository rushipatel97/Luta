package com.luta.trees.models;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luta.trees.utils.Commons;

import java.util.ArrayList;

public class MainFeedModel implements Parcelable {
    public int fk_user_id;
    public int fk_user_id1;
    public int fk_group_id;
    public int fk_reference_id;
    public String feed_type;
    public QuestionModel questioninfo = new QuestionModel();
    public ChallengesModel challengeinfo = new ChallengesModel();

    public UserModel user = new UserModel();

    public MainFeedModel() {
    }


    public static ArrayList<MainFeedModel> getMainFeed(JsonElement jsonElement) {
        ArrayList<MainFeedModel> dealsModels = new ArrayList<>();
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                MainFeedModel dealsModel = new MainFeedModel();
                dealsModel.decodeJson(jsonArray.get(i).getAsJsonObject());
                dealsModels.add(dealsModel);
            }
        }
        return dealsModels;
    }

    private void decodeJson(JsonObject jsonObject) {
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        fk_user_id1 = Commons.getJsonInt(jsonObject, "fk_user_id1");
        fk_group_id = Commons.getJsonInt(jsonObject, "fk_group_id");
        fk_reference_id = Commons.getJsonInt(jsonObject, "fk_reference_id");
        feed_type = Commons.getJsonString(jsonObject, "feed_type");
        if (jsonObject.get("questioninfo") != null && !jsonObject.get("questioninfo").isJsonNull()) {
            questioninfo.decodeJson(jsonObject.get("questioninfo").getAsJsonObject());
        }
        if (jsonObject.get("challengeinfo") != null && !jsonObject.get("challengeinfo").isJsonNull()) {
            challengeinfo.decodeJson(jsonObject.get("challengeinfo").getAsJsonObject());
        }
        if (jsonObject.get("user") != null && !jsonObject.get("user").isJsonNull()) {
            user.decodeJson(jsonObject.get("user").getAsJsonObject());
        }
    }

    public static final Creator<MainFeedModel> CREATOR = new Creator<MainFeedModel>() {
        @Override
        public MainFeedModel createFromParcel(Parcel in) {
            return new MainFeedModel(in);
        }

        @Override
        public MainFeedModel[] newArray(int size) {
            return new MainFeedModel[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.fk_user_id);
        dest.writeInt(this.fk_user_id1);
        dest.writeInt(this.fk_group_id);
        dest.writeInt(this.fk_reference_id);
        dest.writeString(this.feed_type);
        dest.writeParcelable(questioninfo, flags);
        dest.writeParcelable(challengeinfo, flags);
        dest.writeParcelable(user, flags);
    }

    public void readFromParcel(Parcel source) {
        this.fk_user_id = source.readInt();
        this.fk_user_id1 = source.readInt();
        this.fk_group_id = source.readInt();
        this.fk_reference_id = source.readInt();
        this.feed_type = source.readString();
        this.questioninfo = source.readParcelable(QuestionModel.class.getClassLoader());
        this.challengeinfo = source.readParcelable(ChallengesModel.class.getClassLoader());
        this.user = source.readParcelable(UserModel.class.getClassLoader());
    }

    protected MainFeedModel(Parcel in) {
        this.fk_user_id = in.readInt();
        this.fk_user_id1 = in.readInt();
        this.fk_group_id = in.readInt();
        this.fk_reference_id = in.readInt();
        this.feed_type = in.readString();
        this.questioninfo = in.readParcelable(QuestionModel.class.getClassLoader());
        this.challengeinfo = in.readParcelable(ChallengesModel.class.getClassLoader());
        this.user = in.readParcelable(UserModel.class.getClassLoader());
    }
}
