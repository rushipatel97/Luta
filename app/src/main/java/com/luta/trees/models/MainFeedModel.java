package com.luta.trees.models;

import static com.luta.trees.models.ChallengeInfoModel.getChallengesInfo;
import static com.luta.trees.models.UserCategoryInfoModel.userCategoryInfoModels;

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
    public int user_count;

    public int isLikeByYou;
    public int isDisLikeByYou;
    public String feed_type;
    public QuestionModel questioninfo = new QuestionModel();
    public ChallengesModel challengeinfo = new ChallengesModel();
    public ChallengeInfoModel challengeentryinfo = new ChallengeInfoModel();
    public ArrayList<ChallengeInfoModel> challengeentrywinnerinfo = new ArrayList<>();

    public UserModel user = new UserModel();
    public ArrayList<UserModel> joined_user_response = new ArrayList<UserModel>();
    public long createdtimestamp;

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

    public static MainFeedModel getMainFeedModelOnly(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            MainFeedModel answerModel = new MainFeedModel();
            answerModel.decodeJson(jsonElement.getAsJsonObject());
            return answerModel;
        }
        return null;
    }

    private void decodeJson(JsonObject jsonObject) {
        fk_user_id = Commons.getJsonInt(jsonObject, "fk_user_id");
        fk_user_id1 = Commons.getJsonInt(jsonObject, "fk_user_id1");
        fk_group_id = Commons.getJsonInt(jsonObject, "fk_group_id");
        user_count = Commons.getJsonInt(jsonObject, "user_count");
        isLikeByYou = Commons.getJsonInt(jsonObject, "isLikeByYou");
        isDisLikeByYou = Commons.getJsonInt(jsonObject, "isDisLikeByYou");
        fk_reference_id = Commons.getJsonInt(jsonObject, "fk_reference_id");
        feed_type = Commons.getJsonString(jsonObject, "feed_type");
        createdtimestamp = Commons.getJsonLong(jsonObject, "createdtimestamp");
        if (jsonObject.get("questioninfo") != null && !jsonObject.get("questioninfo").isJsonNull()) {
            questioninfo.decodeJson(jsonObject.get("questioninfo").getAsJsonObject());
        }
        if (jsonObject.get("challengeinfo") != null && !jsonObject.get("challengeinfo").isJsonNull()) {
            challengeinfo.decodeJson(jsonObject.get("challengeinfo").getAsJsonObject());
        }
        if (jsonObject.get("challengeentryinfo") != null && !jsonObject.get("challengeentryinfo").isJsonNull()) {
            challengeentryinfo.decodeJson(jsonObject.get("challengeentryinfo").getAsJsonObject());
        }
        JsonArray jsonArrayUserCategory = Commons.getJsonArray(jsonObject, "challengeentrywinnerinfo");
        challengeentrywinnerinfo = new ArrayList<>();
        if (jsonArrayUserCategory != null) {
            challengeentrywinnerinfo = getChallengesInfo(jsonArrayUserCategory);
        }
        if (jsonObject.get("user") != null && !jsonObject.get("user").isJsonNull()) {
            user.decodeJson(jsonObject.get("user").getAsJsonObject());
        }

        JsonArray joined_user_response2 = Commons.getJsonArray(jsonObject, "joined_user_response");
        joined_user_response = new ArrayList<>();
        if (joined_user_response2 != null) {
            joined_user_response = UserModel.getUserModelList3(joined_user_response2);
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
        dest.writeInt(this.user_count);
        dest.writeInt(this.fk_reference_id);
        dest.writeInt(this.isLikeByYou);
        dest.writeInt(this.isDisLikeByYou);
        dest.writeString(this.feed_type);
        dest.writeLong(this.createdtimestamp);
        dest.writeParcelable(questioninfo, flags);
        dest.writeParcelable(challengeinfo, flags);
        dest.writeParcelable(challengeentryinfo, flags);
        dest.writeParcelable(user, flags);
        dest.writeTypedList(this.challengeentrywinnerinfo);
        dest.writeTypedList(this.joined_user_response);
    }

    public void readFromParcel(Parcel source) {
        this.fk_user_id = source.readInt();
        this.fk_user_id1 = source.readInt();
        this.fk_group_id = source.readInt();
        this.user_count = source.readInt();
        this.fk_reference_id = source.readInt();
        this.isLikeByYou = source.readInt();
        this.isDisLikeByYou = source.readInt();
        this.feed_type = source.readString();
        this.createdtimestamp = source.readLong();
        this.questioninfo = source.readParcelable(QuestionModel.class.getClassLoader());
        this.challengeinfo = source.readParcelable(ChallengesModel.class.getClassLoader());
        this.user = source.readParcelable(UserModel.class.getClassLoader());
        this.challengeentryinfo = source.readParcelable(ChallengeInfoModel.class.getClassLoader());
        this.challengeentrywinnerinfo = source.createTypedArrayList(ChallengeInfoModel.CREATOR);
        this.joined_user_response = source.createTypedArrayList(UserModel.CREATOR);
    }

    protected MainFeedModel(Parcel in) {
        this.fk_user_id = in.readInt();
        this.fk_user_id1 = in.readInt();
        this.fk_group_id = in.readInt();
        this.user_count = in.readInt();
        this.fk_reference_id = in.readInt();
        this.isLikeByYou = in.readInt();
        this.isDisLikeByYou = in.readInt();
        this.feed_type = in.readString();
        this.createdtimestamp = in.readLong();
        this.questioninfo = in.readParcelable(QuestionModel.class.getClassLoader());
        this.challengeinfo = in.readParcelable(ChallengesModel.class.getClassLoader());
        this.user = in.readParcelable(UserModel.class.getClassLoader());
        this.challengeentryinfo = in.readParcelable(ChallengeInfoModel.class.getClassLoader());
        this.challengeentrywinnerinfo = in.createTypedArrayList(ChallengeInfoModel.CREATOR);
        this.joined_user_response = in.createTypedArrayList(UserModel.CREATOR);
    }
}
